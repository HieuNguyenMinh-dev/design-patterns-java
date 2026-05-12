package com.minhhieu.patterns.behavioral.observer;

public interface EventSubscriber<T> {
    void onEvent(T event);
}
