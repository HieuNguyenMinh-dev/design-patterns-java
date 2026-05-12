package com.minhieu.patterns.factory;

/**
 * Product interface for the Factory pattern.
 */
public interface Notification {
    void send(String recipient, String message);
    String getChannel();
}
