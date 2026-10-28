# Design Evaluation — CourseRegistration

`CourseRegistration` mixes several unrelated responsibilities into one class with one long method and exposes all of its data publicly. The issues below are grouped by the Arthur Riel heuristic each one violates.

## 1. Public data breaks encapsulation

**Heuristic: All data should be hidden within its class.**

All five fields (`studentId`, `studentName`, `email`, `courseCode`, `creditHours`) are `public`. Any other class can read or change them at any time, for example setting `creditHours` to `-5` or `email` to an invalid address. The class cannot enforce rules on its own data, and if the representation changes (say, storing the student as an object instead of three strings), every class that touches these fields must change too.

## 2. One class doing everything (a god class)

**Heuristics: Do not create god classes. A class should capture one and only one key abstraction.**

`registerStudent()` performs five separate jobs:

1. Calculates tuition.
2. Applies a discount rule.
3. Prints a confirmation.
4. Writes the record to a file.
5. Sends an email and logs a timestamp.

These are different abstractions (pricing, presentation, persistence, notification, and logging) living in one method. A change to any one of them, such as a new tuition rate, a database instead of a file, or text messages instead of email, forces an edit to the same method. That raises the risk that a change to one concern breaks another, and makes each concern impossible to test separately.

## 3. Two key abstractions in one class

**Heuristics: Keep related data and behavior in one place. Spin off non-related information into another class.**

The class combines data about a **student** (`studentId`, `studentName`, `email`) with data about a **course** (`courseCode`, `creditHours`). These are separate real-world things with their own lifetimes: one student registers for many courses, and one course has many students. Storing them together means student details are duplicated in every registration, and updating a student's email would require finding every `CourseRegistration` that contains it.

## 4. Business logic tied to output and infrastructure

**Heuristic: The model should never be dependent on the interface; the interface should be dependent on the model.**

Tuition calculation is mixed in with `System.out.println` calls and a hard-coded `FileWriter("registrations.txt")`. The core rule (how much a student owes) cannot be reused or tested without also printing to the console and writing to a file. Changing the storage location or the output format means editing the same code that computes money.

## 5. Correctness and maintainability problems

- **The discount rule is applied to the wrong unit.** The class represents one course, but the heavy-load discount (`creditHours >= 12`) is a rule about a student's total semester load. A single course rarely has 12 credit hours, so the discount effectively never applies, and a student taking four 3-credit courses never receives it.
- **Hard-coded values.** The rate (`750.0`), discount threshold (`12`), discount (`0.90`), and file name are buried in the method, so policy changes require code changes.
- **Errors are swallowed.** The `catch (Exception e)` prints a stack trace and continues. The method still prints a confirmation and "sends" an email even if saving the registration failed, so a student can be told they are registered when no record exists.
- **Resource leak.** If `write()` throws, `writer.close()` is never called. A try-with-resources block would close the file in all cases.
- **No results returned.** The method returns `void`, so callers cannot get the computed tuition or learn whether registration succeeded.
- **Misleading behavior.** "Sending confirmation email" only prints a line; no email is sent.

## Summary

Because one public-data class owns pricing, persistence, notification, and logging for two different abstractions, it is hard to change safely, hard to test, and already produces incorrect results (the discount). Splitting it into focused classes with private data, as proposed in `design.md`, addresses each of these issues.
