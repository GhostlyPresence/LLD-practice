package order.manager.service;

import enums.PaymentMode;
import enums.Status;
import models.MenuItem;
import models.Order;
import models.Restaurant;
import models.User;

import java.util.List;
import java.util.UUID;

public class LaterOrderFactory implements OrderFactory {

    private final long scheduleTime;
    public LaterOrderFactory(long scheduleTime) {
        this.scheduleTime = scheduleTime;
    }

    @Override
    public Order createOrder(User user, Restaurant restaurant, List<MenuItem> menuItems, PaymentMode paymentMode, double totalPrice) {
        return new Order(UUID.randomUUID().toString(),user,menuItems,restaurant,totalPrice,paymentMode, Status.PENDING,true,scheduleTime);
    }
}
