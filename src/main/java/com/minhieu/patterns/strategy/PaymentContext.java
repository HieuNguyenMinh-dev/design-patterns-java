package com.minhieu.patterns.strategy;

/**
 * Context class that uses a PaymentStrategy.
 * The client sets the strategy and calls executePayment.
 */
public class PaymentContext {

    private PaymentStrategy strategy;

    public PaymentContext(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(double amount) {
        System.out.println("Processing payment via: " + strategy.getPaymentMethodName());
        strategy.pay(amount);
    }

    public static void main(String[] args) {
        PaymentContext context = new PaymentContext(
                new CreditCardPayment("1234-5678-9012-3456", "John Doe", "123"));
        context.executePayment(99.99);

        System.out.println("--- Switching payment method ---");

        context.setStrategy(new PaypalPayment("john.doe@example.com"));
        context.executePayment(49.99);
    }
}
