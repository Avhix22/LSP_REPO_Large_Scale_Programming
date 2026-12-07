package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Context class of the Strategy pattern: processes tuition payments by
 * delegating to the currently selected {@link PaymentStrategy}.
 *
 * <p>The client selects a payment method by name with
 * {@link #setPaymentType(String)} and can change it at any time on the same
 * instance. {@link #processPayment(double)} contains no payment-type
 * conditional logic; it simply calls the selected strategy.</p>
 */
public class PaymentProcessor {

    /** Message used when a payment type name is not supported. */
    private static final String UNSUPPORTED_MESSAGE = "Unsupported payment type";

    /** The available strategies, keyed by upper-case payment type name. */
    private final Map<String, PaymentStrategy> strategies = new HashMap<>();

    /** The strategy used by {@link #processPayment(double)}; null until one is selected. */
    private PaymentStrategy paymentStrategy;

    /**
     * Creates a processor that supports the "CREDIT", "PAYPAL" and "BANK"
     * payment types. No payment type is selected yet.
     */
    public PaymentProcessor() {
        strategies.put("CREDIT", new CreditCardPayment());
        strategies.put("PAYPAL", new PayPalPayment());
        strategies.put("BANK", new BankTransferPayment());
    }

    /**
     * Selects the payment method used by later calls to
     * {@link #processPayment(double)}. Names are case-insensitive. If the name
     * is not supported, the previously selected method (if any) stays in
     * effect.
     *
     * @param paymentType "CREDIT", "PAYPAL" or "BANK", in any letter case
     * @throws IllegalArgumentException with the message
     *         "Unsupported payment type" if the name is null or not supported
     */
    public void setPaymentType(String paymentType) {
        if (paymentType == null) {
            throw new IllegalArgumentException(UNSUPPORTED_MESSAGE);
        }
        PaymentStrategy strategy = strategies.get(paymentType.toUpperCase(Locale.ROOT));
        if (strategy == null) {
            throw new IllegalArgumentException(UNSUPPORTED_MESSAGE);
        }
        paymentStrategy = strategy;
    }

    /**
     * Processes a payment with the currently selected payment method.
     *
     * @param amount the payment amount; zero and negative amounts are not
     *        validated, matching the original behavior
     * @return the payment message produced by the selected payment method
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (paymentStrategy == null) {
            throw new IllegalStateException("No payment type has been selected");
        }
        return paymentStrategy.pay(amount);
    }
}
