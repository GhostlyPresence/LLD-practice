package notification.service;

import models.Order;

public class SMSNotificationStrategy implements NotificationStrategy {

    @Override
    public void notify(Order order) {
        System.out.println("Notified through SMS Notification to: " + order.getUser().getName());
    }
}
