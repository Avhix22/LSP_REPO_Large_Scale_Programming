# Question 1 — Answers

Avion Hicks · CSCI 363 Large Scale Programming · Final Exam · Fall 2026

## Part C — Design Explanation and Justification

### A. Pattern Identification

I used the **Strategy** pattern. Strategy defines a family of interchangeable
algorithms, puts each one in its own class behind a common interface, and lets
a context object switch between them at runtime.

My implementation has the three Strategy roles:

| Role | Class in my implementation |
|---|---|
| Strategy (common interface) | `PaymentStrategy`, with the single method `String pay(double amount)` |
| Concrete strategies | `CreditCardPayment`, `PayPalPayment`, `BankTransferPayment`. Each produces exactly one of the original messages. |
| Context | `PaymentProcessor`, which holds the selected strategy in the field `paymentStrategy` and delegates to it |

`setPaymentType(String)` looks up the strategy for the given name, using an
upper-case key so names are case-insensitive, and stores it in
`paymentStrategy`. `processPayment(double)` contains no conditional on the
payment type. Its only check is whether a strategy has been selected at all:
if none has, it throws `IllegalStateException`. Otherwise it calls
`paymentStrategy.pay(amount)`. Calling `setPaymentType` again on the same
`PaymentProcessor` swaps in a different strategy object, which is the runtime
switching the pattern provides.

### B. Design Justification

The problem is that one operation (processing a payment) has several
interchangeable versions, the client must be able to change versions while
the program runs, and more versions are expected. That is exactly what
Strategy is for. Here is how the refactored design improves on the original:

- **No if/else chain on payment type.** The original `processPayment` compared
  `paymentType` against "CREDIT", "PAYPAL" and "BANK" on every call. Now
  `processPayment(double)` is one delegation call, and polymorphism picks the
  behavior: `paymentStrategy.pay(amount)` runs `CreditCardPayment.pay`,
  `PayPalPayment.pay` or `BankTransferPayment.pay`.
- **Each behavior is encapsulated and independent.** Each payment message
  lives in its own class. Changing how PayPal payments are processed means
  editing only `PayPalPayment`, with no risk to the other two methods.
- **Open/Closed Principle.** A new payment method is a new class that
  implements `PaymentStrategy`, plus one `strategies.put(...)` line in the
  `PaymentProcessor` constructor. The existing strategy classes,
  `processPayment()` and `setPaymentType()` stay unchanged.
- **Runtime switching on one instance.** The original API took the type on
  every call. The new API lets the client choose a method once with
  `setPaymentType` and change it later on the same object, as
  `testSwitchingPaymentTypes` and `testSwitchBackToOriginalPaymentType`
  verify.
- **Behavior preserved.** Each concrete strategy builds its message with the
  same string concatenation as the original (`"Credit Card payment: $" +
  amount`), so numeric formatting is identical (`100.0`, `50.5`, `-10.0`). No
  amount validation was added. An unsupported name still raises
  `IllegalArgumentException("Unsupported payment type")`.
- **Each class is easier to test and reason about.** The strategies are small,
  stateless classes. `PaymentProcessor` holds one instance of each in a
  `Map<String, PaymentStrategy>`, so switching types never creates new
  objects.

## Part D — Requirements Evolution (Apple Pay and Google Pay)

To add Apple Pay and Google Pay to my implementation:

**Add two new classes**, each in its own file in
`org.howard.edu.lsp.finalexam.question1`:

- `ApplePayPayment implements PaymentStrategy`, whose `pay(double amount)`
  returns `"Apple Pay payment: $" + amount`.
- `GooglePayPayment implements PaymentStrategy`, whose `pay(double amount)`
  returns `"Google Pay payment: $" + amount`.

**Make one small change** to the `PaymentProcessor()` constructor. Register
the new strategies under their names so `setPaymentType` can find them:

```java
strategies.put("APPLEPAY", new ApplePayPayment());
strategies.put("GOOGLEPAY", new GooglePayPayment());
```

**Leave everything else unchanged:**

- The `PaymentStrategy` interface.
- `CreditCardPayment`, `PayPalPayment` and `BankTransferPayment`.
- `processPayment(double)`, which still just calls `paymentStrategy.pay(amount)`.
- `setPaymentType(String)`, whose map lookup and case-insensitive handling work
  for the new names automatically.

**Tests:** add JUnit tests to `PaymentProcessorTest` for an Apple Pay payment,
a Google Pay payment, and switching to them from an existing type.

The constructor registration is the only line of existing code that changes,
and it is one new entry per payment method, not a new branch in any
conditional. If the university wanted even that line to stay unchanged, a
small public method such as
`registerPaymentType(String name, PaymentStrategy strategy)` could let new
methods be registered from outside the class.
