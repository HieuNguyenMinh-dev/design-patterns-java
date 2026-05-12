package com.minhieu.patterns.strategy;

/**
 * Concrete Strategy: Credit Card payment implementation.
 */
public class CreditCardPayment implements PaymentStrategy {

    private final String cardNumber;
    private final String cardHolder;
    private final String cvv;

    public CreditCardPayment(String cardNumber, String cardHolder, String cvv) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.cvv = cvv;
    }

    @Override
    public void pay(double amount) {
        String maskedCard = "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
        System.out.printf("[CreditCard] Charging $%.2f to card %s (holder: %s)%n",
                amount, maskedCard, cardHolder);
    }

    @Override
    public String getPaymentMethodName() {
        return "Credit Card";
    }
}
