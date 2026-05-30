package payment.service;

import models.Order;

public interface PaymentStrategy {
    boolean pay(Order order);
}
