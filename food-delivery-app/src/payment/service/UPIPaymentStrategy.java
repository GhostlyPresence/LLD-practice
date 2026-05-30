package payment.service;

import models.Order;

public class UPIPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean pay(Order order) {
        System.out.println("Paid Through UPI for orderID: " + order.getOrderId());
        return true;
    }
}
