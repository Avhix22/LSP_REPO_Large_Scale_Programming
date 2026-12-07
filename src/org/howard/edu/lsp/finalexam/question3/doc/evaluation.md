# Question 3 — Part A: Object-Oriented Design Evaluation

Avion Hicks · CSCI 363 Large Scale Programming · Final Exam · Fall 2026

`ReservationProcessor` puts the whole reservation system in one class with
public fields and a single method, `processReservation()`. The deficiencies
below break the object-oriented principles and design heuristics discussed in
class. Each one is numbered (D1–D7) so the CRC design and justification can
refer back to it.

## D1. A "god class" with low cohesion: many unrelated responsibilities

`processReservation()` performs at least six separate jobs in one method:

1. Looks up an hourly rate from the facility type.
2. Applies a discount based on the requester type.
3. Formats and prints a confirmation (`System.out.println("Reservation Confirmation")` …).
4. Stores a record by appending to `reservations.txt` with a `FileWriter`.
5. Sends the confirmation notification (`"Sending confirmation to " + requesterEmail`).
6. Timestamps the processing (`LocalDateTime.now()`).

This breaks the **Single Responsibility Principle** and the heuristic that a
class should capture one key abstraction. The class has many reasons to
change: a rate change, a discount change, a new output format, a move from a
text file to a database, or switching notification from console to real email.
All of these edits land in the same method, so any change risks breaking the
others. The class's name, a "processor", is a verb disguised as a noun. That
is a classic sign of a procedural design written in Java syntax: one big
procedure working on data, rather than objects that collaborate.

## D2. No encapsulation: all data is public

`requesterName`, `requesterEmail`, `facilityName`, `facilityType`,
`requesterType` and `hours` are all `public` fields. This breaks the
heuristic that all data should be hidden inside its class. Any code can put
the object into an invalid or inconsistent state between calls. For example,
it can set `hours` to a negative number, or `facilityType` to `"GYM"`. The
class has no way to enforce invariants, and clients depend directly on its
internal representation. That representation can then never change without
breaking every client.

## D3. Missing abstractions: requester, facility and reservation are not objects

The problem domain contains a **Requester**, a **Facility** and a
**Reservation**. None of them is modeled as a class. Instead, their data is
flattened into fields of the processor: the requester's name and email, the
facility's name and type, and the reservation's hours. The reservation's most
important value, its `total` cost, is only a local variable. It is printed and
written to a file, and then it disappears. It is never stored or returned, so
no other part of the system can use it. This breaks the heuristic of keeping
related data and behavior together. A facility's hourly rate belongs with the
facility, and a requester's discount belongs with the requester. Here both
are buried as `if` statements inside the processor.

## D4. Type codes and conditional logic instead of polymorphism

`facilityType` and `requesterType` are type codes stored as `String`s, and the
behavior is chosen by `if/else if` chains (`"CLASSROOM"` → 50.0,
`"CONFERENCE_ROOM"` → 100.0, `"AUDITORIUM"` → 250.0; `"STUDENT"` → 0.50,
`"FACULTY"` → 0.75). Behavior that varies by type is exactly what inheritance
and polymorphism are for. Using conditionals instead means:

- **It breaks the Open/Closed Principle.** Adding a facility type, such as a
  gymnasium, or a requester type, such as alumni, requires *editing*
  `processReservation()` instead of adding a new class. The university says
  the application will expand, so this cost will recur.
- Rates and discount factors are magic numbers hard-coded in the method, not
  properties of the objects they describe.
- Type strings are not checked by the compiler. A misspelled `"Faculty"`
  silently falls through and is charged full price.

## D5. Tight coupling to concrete infrastructure

The business logic is hard-wired to specific technologies:

- `System.out` for both the confirmation and the "email".
- `new FileWriter("reservations.txt", true)` with a hard-coded file name and
  CSV format.
- `LocalDateTime.now()` for the time.

This breaks the **Dependency Inversion Principle**: the high-level policy
("process a reservation") depends directly on low-level details instead of
abstractions. These details cannot be replaced without editing the class:
storing reservations in a database, sending a real email, or using a fixed
clock. The pricing logic also cannot be reused or tested without printing to
the console and writing to a file on disk.

## D6. Presentation mixed with business logic

The confirmation text and its layout ("Requester: ", "Facility: ", "Hours: ",
"Total: $") are produced in the same method that computes the cost. This
mixes the user interface with the domain logic. The same reservation cannot be
shown another way, for example on a web page, in an email body or in a report,
without duplicating or rewriting the calculation.

## D7. A misleading notification responsibility

"Sending confirmation to …" is just another line printed to the console in
the middle of the processing method. Notification is a separate concern with
its own collaborators, such as an email service. Because it is not separated
behind an abstraction, the design cannot support real notification channels
(email, SMS) or more than one channel. Every such change would again require
editing `processReservation()`.

## Summary

`ReservationProcessor` is a procedural script in an object-oriented language.
It has one class, one method and public data, with type codes in place of
polymorphism and direct dependencies on the console, the file system and the
system clock. It has low cohesion (D1, D6, D7), no encapsulation (D2), missing
domain abstractions (D3), conditional logic that breaks Open/Closed (D4), and
tight coupling (D5). Those are the problems a redesign must fix before the
application can grow.
