package com.nit.notificatioservice.services;

import com.nit.notificatioservice.utils.Notification;
import com.nit.notificatioservice.utils.NotificationType;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class NotificationFactory {

    private final Map<NotificationType, Notification> notificationMap = new EnumMap<>(NotificationType.class);

    public NotificationFactory(List<Notification> notificationList) {
        for (Notification notification : notificationList) {
            notificationMap.put(notification.getType(), notification);
        }
    }

    public Notification getNotification(NotificationType type) {
        Notification notification = notificationMap.get(type);
        if (notification == null) {
            throw new IllegalArgumentException("No implementation found for type: " + type);
        }
        return notification;
    }

}
