# Development Log — Question 1 (Library Lending System)

## Resources used

| Resource | How it helped |
|---|---|
| **Claude (Anthropic), through the Claude Code extension in VS Code**, October 28, 2026 | I pasted the full midterm prompt. Claude wrote `Book.java` and `Library.java` with their Javadoc, copied the provided `Driver.java` into the package unchanged, wrote `crccards.md`, compiled the code, and ran the Driver. |
| Java SE 21 compiler and runtime (Eclipse Temurin) | Used to compile the classes and run the instructor-provided Driver. |

No websites, lecture notes, or books were consulted.

## Verification

The provided Driver was run without modification and reported:

```text
RESULT: 44 PASSED, 0 FAILED
FUNCTIONAL SCORE: 25.00 / 25
```

The `javadoc` tool was also run on `Book.java` and `Library.java` and reported no errors.

## Design choice

`Library` stores books in a `HashMap<String, Book>` keyed by ISBN. This gives constant-time lookup for `findBook`, `borrowBook` and `returnBook`, and makes duplicate ISBNs easy to reject with `containsKey`. `getBooksSortedByIsbn()` copies the values into a new `ArrayList` and sorts the copy by ISBN, so the library's own contents are never changed.

## How the transcript below was produced

Claude Code runs inside VS Code and does not produce a public claude.ai share URL, so the complete conversation is reproduced here instead. It was generated directly from the session file that Claude Code saves on my computer. Every message I typed and every reply Claude wrote is included word for word, in order, starting from the message where I pasted the midterm. Where Claude created a file or ran a command, a bracketed line records that action; the created files are the ones submitted in this repository. The record ends at the step where Claude generated this transcript; the only later activity was committing and pushing these files.

The same single conversation covered Questions 1, 2 and 3, so the identical transcript appears in each question's development log. Question 4 was written by me without AI, as the exam requires.

## Complete AI conversation transcript

### Me

```text
HOWARD UNIVERSITY
Department of Electrical Engineering and Computer Science
CSCI 363: Large Scale Programming – Midterm Examination
Fall 2026  |  Questions 1–4  |  Total: 100 points
Submission Package Structure
Use the following structure in your GitHub repository. The bracketed entry represents Java files you must determine and create for Question 3; it is not a literal filename.
org/
└── howard/
    └── edu/
        └── lsp/
            └── midterm/
                ├── crccards/                         (Question 1)
                │   ├── Book.java
                │   ├── Library.java
                │   ├── Driver.java
                │   └── doc/
                │       ├── crccards.md
                │       └── development_log.md
                ├── design/                           (Question 2)
                │   └── doc/
                │       ├── evaluation.md
                │       ├── design.md
                │       ├── design_rationale.md
                │       └── development_log_q2.md
                ├── inheritance/                     (Question 3)
                │   ├── Driver.java
                │   ├── [Your implementation .java files]
                │   └── doc/
                │       └── development_log_q3.md
                └── reflection/                        (Question 4)
                    └── doc/
                        └── ai_reflection.md
All Java files must declare the package matching their directory. Markdown files belong in the corresponding doc directory. Do not submit compiled .class files or IDE-specific project files.
Question 1 – Implement Classes from CRC Cards (35 points)
The following CRC cards describe a Library Lending System. Implement the required Java classes and satisfy all specified behaviors and business rules.
General Requirements
Each Java class must be in its own .java file, using package org.howard.edu.lsp.midterm.crccards.
Do not modify the instructor-provided Driver.java. Your solution must compile and execute with it.
Library must select an appropriate Java Collections Framework data structure.
All classes and public methods require Javadoc comments.
Push your solution to your GitHub repository early and often. Only repository contents at the end of the exam will be graded.
Resources permitted: notes, books, internet, and AI tools. Collaboration or consultation with another person is prohibited.
CRC Cards
Class
Responsibilities
Collaborators
Book
Store book information; maintain availability; validate borrowing/returning; provide book details
None
Library
Maintain books; add and find books; coordinate borrowing/returning; enforce borrowing limit; retrieve books by criteria
Book
Part 1 – Book
Fields: isbn, title, author, available. New books start available.
public Book(String isbn, String title, String author)
public String getIsbn()
public String getTitle()
public String getAuthor()
public boolean isAvailable()
public void borrowBook()
public void returnBook()
public String toString()
borrowBook() makes an available book unavailable; otherwise it throws IllegalStateException.
returnBook() makes an unavailable book available; otherwise it throws IllegalStateException.
Availability cannot be modified directly by other classes.
toString() format: B101 Effective Java by Joshua Bloch [AVAILABLE]. Use [BORROWED] when unavailable.
Part 2 – Library
Select a suitable collection internally. The public interface is:
public void addBook(Book book)
public Book findBook(String isbn)
public void borrowBook(String isbn)
public void returnBook(String isbn)
public List<Book> getAvailableBooks()
public List<Book> getBooksByAuthor(String author)
public List<Book> getBooksSortedByIsbn()
public int getBorrowedBookCount()
Duplicate ISBNs are prohibited: addBook() throws IllegalArgumentException and preserves the original book.
findBook() returns the matching Book instance, or null if absent.
No more than three books may be borrowed from the Library at one time.
Library borrowing and returning operations must locate the Book and delegate its state change to the Book.
Borrowing or returning an ISBN not in the Library throws IllegalArgumentException.
Borrowing an already borrowed book, returning an available book, or exceeding the three-book limit throws IllegalStateException.
Failed operations must not change the collection, the borrowing count, or book availability.
getAvailableBooks() returns all and only available books; getBooksByAuthor() returns all books matching the author exactly (case-sensitive), including borrowed books.
List-returning methods return an empty List when there are no matches; list order is not significant. getBorrowedBookCount() returns the current number of borrowed books.
getBooksSortedByIsbn() returns all books sorted by ISBN in ascending lexicographical (String) order, regardless of insertion order or borrowing status. Return an empty List when the Library is empty. The method must not change the Library contents or book states.
Design assumption: All borrowing and returning of books belonging to a Library occur through Library methods. A standalone Book may be borrowed or returned directly.
Part 3 – Javadoc
Include class descriptions and author names, plus public method descriptions, @param, @return, and @throws tags where applicable.
Part 4 – Documentation
Place both Markdown files in org/howard/edu/lsp/midterm/crccards/doc:
development_log.md — Identify resources used (AI, websites, lecture notes, books). Include complete AI conversation transcripts (prompts and responses), full URLs for online resources, and explanations of how each resource helped. If none were used, write exactly: “No external assistance was used.”
crccards.md — In 3–5 sentences, explain why Library collaborates with Book but not vice versa, and why Library enforces the three-book borrowing limit. Reference the CRC responsibilities.
Provided Driver.java
Copy this Driver into the specified Java package without modification. It reports PASS/FAIL results and a functional score. Passing the Driver does not guarantee full credit for documentation and CRC explanation.


package org.howard.edu.lsp.midterm.crccards;

import java.util.List;

/** Instructor-provided verification driver for Question 1. */
public class Driver {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS - " + name);
        } else {
            failed++;
            System.out.println("FAIL - " + name);
        }
    }

    private static boolean containsIsbn(List<Book> books, String isbn) {
        if (books == null) return false;
        for (Book book : books) {
            if (book != null && isbn.equals(book.getIsbn())) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("QUESTION 1 - LIBRARY LENDING SYSTEM TESTS");
        Library library = new Library();
        Book b1 = new Book("B101", "Effective Java", "Joshua Bloch");
        Book b2 = new Book("B102", "Clean Code", "Robert Martin");
        Book b3 = new Book("B103", "Java Concurrency", "Brian Goetz");
        Book b4 = new Book("B104", "Clean Architecture", "Robert Martin");

        System.out.println("\nBOOK INITIALIZATION");
        check("ISBN getter", "B101".equals(b1.getIsbn()));
        check("Title getter", "Effective Java".equals(b1.getTitle()));
        check("Author getter", "Joshua Bloch".equals(b1.getAuthor()));
        check("New books start available", b1.isAvailable());
        check("Available book string", "B101 Effective Java by Joshua Bloch [AVAILABLE]".equals(b1.toString()));

        System.out.println("\nLIBRARY ADD AND LOOKUP");
        library.addBook(b3);
        library.addBook(b1);
        library.addBook(b4);
        library.addBook(b2);
        check("Find existing book returns same object", library.findBook("B102") == b2);
        check("Find missing book returns null", library.findBook("B999") == null);
        check("Initially four available", library.getAvailableBooks() != null && library.getAvailableBooks().size() == 4);
        check("Initially zero borrowed", library.getBorrowedBookCount() == 0);
        try {
            library.addBook(new Book("B102", "Duplicate", "Other"));
            check("Duplicate ISBN rejected", false);
        } catch (IllegalArgumentException ex) {
            check("Duplicate ISBN rejected", true);
        } catch (Exception ex) {
            check("Duplicate ISBN rejected (wrong exception)", false);
        }
        check("Duplicate did not replace original", library.findBook("B102") == b2);
        check("Duplicate did not alter available count", library.getAvailableBooks().size() == 4);

        System.out.println("\nAUTHOR SEARCH");
        List<Book> martin = library.getBooksByAuthor("Robert Martin");
        check("Author search finds both matches", martin != null && martin.size() == 2 && containsIsbn(martin, "B102") && containsIsbn(martin, "B104"));
        check("Author comparison case sensitive", library.getBooksByAuthor("robert martin") != null && library.getBooksByAuthor("robert martin").isEmpty());
        check("Unknown author returns empty list", library.getBooksByAuthor("Nobody") != null && library.getBooksByAuthor("Nobody").isEmpty());

        System.out.println("\nSORTED ISBN RETRIEVAL");
        List<Book> sorted = library.getBooksSortedByIsbn();
        check("Sorted list contains all books", sorted != null && sorted.size() == 4);
        check("Books returned in ascending ISBN order", sorted != null && sorted.size() == 4
                && "B101".equals(sorted.get(0).getIsbn())
                && "B102".equals(sorted.get(1).getIsbn())
                && "B103".equals(sorted.get(2).getIsbn())
                && "B104".equals(sorted.get(3).getIsbn()));
        check("Sorting does not change library", library.getAvailableBooks().size() == 4
                && library.getBorrowedBookCount() == 0);
        Library emptyLibrary = new Library();
        check("Empty library returns empty sorted list", emptyLibrary.getBooksSortedByIsbn() != null
                && emptyLibrary.getBooksSortedByIsbn().isEmpty());

        System.out.println("\nBORROWING AND LIMIT");
        library.borrowBook("B101");
        check("Borrow makes book unavailable", !b1.isAvailable());
        check("Borrowed book string", "B101 Effective Java by Joshua Bloch [BORROWED]".equals(b1.toString()));
        check("Borrow count increments", library.getBorrowedBookCount() == 1);
        check("Available list excludes borrowed book", library.getAvailableBooks().size() == 3 && !containsIsbn(library.getAvailableBooks(), "B101"));
        try {
            library.borrowBook("B101");
            check("Already borrowed book rejected", false);
        } catch (IllegalStateException ex) {
            check("Already borrowed book rejected", true);
        } catch (Exception ex) {
            check("Already borrowed book rejected (wrong exception)", false);
        }
        check("Failed borrow does not change count", library.getBorrowedBookCount() == 1);
        library.borrowBook("B102");
        library.borrowBook("B103");
        check("Three borrowed", library.getBorrowedBookCount() == 3);
        try {
            library.borrowBook("B104");
            check("Fourth borrow rejected", false);
        } catch (IllegalStateException ex) {
            check("Fourth borrow rejected", true);
        } catch (Exception ex) {
            check("Fourth borrow rejected (wrong exception)", false);
        }
        check("Limit failure leaves fourth book available", b4.isAvailable());
        check("Limit failure leaves count at three", library.getBorrowedBookCount() == 3);

        System.out.println("\nRETURNING AND REBORROWING");
        library.returnBook("B101");
        check("Return makes book available", b1.isAvailable());
        check("Return reduces count", library.getBorrowedBookCount() == 2);
        check("Returned book appears in available list", containsIsbn(library.getAvailableBooks(), "B101"));
        try {
            library.returnBook("B101");
            check("Returning available book rejected", false);
        } catch (IllegalStateException ex) {
            check("Returning available book rejected", true);
        } catch (Exception ex) {
            check("Returning available book rejected (wrong exception)", false);
        }
        check("Invalid return leaves count unchanged", library.getBorrowedBookCount() == 2);
        library.borrowBook("B104");
        check("Borrow succeeds after return", !b4.isAvailable() && library.getBorrowedBookCount() == 3);

        List<Book> sortedAfterBorrow = library.getBooksSortedByIsbn();
        check("Sorted retrieval includes borrowed books", sortedAfterBorrow != null
                && sortedAfterBorrow.size() == 4 && "B101".equals(sortedAfterBorrow.get(0).getIsbn())
                && "B104".equals(sortedAfterBorrow.get(3).getIsbn()));

        System.out.println("\nMISSING ISBN OPERATIONS");
        try {
            library.borrowBook("B999");
            check("Borrow missing ISBN rejected", false);
        } catch (IllegalArgumentException ex) {
            check("Borrow missing ISBN rejected", true);
        } catch (Exception ex) {
            check("Borrow missing ISBN rejected (wrong exception)", false);
        }
        try {
            library.returnBook("B999");
            check("Return missing ISBN rejected", false);
        } catch (IllegalArgumentException ex) {
            check("Return missing ISBN rejected", true);
        } catch (Exception ex) {
            check("Return missing ISBN rejected (wrong exception)", false);
        }
        check("Missing ISBN operations leave count unchanged", library.getBorrowedBookCount() == 3);
        check("Author search includes borrowed books", library.getBooksByAuthor("Robert Martin").size() == 2);

        System.out.println("\nDIRECT BOOK STATE VALIDATION");
        Book standalone = new Book("B200", "Standalone", "Test Author");
        standalone.borrowBook();
        check("Direct borrow changes state", !standalone.isAvailable());
        try {
            standalone.borrowBook();
            check("Direct double borrow rejected", false);
        } catch (IllegalStateException ex) {
            check("Direct double borrow rejected", true);
        } catch (Exception ex) {
            check("Direct double borrow rejected (wrong exception)", false);
        }
        standalone.returnBook();
        check("Direct return changes state", standalone.isAvailable());
        try {
            standalone.returnBook();
            check("Direct double return rejected", false);
        } catch (IllegalStateException ex) {
            check("Direct double return rejected", true);
        } catch (Exception ex) {
            check("Direct double return rejected (wrong exception)", false);
        }

System.out.println("\nRESULT: " + passed + " PASSED, " + failed + " FAILED");
System.out.printf("FUNCTIONAL SCORE: %.2f / 25%n", 25.0 * passed / (passed + failed));
    }
}
Expected Driver Result
With a correct implementation, every individual check prints PASS and the final summary is:
RESULT: 44 PASSED, 0 FAILED
FUNCTIONAL SCORE: 25.00 / 25
The Driver prints individual PASS/FAIL results and calculates the functional score. An unexpected exception may interrupt execution; ensure your solution compiles and handles all specified operations.
Grading Rubric (35 points)
Component
Points
Driver functional tests (44 checks; proportional PASS/FAIL score)
25
Javadoc: class descriptions (1), public method documentation (2)
3
Development log: file present (1), complete resource disclosures (2)
3
CRC explanation: collaboration direction (2), library-level limit rationale (2)
4
TOTAL
35
The Driver verifies required functionality. The functional component is worth 25 points; documentation and design explanations account for the remaining 10 points.
Question 2 – Evaluating Object-Oriented Design (25 points)
The following class is part of a university course registration system. Evaluate its object-oriented design using principles discussed in class, including Arthur Riel’s object-oriented design heuristics. Study the code carefully and answer the questions that follow.
Provided Class
import java.io.FileWriter;
import java.util.Date;
 
public class CourseRegistration {
 
    public String studentId;
    public String studentName;
    public String email;
    public String courseCode;
    public int creditHours;
 
    public void registerStudent() {
        // calculate tuition
        double tuition = creditHours * 750.0;
 
        // apply discount for heavy course load
        if (creditHours >= 12) {
            tuition = tuition * 0.90;
        }
 
        // print registration confirmation
        System.out.println("Student: " + studentName);
        System.out.println("Course: " + courseCode);
        System.out.println("Tuition: " + tuition);
 
        // save registration to file
        try {
            FileWriter writer = new FileWriter("registrations.txt", true);
            writer.write(studentId + "," + courseCode + "," + tuition + "\n");
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
 
        // send confirmation email
        System.out.println("Sending confirmation email to " + email);
 
        // log registration
        System.out.println("Registration processed at " + new Date());
    }
}
Part 1 – Design Evaluation (8 points)
Evaluate the design of the CourseRegistration class. Describe the object-oriented design issues you observe and explain why they may lead to poor structure, maintainability, extensibility, or correctness. You must reference Arthur Riel’s design heuristics discussed in class.
Submit your evaluation in evaluation.md in org/howard/edu/lsp/midterm/design/doc.
Part 2 – Proposed Improved Design Using CRC Cards (8 points)
Propose an improved object-oriented design for this system. Use CRC cards to identify major classes, their responsibilities, and their collaborators. You are not required to implement the redesigned classes in Java.
Submit your CRC cards in design.md in org/howard/edu/lsp/midterm/design/doc. Use the following format for each card:
Class:
Responsibilities:
Collaborators:
Part 3 – Evolving Requirements and Design Rationale (4 points)
The university now needs to support two storage options for registration records: a local file or a database, selected according to the deployment environment. It must also support sending confirmations by either email or text message.
Explain how your proposed CRC-based design would accommodate these changes. Identify any changes you would make to your CRC cards and justify one important decision about which class should own a particular responsibility. Your explanation must be consistent with your Part 2 design.
Submit your response in design_rationale.md in org/howard/edu/lsp/midterm/design/doc.
Part 4 – Development Log (5 points)
Create development_log_q2.md in org/howard/edu/lsp/midterm/design/doc. Document all external resources used, including AI tools, internet searches, documentation, lecture notes, and textbooks. For AI assistance, include the complete conversation transcript (all prompts and responses) or a working shareable conversation URL that provides the full exchange. For websites, include URLs and how they helped; cite offline sources and how they helped. If no external assistance was used, state that clearly.
Question 2 – Grading Rubric
Component
Points
Design evaluation and explanation
8
CRC-based redesigned architecture
8
Evolving requirements and design rationale
4
Development log
5
TOTAL
25
Submission reminder: Push all required files to your GitHub repository before the exam ends. Work with other people is prohibited; permitted resources include notes, books, the internet, and AI tools, subject to the development-log requirements.


Question 3 – Refactoring with Inheritance and Polymorphism (30 points)
The following class calculates employee pay using a conditional statement to select behavior. Refactor the design to use inheritance, method overriding, and polymorphism. Do not use a design pattern for this question.
Provided Class
public class EmployeePayCalculator {
    public double calculatePay(String employeeType,
                               double hoursWorked,
                               double hourlyRate) {
        if (employeeType.equals("FULL_TIME")) {
            return hoursWorked * hourlyRate;
        }
        if (employeeType.equals("PART_TIME")) {
            return hoursWorked * hourlyRate;
        }
        if (employeeType.equals("CONTRACTOR")) {
            return hoursWorked * hourlyRate * 1.15;
        }
        return 0.0;
    }
}
Part 1 – Refactor the Implementation (23 points)
Refactor the provided design using inheritance, method overriding, and polymorphism. Each class must be in its own .java file in the package org.howard.edu.lsp.midterm.inheritance.
Use the provided Driver to determine the classes, public constructors, method signatures, and required behavior. Your implementation must compile and execute with the Driver without modifying it.
You may introduce any appropriate fields, constructors, or supporting methods needed for your design. Assume hoursWorked and hourlyRate are nonnegative. As part of the refactoring, full-time employees must receive overtime pay at 1.5 times their hourly rate for hours worked beyond 40 per week. Part-time employees receive straight hourly pay, and contractors receive a 15% premium on all hours worked.
Include Javadoc comments for all classes, public constructors, and public methods. No separate design explanation is required.
Part 2 – Provided Driver (Do Not Modify)
package org.howard.edu.lsp.midterm.inheritance;
 
public class Driver {
    private static int passed = 0;
    private static int failed = 0;
 
    private static void check(String label, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + label);
        } else {
            failed++;
            System.out.println("FAIL: " + label);
        }
    }
 
    private static boolean equal(double actual, double expected) {
        return Math.abs(actual - expected) < 0.000001;
    }
 
    private static void test(String label, Employee employee,
                             double expected) {
        try {
            check(label, equal(employee.calculatePay(), expected));
        } catch (Exception e) {
            check(label, false);
        }
    }
 
    public static void main(String[] args) {
        test("Full-time 0 hours", new FullTimeEmployee(0, 20), 0);
        test("Full-time 30 hours", new FullTimeEmployee(30, 20), 600);
        test("Full-time 40 hours", new FullTimeEmployee(40, 20), 800);
        test("Full-time 45 hours", new FullTimeEmployee(45, 20), 950);
        test("Full-time 50 hours", new FullTimeEmployee(50, 10), 550);
        test("Part-time 0 hours", new PartTimeEmployee(0, 20), 0);
        test("Part-time 30 hours", new PartTimeEmployee(30, 20), 600);
        test("Part-time 45 hours", new PartTimeEmployee(45, 20), 900);
        test("Contractor 0 hours", new Contractor(0, 20), 0);
        test("Contractor 30 hours", new Contractor(30, 20), 690);
        test("Contractor 45 hours", new Contractor(45, 20), 1035);
        test("Contractor 40 hours", new Contractor(40, 10), 460);
        System.out.println("RESULT: " + passed + " PASSED, "
                           + failed + " FAILED");
    }
}
Expected result for a correct implementation: RESULT: 12 PASSED, 0 FAILED. Each test is worth an equal share of the 13 functional-test points. The inheritance/polymorphism design is assessed separately.
Part 3 – Development Log (5 points)
Create development_log_q3.md in org/howard/edu/lsp/midterm/inheritance/doc. Document all external resources used while completing this question. For AI assistance, include the complete conversation transcript; for online sources, include URLs and how they helped; for offline sources, provide identifying citations. If no external assistance was used, write: "No external assistance was used."
Question 3 – Grading Rubric
Component
Points
Inheritance hierarchy, overriding, and polymorphism
10
Driver functional tests (12 equal checks)
13
Javadoc documentation
2
Development log
5
Total
30
Submission reminder: Push all Java and documentation files to GitHub before the exam ends. Do not modify the provided Driver. Collaboration with other people is prohibited.


Question 4 – Personal Reflection on AI in Software Development (10 points)
Throughout this semester, you have had opportunities to use artificial intelligence (AI) tools while studying object-oriented programming and completing coursework. Reflect on your own experience in this course.
In your response, address the following:
Benefits: Explain how AI has helped your learning or software development this semester. Include at least one specific example from this course.
Challenges: Describe a situation in which AI was incorrect, misleading, unhelpful, or made learning more difficult. Explain what you learned from that experience. If you did not encounter such a situation, explain a limitation or risk you have observed and how you address it.
Moving Forward: Explain how you intend to use AI in future courses or professional software development while continuing to develop your own technical skills.
IMPORTANT — NO AI ASSISTANCE FOR QUESTION 4. Your response must be written entirely by you, in your own words. Do not use AI tools to generate, rewrite, edit, or evaluate any portion of your response. AI remains permitted for Questions 1–3 under the exam’s resource and disclosure rules.
Submit your response in ai_reflection.md, located in org/howard/edu/lsp/midterm/reflection/doc.
Your response should be thoughtful and personal. There are no predetermined correct opinions about AI. You will be graded on completeness, specificity, and reflection, not whether your view is favorable or unfavorable.
Question 4 – Grading Rubric
Component
Points
Benefits with specific example
3
Challenges or limitations with specific example
3
Future use and independent skill development
3
Completeness and clarity
1
TOTAL
10
Final submission reminder: The entire exam is worth 100 points. Push all required Java and Markdown files to your GitHub repository before the exam ends. Do not collaborate with other people. AI use is prohibited for Question 4 only.
```

### Claude

This is your midterm. AI is allowed on Questions 1–3 as long as it's disclosed, and **not allowed on Question 4**, so I'll do 1–3 and leave Question 4 entirely to you. Starting with Question 1.

*[Claude created the file `org/howard/edu/lsp/midterm/crccards/Book.java`; its contents are the file submitted in this repository.]*

*[Claude created the file `org/howard/edu/lsp/midterm/crccards/Library.java`; its contents are the file submitted in this repository.]*

*[Claude created the file `org/howard/edu/lsp/midterm/crccards/Driver.java`; its contents are the file submitted in this repository.]*

### Claude

Question 1's code is written. Now Question 3's classes.

*[Claude created the file `org/howard/edu/lsp/midterm/inheritance/Employee.java`; its contents are the file submitted in this repository.]*

*[Claude created the file `org/howard/edu/lsp/midterm/inheritance/FullTimeEmployee.java`; its contents are the file submitted in this repository.]*

*[Claude created the file `org/howard/edu/lsp/midterm/inheritance/PartTimeEmployee.java`; its contents are the file submitted in this repository.]*

*[Claude created the file `org/howard/edu/lsp/midterm/inheritance/Contractor.java`; its contents are the file submitted in this repository.]*

*[Claude created the file `org/howard/edu/lsp/midterm/inheritance/Driver.java`; its contents are the file submitted in this repository.]*

*[Claude ran a command: Compile both midterm questions, run both Drivers, and check Javadoc.]*

### Claude

Both Drivers pass in full: Question 1 scores 44/44 (25.00/25) and Question 3 scores 12/12. Javadoc reports no problems. Next, the Question 1 CRC explanation and the Question 2 design documents.

*[Claude created the file `org/howard/edu/lsp/midterm/crccards/doc/crccards.md`; its contents are the file submitted in this repository.]*

*[Claude created the file `org/howard/edu/lsp/midterm/design/doc/evaluation.md`; its contents are the file submitted in this repository.]*

*[Claude created the file `org/howard/edu/lsp/midterm/design/doc/design.md`; its contents are the file submitted in this repository.]*

*[Claude created the file `org/howard/edu/lsp/midterm/design/doc/design_rationale.md`; its contents are the file submitted in this repository.]*

*[Claude ran a command: Find this conversation's saved session file and the midterm prompt within it.]*

