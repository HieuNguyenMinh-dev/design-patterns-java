package com.minhieu.patterns.observer;

/**
 * Concrete Observer: sends email notifications when an order is created.
 */
public class EmailNotificationListener implements EventListener {

    @Override
    public void onEvent(Object event) {
        if (event instanceof OrderCreatedEvent orderEvent) {
            System.out.printf("[EmailNotification] Sending confirmation email to %s for order %s (total: $%.2f)%n",
                    orderEvent.getCustomerEmail(),
                    orderEvent.getOrderId(),
                    orderEvent.getTotalAmount());
        }
    }
}
