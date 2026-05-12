package com.minhhieu.patterns.behavioral.strategy;

public class PayPalPayment implements PaymentStrategy {
    private final String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("[PAYPAL] Charged $%.2f via PayPal account: %s%n", amount, email);
    }
}
