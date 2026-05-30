package services;

import entites.Booking;
import factory.PaymentStrategyFactory;
import strategy.payment.PaymentStrategy;

public class PaymentService {
    private final PaymentStrategyFactory paymentStrategyFactory = new PaymentStrategyFactory();

    public boolean pay(Booking booking){
        PaymentStrategy paymentStrategy = paymentStrategyFactory.createPaymentStrategy(booking.getPaymentType());
        return paymentStrategy.pay(booking);
    }
}
