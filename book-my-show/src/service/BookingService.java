package service;

import enums.BookingStatus;
import enums.PaymentStatus;
import enums.PaymentType;
import model.Booking;
import model.Seat;
import model.Show;
import model.User;
import repository.BookingRepository;
import strategy.locking.LockProvider;

import java.util.UUID;

public class BookingService {
    private final BookingRepository bookingRepository = new BookingRepository();
    private final LockProvider lockProvider;
    private final int TTL = 5*1000; //5s

    public BookingService(LockProvider lockProvider){
        this.lockProvider = lockProvider;
    }

    public Booking createBooking(User user, Show show, Seat seat){
        String key = getLockingKey(show,seat);
        if(lockProvider.tryLock(key, user.getUserId(), TTL)){
            Booking booking = new Booking(UUID.randomUUID().toString(),show,user,seat);
            booking.setBookingStatus(BookingStatus.CONFIRMED);
            booking.setPaymentStatus(PaymentStatus.NOT_INITIATED);
            bookingRepository.save(booking);
            return booking;
        }
        return null;
    }

    public boolean confirmBooking(String bookingId, PaymentType paymentType){
        Booking booking = bookingRepository.get(bookingId);
        String key = getLockingKey(booking.getShow(),booking.getSeat());
        if(!lockProvider.isLockExpired(key) && lockProvider.isLockedBy(key,booking.getUser().getUserId())){
            booking.setPaymentType(paymentType);
            booking.setBookingStatus(BookingStatus.BOOKED);
            booking.setPaymentStatus(PaymentStatus.SUCCESS);
            return true;
        }
        return false;
    }

    String getLockingKey(Show show, Seat seat){
        return show.getId() + ":" + seat.getId();
    }
}
