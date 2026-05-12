package com.minhieu.patterns.factory;

/**
 * Factory class that creates Notification instances based on the channel type.
 * Centralizes object creation and decouples client code from concrete classes.
 */
public class NotificationFactory {

    public static Notification create(String channel) {
        return switch (channel.toUpperCase()) {
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SmsNotification();
            default -> throw new IllegalArgumentException("Unsupported notification channel: " + channel);
        };
    }

    public static void main(String[] args) {
        Notification email = NotificationFactory.create("EMAIL");
        email.send("user@example.com", "Welcome to our platform!");

        Notification sms = NotificationFactory.create("SMS");
        sms.send("+1234567890", "Your OTP is 654321");
    }
}
