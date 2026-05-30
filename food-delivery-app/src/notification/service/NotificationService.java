package notification.service;

import models.Order;
import models.User;

public class NotificationService {
    private final NotificationStrategyFactory notificationStrategyFactory =  new NotificationStrategyFactory();

    public void notify(User user, Order order) {
        for(NotificationStrategy strategy : notificationStrategyFactory.getNotificationStrategies(user)){
            strategy.notify(order);
        }
    }

}
