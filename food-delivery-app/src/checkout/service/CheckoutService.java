package checkout.service;

import enums.PaymentMode;
import enums.Status;
import models.Cart;
import models.Order;
import models.User;
import notification.service.NotificationService;
import order.manager.service.LaterOrderFactory;
import order.manager.service.NowOrderFactory;
import order.manager.service.OrderFactory;
import order.manager.service.OrderManagementService;
import payment.service.PaymentService;

import java.awt.*;

public class CheckoutService {
    private final OrderManagementService orderManagementService = new OrderManagementService();
    private final PaymentService paymentService =  new PaymentService();
    private final NotificationService notificationService =  new NotificationService();

    public Order checkoutNow(User user, Cart cart, PaymentMode paymentMode){
        return checkout(user,cart,paymentMode,new NowOrderFactory());
    }

    public Order checkoutLater(User user, Cart cart, PaymentMode paymentMode,long scheduleTime){
        return checkout(user,cart,paymentMode,new LaterOrderFactory(scheduleTime));
    }
    private Order checkout(User user, Cart cart, PaymentMode paymentMode, OrderFactory orderFactory) {
        Order order = orderManagementService.createOrder(user,cart.getRestaurant(),cart.getItems(),paymentMode,orderFactory,cart.getTotalPrice());
        if(paymentService.payForOrder(order)){
            notificationService.notify(user,order);
            order.setStatus(Status.CREATED);
        }
        return null;
    }
}
