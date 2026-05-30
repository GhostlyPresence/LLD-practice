import enums.PaymentType;
import enums.UserRole;
import model.*;
import service.BookingService;
import strategy.locking.InMemoryLockProvider;

import java.awt.*;
import java.util.Objects;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Show show = new DataSetup().runDataSetUp();
        User apollo = new User("Apollo", UserRole.USER);
        User artemis = new User("Artemis", UserRole.USER);

        Seat seat1 = new RegularSeat("a01",200);
        Seat seat2 = new RegularSeat("a02",200);

        BookingService bookingService = new BookingService(new InMemoryLockProvider());

        // Scenario 1: apollo reserves the seat and artemis tries to booking it before TTL(5sec) expires
        // artemis should get an error that seat already reserved

        System.out.println("Apollo tries to reserve seat: a01");
        Booking booking1 = bookingService.createBooking(apollo,show,seat1);
        validateBooking(booking1);

        Thread.sleep(2000);

        System.out.println("Artemis tries to reserve seat: a01 before apollo's lock expiry.");
        Booking booking2 = bookingService.createBooking(artemis,show,seat1);
        validateBooking(booking2);

        Thread.sleep(4000);
        System.out.println("Artemis tries to reserve seat: a01 after apollo's lock expiry.");
        Booking booking3 = bookingService.createBooking(artemis,show,seat1);
        validateBooking(booking3);

        Thread.sleep(2000);

        System.out.println("Apollo tries to book the seat: a01 but it's already locked by artemis");
        boolean bookingStatus1 = bookingService.confirmBooking(booking1.getId(), PaymentType.UPI);
        validateBookingStatus(bookingStatus1);

        Thread.sleep(1000);
        System.out.println("Artemis tries to book the seat: a01");
        boolean bookingStatus2 = bookingService.confirmBooking(booking3.getId(), PaymentType.UPI);
        validateBookingStatus(bookingStatus2);


    }

    public static void validateBooking(Booking booking){
        if(Objects.nonNull(booking)){
            System.out.println("Seat reserved successfully");
        } else {
            System.out.println("This seat is not available at the Moment");
        }
    }
    public static void validateBookingStatus(boolean status){
        if(status){
            System.out.println("Booking successful");
        } else {
            System.out.println("Booking failed");
        }
    }
}
