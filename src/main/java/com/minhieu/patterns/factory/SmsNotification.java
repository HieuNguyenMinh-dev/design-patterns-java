package com.minhieu.patterns.factory;

/**
 * Concrete Product: SMS notification.
 */
public class SmsNotification implements Notification {

    @Override
    public void send(String recipient, String message) {
        System.out.printf("[SMS] To: %s | Message: %s%n", recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }
}
