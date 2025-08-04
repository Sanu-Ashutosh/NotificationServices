package com.nit.notificatioservice.services;

import com.nit.notificatioservice.utils.Notification;
import com.nit.notificatioservice.utils.NotificationType;
import org.springframework.stereotype.Component;

@Component
public class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("📲 Sending Push Notification: " + message);
    }

    @Override
    public NotificationType getType() {
        return NotificationType.PUSH;
    }

}
