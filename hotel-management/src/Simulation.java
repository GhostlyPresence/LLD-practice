import entites.Booking;
import entites.Guest;
import entites.Room;
import enums.PaymentType;
import enums.RoomType;
import services.AdminService;
import services.BookingService;
import strategy.lock.InMemoryLockProvider;

import java.util.List;
import java.util.Objects;

public class Simulation {
    public static void main(String[] args) throws InterruptedException {
        AdminService adminService = new AdminService();
        BookingService bookingService = new BookingService(new InMemoryLockProvider());

        Guest apollo = new Guest("ap","Apollo");
        Guest artemis = new Guest("art","Artemis");


        Room room67 = new Room("67", RoomType.REGULAR);
        Room room69 = new Room("69", RoomType.DELUXE);
        adminService.addRooms(List.of(room69,room67));

        System.out.println(">>>>>>>>>>> apollo tries to reserved room69");

        Booking booking1 = bookingService.createBooking(apollo,room67);
        validateBooking(booking1);

        System.out.println(">>>>>>>>>>> artemis tries to reserve the save room before TTL expiry");
        Booking booking2 = bookingService.createBooking(artemis,room67);
        validateBooking(booking2);

        Thread.sleep(5000);

        System.out.println(">>>>>>>>>>> artemis tries to reserve the save room after TTL expiry");
        Booking booking3 = bookingService.createBooking(artemis,room67);
        validateBooking(booking3);

        System.out.println(">>>>>>>>>>> apollo tries to book the room after TTL expiry but its already reserved by artemis");
        boolean status1 = bookingService.confirmBooking(booking1.getBookingId(), PaymentType.UPI);
        validateBookingStatus(status1);

        System.out.println(">>>>>>>>>>> artemis tries to book the room");
        boolean status2 = bookingService.confirmBooking(booking3.getBookingId(), PaymentType.UPI);
        validateBookingStatus(status2);



    }
    public static void validateBooking(Booking booking){
        if(Objects.nonNull(booking)){
            System.out.println("Room reserved successfully");
        } else {
            System.out.println("This Room is not available at the Moment");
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
