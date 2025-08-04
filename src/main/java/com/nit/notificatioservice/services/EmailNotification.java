package com.nit.notificatioservice.services;

import com.nit.notificatioservice.utils.Notification;
import com.nit.notificatioservice.utils.NotificationType;
import org.springframework.stereotype.Component;

@Component
public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("📧 Sending Email: " + message);
    }

    @Override
    public NotificationType getType() {
        return NotificationType.EMAIL;
    }

}
