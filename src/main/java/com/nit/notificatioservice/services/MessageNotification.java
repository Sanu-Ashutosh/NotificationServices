package com.nit.notificatioservice.services;

import com.nit.notificatioservice.utils.Notification;
import com.nit.notificatioservice.utils.NotificationType;
import org.springframework.stereotype.Component;

@Component
public class MessageNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("💬 Sending Message: " + message);
    }

    @Override
    public NotificationType getType() {
        return NotificationType.MESSAGE;
    }

}
