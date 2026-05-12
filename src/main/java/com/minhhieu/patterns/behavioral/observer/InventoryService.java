package com.minhhieu.patterns.behavioral.observer;

/**
 * Observer Pattern - Subscriber
 * Reacts to OrderPlacedEvent by reducing inventory stock.
 */
public class InventoryService implements EventSubscriber<OrderPlacedEvent> {
    @Override
    public void onEvent(OrderPlacedEvent event) {
        System.out.printf("[INVENTORY] Order %s: reserving %d units of product %s%n",
            event.orderId(), event.quantity(), event.productId());
    }
}
