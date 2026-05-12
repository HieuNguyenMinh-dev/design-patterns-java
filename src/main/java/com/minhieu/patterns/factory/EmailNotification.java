package com.minhieu.patterns.factory;

/**
 * Concrete Product: Email notification.
 */
public class EmailNotification implements Notification {

    @Override
    public void send(String recipient, String message) {
        System.out.printf("[Email] To: %s | Subject: Notification | Body: %s%n", recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }
}
