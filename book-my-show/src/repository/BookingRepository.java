package repository;

import model.Booking;

import java.util.HashMap;
import java.util.Map;

public class BookingRepository {
    private final Map<String, Booking> bookingDB;

    public BookingRepository(){
        this.bookingDB = new HashMap<>();
    }

    public boolean save(Booking booking){
        bookingDB.putIfAbsent(booking.getId(),booking);
        return true;
    }

    public boolean delete(Booking booking){
        bookingDB.remove(booking.getId());
        return true;
    }

    public Booking get(String bookingId){
        return bookingDB.getOrDefault(bookingId,null);
    }

}
