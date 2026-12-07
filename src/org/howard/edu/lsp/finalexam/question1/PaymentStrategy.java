package org.howard.edu.lsp.finalexam.question1;

/**
 * Strategy interface for processing a tuition payment.
 *
 * <p>Each payment method (Credit Card, PayPal, Bank Transfer, ...) is a
 * separate class that implements this interface. {@link PaymentProcessor}
 * holds one strategy at a time and delegates to it, so a new payment method
 * can be added by writing a new class instead of editing existing code.</p>
 */
public interface PaymentStrategy {

    /**
     * Processes a payment of the given amount and describes the result.
     *
     * @param amount the payment amount; zero and negative amounts are passed
     *        through unchanged, as in the original implementation
     * @return a message describing the processed payment
     */
    String pay(double amount);
}
