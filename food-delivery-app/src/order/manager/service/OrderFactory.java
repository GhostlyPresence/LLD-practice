package order.manager.service;

import enums.PaymentMode;
import models.*;

import java.util.List;

public interface OrderFactory {
    Order createOrder(User user, Restaurant restaurant, List<MenuItem> menuItems, PaymentMode paymentMode, double totalPrice);
}
