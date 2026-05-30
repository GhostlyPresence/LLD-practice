package strategy.payment;

import entites.Booking;

public interface PaymentStrategy {
    public boolean pay(Booking booking);
}
