package strategy.payment;


import entites.Booking;

public class UPIPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean pay(Booking booking) {
        System.out.println("UPI Payment Successful for BookingId: " + booking.getBookingId());
        return true;
    }
}
