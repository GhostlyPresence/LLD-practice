package repository;

import entites.Booking;

import java.util.HashMap;
import java.util.Map;

public class BookingRepository {
    private final Map<String, Booking> bookingDB;

    public BookingRepository(){
        this.bookingDB = new HashMap<>();
    }

    public void save(Booking booking){
        bookingDB.putIfAbsent(booking.getBookingId(),booking);
    }

    public boolean delete(Booking booking){
        bookingDB.remove(booking.getBookingId());
        return true;
    }

    public Booking get(String bookingId){
        return bookingDB.getOrDefault(bookingId,null);
    }

}
