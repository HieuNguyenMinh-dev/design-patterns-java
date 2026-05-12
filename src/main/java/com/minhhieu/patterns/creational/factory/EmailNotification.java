package com.minhhieu.patterns.creational.factory;

public class EmailNotification implements Notification {
    @Override
    public void send(String recipient, String message) {
        System.out.printf("[EMAIL] To: %s | Message: %s%n", recipient, message);
    }
}
