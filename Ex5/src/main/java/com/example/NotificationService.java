package com.example;

public class NotificationService {

    public void notifyUser(NotificationChannel channel, String message) {
        channel.send(message);
    }
}

