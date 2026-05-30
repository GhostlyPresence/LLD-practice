package models;

import enums.NotificationType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@RequiredArgsConstructor
public class User {
    private final String userId;
    private final String name;
    private Cart cart;
    private final Map<NotificationType,Boolean> preference = new HashMap<>();

    public void addNotificationPreference(NotificationType notificationType, Boolean value) {
        preference.put(notificationType, value);
    }
}
