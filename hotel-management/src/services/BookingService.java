package services;

import entites.Booking;
import entites.Guest;
import entites.Invoice;
import entites.Room;
import enums.BookingStatus;
import enums.PaymentStatus;
import enums.PaymentType;
import factory.CostStrategyFactory;
import factory.PaymentStrategyFactory;
import repository.BookingRepository;
import strategy.cost.CostStrategy;
import strategy.lock.LockProvider;
import strategy.payment.PaymentStrategy;

import java.util.Objects;
import java.util.UUID;

public class BookingService {
    private final BookingRepository bookingRepository = new BookingRepository();

    private final CostStrategyFactory costStrategyFactory = new CostStrategyFactory();
    private final PaymentStrategyFactory paymentStrategyFactory = new PaymentStrategyFactory();
    private final LockProvider lockProvider;

    public BookingService(LockProvider lockProvider){
        this.lockProvider = lockProvider;
    }

    public Booking createBooking(Guest guest, Room room) {
        long TTL = 5000L;
        if(lockProvider.tryLock(room.getRoomId(), guest.getGuestId(), TTL)){
            CostStrategy costStrategy = costStrategyFactory.createCostStrategy(room.getRoomType());
            String invoiceId = UUID.randomUUID().toString();
            String bookingId = UUID.randomUUID().toString();

            Invoice invoice = new Invoice(invoiceId,bookingId,costStrategy.getCost(),guest);
            Booking booking = new Booking(UUID.randomUUID().toString(),room,guest,invoice);
            booking.setBookingStatus(BookingStatus.CONFIRMED);
            booking.setPaymentStatus(PaymentStatus.NOT_INITIATED);
            bookingRepository.save(booking);
            return booking;
        }
        return null;
    }

    public boolean confirmBooking(String bookingId, PaymentType paymentType) {
        Booking booking = bookingRepository.get(bookingId);
        if(Objects.isNull(booking)){ return false; }

        if(lockProvider.isLockedBy(booking.getRoom().getRoomId(),booking.getGuest().getGuestId()) && !lockProvider.isLockExpired(booking.getRoom().getRoomId())){
            PaymentStrategy paymentStrategy = paymentStrategyFactory.createPaymentStrategy(paymentType);
            if(paymentStrategy.pay(booking)){
                booking.setPaymentType(paymentType);
                booking.setPaymentStatus(PaymentStatus.PAID);
                booking.setBookingStatus(BookingStatus.CONFIRMED);
                return true;
            }
        }
        return false;
    }
}
