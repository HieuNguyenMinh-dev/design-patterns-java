package com.minhieu.patterns.observer;

import java.time.LocalDateTime;

/**
 * Event data class representing an order creation event.
 */
public class OrderCreatedEvent {

    private final String orderId;
    private final String customerEmail;
    private final double totalAmount;
    private final LocalDateTime createdAt;

    public OrderCreatedEvent(String orderId, String customerEmail, double totalAmount) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.totalAmount = totalAmount;
        this.createdAt = LocalDateTime.now();
    }

    public String getOrderId() { return orderId; }
    public String getCustomerEmail() { return customerEmail; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return String.format("OrderCreatedEvent{orderId='%s', customer='%s', amount=%.2f}",
                orderId, customerEmail, totalAmount);
    }
}
