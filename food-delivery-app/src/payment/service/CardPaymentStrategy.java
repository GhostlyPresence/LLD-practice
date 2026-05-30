package payment.service;

import models.Order;

public class CardPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean pay(Order order) {
        System.out.println("Paid Through Card for orderID: " + order.getOrderId());
        return true;
    }
}
