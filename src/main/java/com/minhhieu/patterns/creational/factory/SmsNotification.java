package com.minhhieu.patterns.creational.factory;

public class SmsNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.printf("[SMS] To: %s | Message: %s%n", recipient, message);
    }
}
