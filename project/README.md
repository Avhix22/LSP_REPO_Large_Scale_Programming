# Howard University Event Registration System

Avion Hicks · CSCI 363 Large Scale Programming · Semester Capstone, Option #2 · Fall 2026

A Java application that manages campus events, attendees and event
registrations for Howard University Student Affairs. As the project
description specifies, the functionality is demonstrated through JUnit 5 tests;
there is no GUI, menu or driver program.

## Deliverables in this folder

| File | Contents |
|---|---|
| `LSP_Project.zip` | The official software submission: project source code (`src/`) and JUnit 5 tests (`test/`) only |
| `README.md` | This file |
| `CloudArchitecture.pdf` | How the system could be hosted on AWS, with an architecture diagram |

The same code is in the repository at
`src/org/howard/edu/lsp/project/` and `test/org/howard/edu/lsp/project/`.

## Requirements

- **JDK 17 or newer** (`javac -version` to check). The code uses only Java 17 features; it was built and tested on JDK 25.
- **JUnit 5**, in the form of the single "console standalone" jar, which
  contains JUnit Jupiter and the launcher that runs the tests:
  [junit-platform-console-standalone-1.11.4.jar](https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar)

No other libraries, and no Maven or Gradle, are needed.

## How to compile and run

Run these commands from the folder that contains `src/` and `test/`: either the
repository root or the folder where `LSP_Project.zip` was extracted.

### macOS / Linux

```bash
# 1. Download JUnit 5 (once)
mkdir -p lib
curl -L -o lib/junit-platform-console-standalone-1.11.4.jar \
  https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar

# 2. Compile the application and the tests into out/
javac -d out -cp lib/junit-platform-console-standalone-1.11.4.jar \
  $(find src/org/howard/edu/lsp/project test/org/howard/edu/lsp/project -name "*.java")

# 3. Run every test
java -jar lib/junit-platform-console-standalone-1.11.4.jar execute \
  -cp out --select-package org.howard.edu.lsp.project
```

### Windows (PowerShell)

```powershell
# 1. Download JUnit 5 (once)
mkdir lib -Force
Invoke-WebRequest -OutFile lib\junit-platform-console-standalone-1.11.4.jar `
  https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar

# 2. Compile the application and the tests into out\
javac -d out -cp lib\junit-platform-console-standalone-1.11.4.jar `
  (Get-ChildItem -Recurse -Filter *.java src\org\howard\edu\lsp\project, test\org\howard\edu\lsp\project).FullName

# 3. Run every test
java -jar lib\junit-platform-console-standalone-1.11.4.jar execute `
  -cp out --select-package org.howard.edu.lsp.project
```

### Expected result

The launcher prints a tree of test names, followed by a summary ending in:

```
[       117 tests successful      ]
[         0 tests failed          ]
```

### In an IDE

Mark `src` as a source folder and `test` as a test source folder, then add
JUnit 5 to the build path. In VS Code with the Java Extension Pack, choose
"Enable Java Tests" and select JUnit Jupiter. In Eclipse, choose
**Build Path → Add Libraries → JUnit 5**. In IntelliJ, add JUnit 5 when
prompted. Then run the `org.howard.edu.lsp.project` test package.

### Generating the JavaDoc (optional)

```bash
javadoc -d doc -sourcepath src -subpackages org.howard.edu.lsp.project
```

## Design

All classes are in the base package `org.howard.edu.lsp.project`.

| Class | Responsibility |
|---|---|
| `EventRegistrationSystem` | The single entry point. Creates, looks up and lists events, attendees and registrations; enforces unique identifiers; answers the two queries (attendees for an event, events for an attendee). |
| `Event` | One event and its registrations. Enforces the rules that belong to a single event: only an OPEN event accepts registrations, capacity is never exceeded, no attendee registers twice, and changes are allowed only before the event date. |
| `Attendee` | One person who may attend events. Immutable. |
| `Registration` | Links exactly one attendee to exactly one event, with an identifier, a timestamp and an ACTIVE/CANCELED status. |
| `EventStatus`, `RegistrationStatus` | The allowed statuses (OPEN, CLOSED, CANCELED and ACTIVE, CANCELED). |
| `Validation` | Shared argument checks (package-private). |
| `exception.*` | One custom exception per invalid operation (below). |

**Encapsulation.** Anyone can *read* an `Event` or `Registration`, but the
methods that *change* them (`register`, `update`, `close`, `cancel`) are
package-private. Code outside the package must therefore go through
`EventRegistrationSystem`, so no caller can bypass a business rule. Lists are
returned as read-only copies.

**Testable time.** The system takes a `java.time.Clock`. The default
constructor uses the real clock. The tests pass a fixed clock, so the "before
the event date" rule and the registration timestamps are checked
deterministically.

### Custom exceptions

Every exception extends `EventRegistrationException` (unchecked), so callers
can catch every business rule violation with one type, or a specific one when
they need to.

| Exception | Thrown when |
|---|---|
| `DuplicateEventException` | An event identifier is already used |
| `DuplicateAttendeeException` | An attendee identifier is already used |
| `EventNotFoundException` | No event has the given identifier |
| `AttendeeNotFoundException` | No attendee has the given identifier |
| `RegistrationNotFoundException` | No registration has the given identifier |
| `EventNotOpenException` | Registering for a CLOSED or CANCELED event |
| `DuplicateRegistrationException` | The attendee is already registered for the event |
| `EventCapacityExceededException` | The event is full |
| `InvalidEventStateException` | Closing an event that is not OPEN, or canceling one twice |
| `InvalidEventUpdateException` | Modifying an event on or after its date, a canceled event, or lowering capacity below current registrations |
| `InvalidRegistrationStateException` | Canceling a registration that is already canceled |

Missing or malformed input (a null or blank name, a capacity below 1, an
invalid email address) is a programming error rather than a business rule, so
it is reported with Java's standard `IllegalArgumentException`.

### How the requirements are interpreted

Where the project description leaves a detail open, the code makes the
following choices. All of them are covered by tests.

- **"Prior to the event date"** means before the event's calendar day. Changes
  are rejected from midnight on the day of the event onward. An event also
  cannot be moved to a date in the past.
- **Closing** is allowed only from OPEN. **Canceling** is allowed from OPEN or
  CLOSED. CANCELED is final: a canceled event cannot be modified, closed or
  canceled again.
- **Existing registrations** are kept when an event is closed or canceled. Only
  *new* registrations are blocked.
- **"No attendee may register more than once"** means no attendee may hold two
  *active* registrations for the same event. After canceling, the attendee may
  register again; this creates a new registration with a new identifier, and
  the canceled one stays on record.
- **Capacity** cannot be lowered below the number of active registrations,
  because that would mean the capacity is exceeded.
- **Registration identifiers** are generated by the system (`REG-1`, `REG-2`,
  …). A rejected registration does not use up an identifier.
- **Identifiers** are case-sensitive, and surrounding spaces are ignored.

## Test coverage

117 JUnit 5 tests in `test/org/howard/edu/lsp/project/`:

| Test class | Covers |
|---|---|
| `EventRegistrationSystemTest` | Every functional requirement, each in its own `@Nested` group (create, retrieve, update, close and cancel events; create and retrieve attendees; register; cancel registrations; queries), plus an end-to-end test that walks through all six business rules |
| `EventTest` | Seat counting, capacity boundaries (capacity 1, exactly full, one over), status transitions, update rules including the day-before and day-of boundaries |
| `AttendeeTest` | Construction, trimming, rejection of blank fields and malformed emails, equality |
| `RegistrationTest` | Construction, cancellation, double cancellation, equality |
| `ExceptionHierarchyTest` | Every custom exception keeps its message and extends `EventRegistrationException` |

Each test checks results with assertions, covering normal paths, exception
paths, and boundary and edge cases.
