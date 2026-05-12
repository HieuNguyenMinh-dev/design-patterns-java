package com.minhhieu.patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Observer Pattern - Publisher
 * Maintains a list of subscribers and notifies them on events.
 */
public class EventPublisher<T> {

    private final List<EventSubscriber<T>> subscribers = new ArrayList<>();

    public void subscribe(EventSubscriber<T> subscriber) {
        subscribers.add(subscriber);
    }

    public void publish(T event) {
        System.out.println("[PUBLISHER] Broadcasting: " + event);
        subscribers.forEach(s -> s.onEvent(event));
    }
}
