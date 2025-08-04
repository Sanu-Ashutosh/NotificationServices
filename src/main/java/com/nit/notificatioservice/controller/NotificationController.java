package com.nit.notificatioservice.controller;

import com.nit.notificatioservice.services.NotificationFactory;
import com.nit.notificatioservice.utils.NotificationType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Notification")
public class NotificationController {

    private final NotificationFactory notificationFactory;

    @Autowired
    public NotificationController(NotificationFactory notificationFactory) {
        this.notificationFactory = notificationFactory;
    }

    @GetMapping("/msg")
    public String getMessage() {
        return "Hello World";
    }


    @GetMapping ("/send")
    public String sendNotification(@RequestParam NotificationType type,
                                   @RequestParam String message) {
        notificationFactory.getNotification(type).send(message);
        return "Notification sent using: " + type;
    }
}