package com.minhhieu.patterns.creational.factory;

/**
 * Factory Method Pattern
 * Encapsulates object creation logic, allowing subclasses to decide which class to instantiate.
 */
public class NotificationFactory {

    public enum Channel { EMAIL, SMS }

    public static Notification create(Channel channel) {
        return switch (channel) {
            case EMAIL -> new EmailNotification();
            case SMS   -> new SmsNotification();
        };
    }
}
