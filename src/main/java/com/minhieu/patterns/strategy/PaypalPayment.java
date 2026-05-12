package com.minhieu.patterns.strategy;

/**
 * Concrete Strategy: PayPal payment implementation.
 */
public class PaypalPayment implements PaymentStrategy {

    private final String email;

    public PaypalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("[PayPal] Sending $%.2f payment request to PayPal account: %s%n",
                amount, email);
    }

    @Override
    public String getPaymentMethodName() {
        return "PayPal";
    }
}
