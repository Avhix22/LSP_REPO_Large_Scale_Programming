# Question 3 — Part B: Proposed Improved Design Using CRC Cards

Avion Hicks · CSCI 363 Large Scale Programming · Final Exam · Fall 2026

The redesign splits `ReservationProcessor` into small classes, each with one
responsibility. It models the domain concepts (Facility, Requester,
Reservation) as objects and replaces the type-code conditionals with
polymorphism. It also puts the console, the file and notification behind
interfaces. Existing functionality is preserved:

- the same hourly rates (50 / 100 / 250);
- the same discounts (student 50%, faculty 75%, everyone else full price);
- the same confirmation lines, file record and notification message, in the
  same order;
- the same "Unsupported facility type" error.

Cards are grouped by role.

## Domain classes

---

**Class:** `Reservation`

**Responsibilities:**
- Know the requester, the facility, the number of hours and when it was processed
- Ensure the number of hours is valid when it is created
- Calculate its total cost: the facility's cost for the hours, with the requester's discount applied
- Provide its details (requester, facility, hours, total, time) to the classes that display, store or announce it

**Collaborators:** `Requester`, `Facility`

---

**Class:** `Facility` (abstract superclass)

**Responsibilities:**
- Know its name
- Know its hourly rate (abstract; each subclass supplies its own)
- Calculate its base cost for a number of hours (hourly rate × hours)

**Collaborators:** none

---

**Class:** `Classroom` (subclass of `Facility`)

**Responsibilities:**
- Supply the classroom hourly rate ($50.00)

**Collaborators:** none

---

**Class:** `ConferenceRoom` (subclass of `Facility`)

**Responsibilities:**
- Supply the conference room hourly rate ($100.00)

**Collaborators:** none

---

**Class:** `Auditorium` (subclass of `Facility`)

**Responsibilities:**
- Supply the auditorium hourly rate ($250.00)

**Collaborators:** none

---

**Class:** `Requester`

**Responsibilities:**
- Know the requester's name and email address (private, with getters only)
- Know which discount policy applies to this requester
- Apply that discount to a base cost

**Collaborators:** `DiscountPolicy`

---

**Class:** `DiscountPolicy` (interface — Strategy)

**Responsibilities:**
- Define how a discount is applied to a base cost

**Collaborators:** none

---

**Class:** `StudentDiscount` (implements `DiscountPolicy`)

**Responsibilities:**
- Charge students 50% of the base cost

**Collaborators:** none

---

**Class:** `FacultyDiscount` (implements `DiscountPolicy`)

**Responsibilities:**
- Charge faculty 75% of the base cost

**Collaborators:** none

---

**Class:** `NoDiscount` (implements `DiscountPolicy`)

**Responsibilities:**
- Charge the full base cost (all other requesters, as in the original)

**Collaborators:** none

---

## Creation classes (turn the incoming type names into objects)

---

**Class:** `FacilityFactory`

**Responsibilities:**
- Create the correct `Facility` subclass from a facility type name ("CLASSROOM", "CONFERENCE_ROOM", "AUDITORIUM") and a facility name
- Reject an unknown facility type with "Unsupported facility type"
- Be the only place that maps facility type names to classes

**Collaborators:** `Facility`, `Classroom`, `ConferenceRoom`, `Auditorium`

---

**Class:** `DiscountPolicyFactory`

**Responsibilities:**
- Return the `DiscountPolicy` for a requester type name ("STUDENT", "FACULTY")
- Return `NoDiscount` for any other requester type, matching the original behavior
- Be the only place that maps requester type names to discount policies

**Collaborators:** `DiscountPolicy`, `StudentDiscount`, `FacultyDiscount`, `NoDiscount`

---

## Coordination class

---

**Class:** `ReservationService`

**Responsibilities:**
- Process a reservation request from start to finish, in the original order:
  create the `Reservation` (timestamped from the clock), display the
  confirmation, save the record, send the notification, display the
  processing time
- Coordinate the other objects without doing their work itself (no pricing,
  formatting, file or notification code)
- Receive its collaborators through its constructor (dependency injection), so
  they can be replaced

**Collaborators:** `Reservation`, `FacilityFactory`, `DiscountPolicyFactory`, `Requester`, `ConfirmationPrinter`, `ReservationRepository`, `NotificationService`, `java.time.Clock`

---

## Infrastructure classes (behind interfaces)

---

**Class:** `ConfirmationPrinter`

**Responsibilities:**
- Format and display the confirmation: "Reservation Confirmation", "Requester: …", "Facility: …", "Hours: …", "Total: $…"
- Display "Reservation processed at …" with the reservation's processing time

**Collaborators:** `Reservation`

---

**Class:** `ReservationRepository` (interface)

**Responsibilities:**
- Define how a reservation record is saved

**Collaborators:** `Reservation`

---

**Class:** `FileReservationRepository` (implements `ReservationRepository`)

**Responsibilities:**
- Append the record "requesterName,facilityName,hours,total" to `reservations.txt`
- Handle file errors (I/O exceptions) so they do not leak into the business logic

**Collaborators:** `Reservation`

---

**Class:** `NotificationService` (interface)

**Responsibilities:**
- Define how a requester is notified that their reservation is confirmed

**Collaborators:** `Reservation`, `Requester`

---

**Class:** `ConsoleNotificationService` (implements `NotificationService`)

**Responsibilities:**
- Notify the requester by printing "Sending confirmation to <email>" (the original behavior)

**Collaborators:** `Reservation`, `Requester`

---

## Relationships at a glance

- `Classroom`, `ConferenceRoom` and `Auditorium` **inherit** from `Facility`.
- `StudentDiscount`, `FacultyDiscount` and `NoDiscount` **implement** `DiscountPolicy` (Strategy pattern).
- `FileReservationRepository` implements `ReservationRepository`, and
  `ConsoleNotificationService` implements `NotificationService`.
- A `Reservation` **has** one `Requester` and one `Facility`, and a `Requester` **has** one `DiscountPolicy`.
- `ReservationService` **uses** the two factories to build the objects. It
  then uses `ConfirmationPrinter`, `ReservationRepository` and
  `NotificationService`. It depends only on the two interfaces, not on the
  file and console classes that implement them.
