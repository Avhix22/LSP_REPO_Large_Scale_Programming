# Design Rationale — Evolving Requirements

The design in `design.md` already isolates storage in `RegistrationRepository` and notification in `ConfirmationNotifier`, so the new requirements only change those two cards and how they are chosen. `RegistrationService`, `TuitionCalculator`, `Student`, `Course`, and `Registration` do not change their responsibilities.

## Storage: file or database

`RegistrationRepository` becomes an abstract type (an interface or abstract class) whose responsibility is "save registration records". Two classes implement it:

**Class:** FileRegistrationRepository
**Responsibilities:** Save registration records to a local file; handle file errors and close the file properly
**Collaborators:** Registration

**Class:** DatabaseRegistrationRepository
**Responsibilities:** Save registration records to a database; handle connection errors and close connections properly
**Collaborators:** Registration

`RegistrationService` keeps the collaborator `RegistrationRepository` and calls the same save operation without knowing which kind it has.

## Confirmation: email or text message

`ConfirmationNotifier` becomes an abstract type whose responsibility is "send a confirmation to the student". Two classes implement it:

**Class:** EmailNotifier
**Responsibilities:** Send the confirmation to the student's email address
**Collaborators:** Registration, Student

**Class:** TextMessageNotifier
**Responsibilities:** Send the confirmation to the student's phone number
**Collaborators:** Registration, Student

To support text messages, the **Student** card gains a responsibility: store the student's phone number and preferred contact method.

## Who chooses the implementation

A new card handles the selection:

**Class:** RegistrationConfiguration
**Responsibilities:** Read the deployment environment's settings; create the correct repository (file or database) and the correct notifier (email or text); supply them to `RegistrationService`
**Collaborators:** RegistrationService, FileRegistrationRepository, DatabaseRegistrationRepository, EmailNotifier, TextMessageNotifier

## Key decision: the choice of storage does not belong to RegistrationService

`RegistrationService` could check the environment itself (for example, `if (environment.equals("PROD")) use the database else use the file`), but I assign that responsibility to `RegistrationConfiguration` instead. `RegistrationService`'s responsibility is the registration workflow, and deciding which storage technology a deployment uses is a separate concern. If the service made the choice, every new storage option (such as cloud storage) would mean editing the workflow class and adding another branch, the same kind of conditional that made the original class hard to extend. With the choice moved to configuration, adding a storage option means writing one new `RegistrationRepository` class and one line in `RegistrationConfiguration`, while `RegistrationService` and its tests stay unchanged.
