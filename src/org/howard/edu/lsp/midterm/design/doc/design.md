# Proposed Design — CRC Cards

The redesign gives each abstraction from the original `CourseRegistration` its own class with private data. `RegistrationService` coordinates the steps; every other class does one job.

---

**Class:** Student

**Responsibilities:**
- Store student ID, name, and email address
- Provide student details
- Validate its own contact information

**Collaborators:** None

---

**Class:** Course

**Responsibilities:**
- Store course code and credit hours
- Provide course details
- Validate that credit hours are positive

**Collaborators:** None

---

**Class:** Registration

**Responsibilities:**
- Record that one student is registered for one course
- Store the tuition amount and the time of registration
- Provide registration details

**Collaborators:** Student, Course

---

**Class:** TuitionCalculator

**Responsibilities:**
- Calculate tuition from credit hours and the per-credit rate
- Apply the heavy-load discount based on the student's total credit hours for the term
- Hold the tuition rate, discount threshold, and discount percentage

**Collaborators:** Course

---

**Class:** RegistrationRepository

**Responsibilities:**
- Save registration records
- Handle storage errors and report failure to the caller
- Close storage resources properly

**Collaborators:** Registration

---

**Class:** ConfirmationNotifier

**Responsibilities:**
- Build the confirmation message for a registration
- Send the confirmation to the student

**Collaborators:** Registration, Student

---

**Class:** RegistrationLogger

**Responsibilities:**
- Record when each registration was processed

**Collaborators:** Registration

---

**Class:** RegistrationService

**Responsibilities:**
- Coordinate the registration process: calculate tuition, create the registration, save it, send the confirmation, and log it
- Send a confirmation only after the registration is saved successfully
- Return the completed registration, or report failure, to the caller

**Collaborators:** Student, Course, Registration, TuitionCalculator, RegistrationRepository, ConfirmationNotifier, RegistrationLogger
