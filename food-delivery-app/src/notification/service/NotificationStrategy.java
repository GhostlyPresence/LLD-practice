package notification.service;

import models.Order;

public interface NotificationStrategy {
    void notify(Order order);
}
