package com.nit.notificatioservice.utils;

public interface Notification {
    void send(String message);
    NotificationType getType();
}
