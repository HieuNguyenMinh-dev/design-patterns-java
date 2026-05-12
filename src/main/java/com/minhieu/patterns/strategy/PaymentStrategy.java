package com.minhieu.patterns.strategy;

/**
 * Strategy interface for payment processing.
 * Each concrete strategy implements a different payment method.
 */
public interface PaymentStrategy {
    void pay(double amount);
    String getPaymentMethodName();
}
