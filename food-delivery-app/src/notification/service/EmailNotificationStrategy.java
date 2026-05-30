package notification.service;

import models.Order;

public class EmailNotificationStrategy implements NotificationStrategy {
    @Override
    public void notify(Order order) {
        System.out.println("Notified through Email Notification to: " + order.getUser().getName());
    }
}
