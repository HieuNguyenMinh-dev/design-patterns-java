package com.minhhieu.patterns.behavioral.observer;

public record OrderPlacedEvent(String orderId, String productId, int quantity) {}
