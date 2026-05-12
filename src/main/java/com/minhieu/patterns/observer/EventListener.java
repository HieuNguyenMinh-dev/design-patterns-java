package com.minhieu.patterns.observer;

/**
 * Observer interface. All event listeners must implement this.
 */
public interface EventListener {
    void onEvent(Object event);
}
