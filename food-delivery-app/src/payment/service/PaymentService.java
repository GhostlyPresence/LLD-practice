package payment.service;

import models.Order;

public class PaymentService {
    private final PaymentStrategyFactory paymentStrategyFactory = new PaymentStrategyFactory();

    public boolean payForOrder(Order order) {
        return paymentStrategyFactory.getPaymentStrategy(order.getPaymentMode()).pay(order);
    }
}
