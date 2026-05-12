package com.minhieu.patterns.observer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Subject / Publisher. Manages subscriptions and notifies listeners.
 */
public class EventPublisher {

    private final Map<String, List<EventListener>> listeners = new HashMap<>();

    public void subscribe(String eventType, EventListener listener) {
        listeners.computeIfAbsent(eventType, k -> new ArrayList<>()).add(listener);
        System.out.println("[EventPublisher] Registered listener for event: " + eventType);
    }

    public void unsubscribe(String eventType, EventListener listener) {
        List<EventListener> eventListeners = listeners.get(eventType);
        if (eventListeners != null) {
            eventListeners.remove(listener);
        }
    }

    public void publish(String eventType, Object event) {
        List<EventListener> eventListeners = listeners.getOrDefault(eventType, List.of());
        System.out.printf("[EventPublisher] Publishing event '%s' to %d listener(s)%n",
                eventType, eventListeners.size());
        for (EventListener listener : eventListeners) {
            listener.onEvent(event);
        }
    }

    public static void main(String[] args) {
        EventPublisher publisher = new EventPublisher();
        publisher.subscribe("ORDER_CREATED", new EmailNotificationListener());

        OrderCreatedEvent event = new OrderCreatedEvent("ORD-001", "customer@example.com", 150.00);
        publisher.publish("ORDER_CREATED", event);
    }
}
