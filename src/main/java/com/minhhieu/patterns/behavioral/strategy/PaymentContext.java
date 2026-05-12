package com.minhhieu.patterns.behavioral.strategy;

/**
 * Strategy Pattern
 * Allows switching payment algorithms at runtime without changing client code.
 */
public class PaymentContext {

    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void checkout(double amount) {
        if (strategy == null) throw new IllegalStateException("No payment strategy set");
        strategy.pay(amount);
    }
}
