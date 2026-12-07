# Question 3 — Part C: Justification of Proposed Design

Avion Hicks · CSCI 363 Large Scale Programming · Final Exam · Fall 2026

The proposed design (design.md) keeps the original's behavior and fixes each
deficiency identified in Part A (evaluation.md, D1–D7).

## D1 (god class, low cohesion) → one responsibility per class

The six jobs crammed into `processReservation()` each now have their own
class:

| Job | New home |
|---|---|
| Rates | `Facility` subclasses |
| Discounts | `DiscountPolicy` classes |
| Cost calculation | `Reservation` |
| Display | `ConfirmationPrinter` |
| Storage | `FileReservationRepository` |
| Notification | `ConsoleNotificationService` |
| Timestamp | the injected `Clock` |

`ReservationService` only coordinates the steps in the original order. Each
class now has a single reason to change. A rate change touches only one
`Facility` subclass, and a storage change touches only the repository, so
changes no longer risk breaking unrelated behavior.

## D2 (public data) → encapsulation

`Requester`, `Facility` and `Reservation` keep their data private and expose
only getters and meaningful operations (`calculateTotal`, `applyDiscount`).
`Reservation` checks that the hours are valid when it is created, so it can
never be in an invalid state. Clients depend on behavior, not on fields, so
internal representations can change freely.

## D3 (missing abstractions) → domain objects

The **Requester**, **Facility** and **Reservation** cards model the real
concepts. Data now sits next to the behavior that uses it:

- A facility knows its own hourly rate.
- A requester knows its own discount.
- A reservation knows its own total.

The total is no longer a local variable that vanishes. It belongs to the
`Reservation`, so it can be displayed, stored and used by future features
such as invoices or reports.

## D4 (type codes and conditionals) → polymorphism and Open/Closed

The rate `if/else` chain is replaced by **inheritance**. `Classroom`,
`ConferenceRoom` and `Auditorium` each supply their rate by overriding
`Facility`'s abstract hourly rate. The discount chain is replaced by the
**Strategy** pattern: `StudentDiscount`, `FacultyDiscount` and `NoDiscount`
implement `DiscountPolicy`. `Reservation` simply calls
`facility.calculateBaseCost(hours)` and `requester.applyDiscount(...)` without
asking what type either one is.

Adding a gymnasium or an alumni discount now means *adding* a class plus one
registration entry in `FacilityFactory` or `DiscountPolicyFactory`. No
existing pricing code is edited. The conversion from type names to objects
happens once, in those two factories. They also preserve the original
behavior: "Unsupported facility type" for unknown facilities, and full price
for unknown requester types. The rest of the system works with objects the
compiler checks, not strings.

## D5 (tight coupling) → depending on abstractions

`ReservationService` depends on the `ReservationRepository` and
`NotificationService` *interfaces* and on an injected `Clock`. It does not
depend on `FileWriter`, `System.out` or `LocalDateTime.now()`. This follows
the Dependency Inversion Principle. Moving to a database means writing a new
`DatabaseReservationRepository`; the service is untouched. The pricing classes
are pure objects with no input or output, so they can be unit-tested directly.
The service can be tested with fake repositories and notifiers and a fixed
clock.

## D6 (presentation mixed with logic) → `ConfirmationPrinter`

All confirmation text and layout live in `ConfirmationPrinter`, separate from
the cost calculation in `Reservation`. The same `Reservation` could be shown
on a web page or in an email by adding another presenter, without duplicating
the pricing logic.

## D7 (notification buried in processing) → `NotificationService`

Notification is its own responsibility behind an interface.
`ConsoleNotificationService` reproduces today's "Sending confirmation to …"
message. A real `EmailNotificationService`, or an SMS service, can be added
and injected into `ReservationService` without editing any existing class.

## Conclusion

The original design had one large procedural class. The proposed design has
small, cohesive, encapsulated classes that collaborate through well-defined
responsibilities. It uses inheritance and the Strategy pattern where behavior
varies by type, and interfaces where infrastructure may change. The
application's output stays the same, but the anticipated expansion (new
facilities, new requester categories, new storage, real notifications) becomes
a matter of *adding* classes instead of repeatedly editing one fragile method.
That is exactly the flexibility the university asked for before further
development.
