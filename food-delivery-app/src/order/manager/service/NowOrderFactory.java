package order.manager.service;

import enums.PaymentMode;
import enums.Status;
import models.*;

import java.util.List;
import java.util.UUID;

public class NowOrderFactory implements OrderFactory{

    @Override
    public Order createOrder(User user, Restaurant restaurant, List<MenuItem> menuItems, PaymentMode paymentMode, double totalPrice){
        return new Order(UUID.randomUUID().toString(),user,menuItems,restaurant,totalPrice,paymentMode, Status.PENDING,false,System.currentTimeMillis());
    }
}
