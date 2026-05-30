package notification.service;

import enums.NotificationType;
import models.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NotificationStrategyFactory {
    public List<NotificationStrategy> getNotificationStrategies(User user) {
        List<NotificationStrategy> notificationStrategies = new ArrayList<>();

        for(Map.Entry<NotificationType,Boolean> entry : user.getPreference().entrySet()) {
            NotificationType notificationType = entry.getKey();
            boolean enabled = entry.getValue();
            if(enabled) {
                switch (notificationType) {
                    case SMS -> {
                        notificationStrategies.add(new SMSNotificationStrategy());
                    }
                    case MAIL -> {
                        notificationStrategies.add(new EmailNotificationStrategy());
                    }
                }
            }
        }
        return notificationStrategies;

    }
}
