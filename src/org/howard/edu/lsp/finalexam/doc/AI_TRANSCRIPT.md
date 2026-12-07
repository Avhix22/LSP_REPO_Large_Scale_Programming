# AI Interaction Transcript — Final Exam, Questions 1–3

This is the word-for-word record of the Claude Code (VS Code extension)
conversation used for Final Exam Questions 1, 2 and 3. Claude Code does not
produce a public claude.ai share URL the way the web chat interface does, so
the complete transcript is provided here instead, as the exam instructions
allow.

How this file was produced: Claude Code saves each conversation on my
computer, and this file was generated directly from those saved session files
(the conversation continued in a second Claude Code session, which is
included at the end).
Every message I typed and every reply Claude gave is reproduced exactly, in
order (times are Eastern). Pasted text is marked `[pasted:]`. Claude's
behind-the-scenes tool activity (reading and writing files, compiling,
running tests, git commands) is not shown; only the messages are.

The same conversation was first used for my semester capstone project. That
part is included so the transcript is complete. The final exam begins at the
message where I pasted the exam (Mon Dec 7). **Claude did not write or help
with Question 4.** It declined, because the exam prohibits AI for that
question.

## Full conversation

---

**Me** (Sun Dec 6, 6:05 PM):

> [pasted:]
>
> Semester Capstone Project – Option #2: Final Submission Requirements
>
> Students who selected Option #2 (Java Event Registration System) must submit the following:
> 1. Java Application
> Submit your Java Event Registration System implementing the functionality described in the original project requirements.
> All Java source code, including any JUnit tests, must be committed and pushed to your GitHub repository using the required package structure.
> Your application must compile and execute successfully. A graphical user interface is not required.
> 2. Cloud Architecture Document
> Submit a brief document (approximately 2–3 pages) explaining how your application could be hosted using AWS, Microsoft Azure, Google Cloud Platform, or another approved cloud provider.
> Your document should address:
> Cloud Provider: Which provider did you select, and why?
> Application Hosting: Which cloud service would execute your Java application?
> Data Storage: Where would application data be stored?
> Security: How would you protect application data and manage access?
> Scalability and Availability: How would your architecture accommodate increased demand and handle service failures?
> Monitoring: How would you monitor application health and identify errors?
> Cost: What factors would influence the monthly operating cost?
> Include a simple cloud architecture diagram illustrating the major services and their relationships.
> Actual cloud deployment is NOT required.
> 3. README
> Include a README file explaining how to compile and execute your application.
> 4. Submission Instructions
> All Java source code must be committed and pushed to your GitHub repository. Your cloud architecture document and README must also be included in the repository.  Ensure that your repository contains all files necessary to review, compile, and execute your project.
> Submission date is Monday, 12/07 by 11:59PM

---

**Claude** (Sun Dec 6, 6:05 PM):

I'll start by checking whether you already have an Event Registration project and a GitHub repository for it.

The original project requirements are probably in that capstone docx. Let me read it.

Now I need your existing course repository (with `org/howard/edu/lsp`).

Assignment 4 was an OO decomposition of this same Event Registration domain, so I'll keep the project consistent with it. Let me check that design and how you ran JUnit in Assignment 6.

The domain matches the class design from Assignment 4, so I'll build the project from it. I need a JUnit 5 jar to compile and run the tests. Let me check whether VS Code already bundles one.

Now the enums and a small validation helper.

Now `Attendee`, `Registration` and `Event`. `Event` enforces its own rules: status changes, capacity and duplicate registrations.

Now the `EventRegistrationSystem` class that ties the pieces together.

It compiles cleanly. The only warnings are for private fields that have no JavaDoc. Adding those as well makes the documentation complete:

No warnings now, so every class, method and field has JavaDoc. Next, the JUnit 5 tests. They go in the matching `test` package, which lets them use a fixed clock and reach package-private methods.

Now the main system test. It covers every functional requirement and business rule from the spec, grouped with `@Nested`.

All 117 tests pass, and compiling with full JavaDoc checks gives zero warnings. Next is the cloud architecture PDF. Let me check which tools I have to render it.

Chrome is installed, so I'll write the document as HTML with an inline SVG diagram and print it to PDF. I'll keep the HTML source outside the repo so you can edit it and regenerate the PDF.

Let me look at the rendered PDF, especially the diagram.

The diagram is clean now and the PDF is exactly 3 pages. Next I'll write the README, which explains how to compile and run the project, and build the ZIP.

I claimed the code was tested on JDK 17, but I only compiled it targeting 17. I'll correct that line, then build the ZIP and test it by following the README steps on a fresh extracted copy.

Written for: your CSCI 363 instructor, who will grade the code, README and cloud document.

The capstone is done and pushed to your course repo on GitHub (commit `a6c116c`). It follows the full CSCI 363 spec in your Downloads folder, which asks for more than the pasted summary: the `org.howard.edu.lsp.project` package, a matching `test/` package, and a `project/` folder holding `LSP_Project.zip`, `README.md` and `CloudArchitecture.pdf`.

**What I checked:**
- All 117 JUnit 5 tests pass.
- I extracted the ZIP into an empty folder and followed the README's macOS commands exactly. It compiled and every test passed. I didn't try the Windows commands.
- The ZIP contains only the project's source and test files.
- The compiler's JavaDoc check reports no warnings, so every class, method and field is documented.

**What's in it:**
- **Code:** the design follows your Assignment 4 decomposition. `EventRegistrationSystem` is the entry point, and `Event` enforces its own status, capacity and duplicate rules. Each invalid operation has its own custom exception. Only the system class can change events and registrations, so callers can't skip a business rule.
- **Tests:** they're grouped to match the spec's requirements and include capacity edge cases (capacity of 1, exactly full, one over). They use a fixed clock, so the date rule gives the same result every run.
- **Cloud document:** 3 pages plus a diagram. It covers all 9 questions from the full spec, not just the 7 in the paste. It proposes Elastic Beanstalk with a PostgreSQL database (RDS) on AWS, and estimates about $160–195 a month. Those prices are rough and not checked against current AWS rates. To edit it, change `Desktop/LSP Assignments/Capstone Cloud Doc Source/CloudArchitecture.html` and print it to PDF again from Chrome.

**Before the deadline:**
1. **Check my interpretations with the instructor.** The spec says to ask rather than assume, but some details were open, so I chose and listed each choice in the README. The two most likely to matter:
   - Editing is blocked from the day of the event onward.
   - Canceling an event keeps its existing registrations rather than canceling them too.
2. **Disclose AI use if required.** Your earlier assignments included an AI transcript or usage report. This assignment doesn't ask for one, but if your instructor's general policy does, you'll need to add it.
3. **Read through it.** Your name is on the PDF and the README, and the code is now public in your repo. Make sure you can explain the design if asked.

I left your untracked `Claud Asg4.txt` out of the commit. I also added `lib/` to `.gitignore` so the downloaded JUnit jar never gets committed.

---

**Me** (Sun Dec 6, 6:19 PM):

> So am I done

---

**Claude** (Sun Dec 6, 6:19 PM):

Almost. The required files are all in your GitHub repo, which is how the instructions say to submit, so the work itself is done. Before 11:59 PM Monday (tomorrow), check a few things:

1. **How to turn it in.** The instructions only say to push to GitHub, and that's done. If your class also expects a link on Canvas or an email (Assignment 4 was emailed to the instructor), send the repo link: https://github.com/Avhix22/LSP_REPO_Large_Scale_Programming
2. **AI disclosure.** Your earlier assignments included an AI usage report. This one doesn't ask for it, but if the course has a standing policy, add one.
3. **Read it over.** Your name is on the PDF and README. Skim the cloud document and the "How the requirements are interpreted" section of the README so you can explain the choices if asked.
4. **Optional: ask the instructor about two judgment calls.** I chose that events can't be edited on the day of the event, and that canceling an event keeps its existing registrations. The spec says to ask rather than assume. If the instructor wants something different, I can change it quickly.

If none of that applies, you're done.

---

**Me** (Sun Dec 6, 6:26 PM):

> Put the way I should ask the instructor in a proffesional email form

---

**Claude** (Sun Dec 6, 6:27 PM):

Written for: your CSCI 363 instructor.

---

**Subject:** CSCI 363 Capstone (Option #2) – Two Requirement Clarifications

Dear Professor Woolfolk,

I have completed my Event Registration System for the semester capstone and have a few questions about requirements the project description leaves open. The description asks us to check with you rather than make assumptions, so I would like to confirm that my interpretations are acceptable.

1. **Modifying an event "prior to the event date."** I currently allow changes up until the day before the event. Starting on the day of the event, any change is rejected. Should changes instead be allowed until the event's start time on that day?

2. **Existing registrations when an event is canceled.** When an event is canceled, my system blocks new registrations but leaves existing registrations ACTIVE. Should canceling an event also cancel all of its registrations?

3. **Registering again after canceling.** I read "No attendee may register more than once for the same event" as one *active* registration at a time. An attendee who cancels may register again, which creates a new registration. Is that the intended meaning?

I have documented these and a few smaller choices in the README in my repository's `project` folder. I can update the code before the Monday, December 7 deadline if any of them should change.

Thank you for your time.

Sincerely,
Avion Hicks
CSCI 363 – Large Scale Programming

---

I added a third question about registering again after canceling. It's the other interpretation most likely to matter, so delete it if you want to keep the email shorter.

Assignment 4 went to bwoolfolk@whiteboardfederal.com. Use the address your class actually uses if it's different. I can't send it for you because Gmail isn't connected here.

---

**Me** (Sun Dec 6, 6:48 PM):

> This doesn't really say much about a AI report: 
>
> [pasted:]
>
> Semester Capstone Project – Option #2: Final Submission Requirements
>
> Students who selected Option #2 (Java Event Registration System) must submit the following:
> 1. Java Application
> Submit your Java Event Registration System implementing the functionality described in the original project requirements.
> All Java source code, including any JUnit tests, must be committed and pushed to your GitHub repository using the required package structure.
> Your application must compile and execute successfully. A graphical user interface is not required.
> 2. Cloud Architecture Document
> Submit a brief document (approximately 2–3 pages) explaining how your application could be hosted using AWS, Microsoft Azure, Google Cloud Platform, or another approved cloud provider.
> Your document should address:
> Cloud Provider: Which provider did you select, and why?
> Application Hosting: Which cloud service would execute your Java application?
> Data Storage: Where would application data be stored?
> Security: How would you protect application data and manage access?
> Scalability and Availability: How would your architecture accommodate increased demand and handle service failures?
> Monitoring: How would you monitor application health and identify errors?
> Cost: What factors would influence the monthly operating cost?
> Include a simple cloud architecture diagram illustrating the major services and their relationships.
> Actual cloud deployment is NOT required.
> 3. README
> Include a README file explaining how to compile and execute your application.
> 4. Submission Instructions
> All Java source code must be committed and pushed to your GitHub repository. Your cloud architecture document and README must also be included in the repository.  Ensure that your repository contains all files necessary to review, compile, and execute your project.
> Submission date is Monday, 12/07 by 11:59PM

---

**Claude** (Sun Dec 6, 6:48 PM):

You're right. Neither the submission requirements you pasted nor the full CSCI 363 project spec says anything about AI use or an AI report. I mentioned it only because Assignments 4 and 6 included one, so I guessed there might be a standing course policy. Nothing in front of us shows one.

So you don't need to add anything for this project. Unless you remember your instructor stating a course-wide AI disclosure rule (in the syllabus, for example), you can skip it.

If you'd like to be sure, add one line to the email:

> 4. Previous assignments required a disclosure of AI tools used. Is a similar disclosure expected for the capstone?

---

**Me** (Sun Dec 6, 6:57 PM):

> So until my proffesor responds to my email Im done?

---

**Claude** (Sun Dec 6, 6:57 PM):

Yes. Everything the requirements ask for is pushed to your GitHub repo, so if your professor never replies, the submission stands as it is.

Two small things before the deadline:
- **Read through the work** so you can explain the design and the cloud choices if asked.
- **Check whether your class turns in a link anywhere else**, like Canvas or email. If it does, submit the repo link there: https://github.com/Avhix22/LSP_REPO_Large_Scale_Programming

If your professor asks for any changes, bring the reply back here and I can update the code, README and ZIP and push again before 11:59 PM Monday.

---

**Me** (Mon Dec 7, 6:22 PM):

> Fall 2026 Final Exam
> CSCI 363: Large Scale Programming
> 12/07/2026
> Open book and notes. Internet and AI are permitted for Questions 1–3 only. Question 4 must be completed independently without AI or Internet resources. No collaboration.
> Total: 100 points
> IMPORTANT — External Resources and Academic Integrity
> All external resources used in completing the examination must be properly acknowledged. For each question, submit References.md in the designated documentation package containing:
> AI tools: Shareable URLs to all AI conversations used, or complete transcripts if shareable URLs are unavailable.
> Internet resources: Direct URLs to websites, articles, tutorials, code examples, and other online resources used.
> Other resources: Appropriate references to textbooks, publications, or other external materials used.
> If no external resources were used, state "No external resources used." Students are responsible for ensuring all references are accurate and accessible. Failure to properly acknowledge external sources constitutes plagiarism.
> A 10-point penalty will be assessed for each question that fails to satisfy the reference documentation requirements. Penalties are cumulative and will be deducted from the overall examination score. Documentation of external resources is a mandatory academic integrity requirement.
> Question 1 — Object-Oriented Design and Refactoring (35 Points)
> Background
> Howard University has developed an application that processes tuition payments using three payment methods: Credit Card, PayPal, and Bank Transfer. The existing implementation uses conditional statements to determine how a payment is processed. The university anticipates supporting additional payment methods in the future and wants a more flexible and maintainable design.
> Your task is to refactor the existing implementation using an appropriate object-oriented design pattern discussed in class. You are responsible for identifying the pattern, implementing it, and justifying your selection.
> Given Code — PaymentProcessor.java
> package org.howard.edu.lsp.finalexam.question1;
>  
> public class PaymentProcessor {
>     public String processPayment(String paymentType, double amount) {
>         if (paymentType.equalsIgnoreCase("CREDIT")) {
>             return "Credit Card payment: $" + amount;
>         } else if (paymentType.equalsIgnoreCase("PAYPAL")) {
>             return "PayPal payment: $" + amount;
>         } else if (paymentType.equalsIgnoreCase("BANK")) {
>             return "Bank Transfer payment: $" + amount;
>         } else {
>             throw new IllegalArgumentException("Unsupported payment type");
>         }
>     }
> }
> Existing Client Code — PaymentClient.java
> package org.howard.edu.lsp.finalexam.question1;
>  
> public class PaymentClient {
>     public static void main(String[] args) {
>         PaymentProcessor processor = new PaymentProcessor();
>         System.out.println(processor.processPayment("CREDIT", 100.0));
>         System.out.println(processor.processPayment("PAYPAL", 50.5));
>         System.out.println(processor.processPayment("BANK", 250.0));
>     }
> }
> Expected Output
> Credit Card payment: $100.0
> PayPal payment: $50.5
> Bank Transfer payment: $250.0
>
>
> Part A — Object-Oriented Refactoring (20 Points)
> Refactor the supplied implementation using an appropriate design pattern discussed in class. Your refactored implementation must satisfy the following requirements:
> Continue supporting Credit Card, PayPal, and Bank Transfer payments.
> Encapsulate each payment-processing behavior independently.
> Allow the client to select and change payment-processing behavior at runtime without creating a new PaymentProcessor instance.
> Allow additional payment-processing behaviors to be introduced without modifying the existing payment-processing behaviors or the processPayment() method.
> Eliminate payment-type conditional logic from the processPayment() method.
> Preserve the original payment messages exactly, including capitalization, spacing, and numeric formatting.
> Preserve the original behavior for zero and negative payment amounts. Do not introduce additional amount validation.
> Required Public API
> Your refactored PaymentProcessor class must provide the following public constructor and methods with the exact signatures shown:
> public PaymentProcessor();
> public void setPaymentType(String paymentType);
> public String processPayment(double amount);
> The setPaymentType() method must support the case-insensitive names "CREDIT", "PAYPAL", and "BANK". If an unsupported payment type is supplied, throw an IllegalArgumentException with the message "Unsupported payment type". If processPayment() is called before a payment type has been selected, throw an IllegalStateException.
> You may introduce additional classes, interfaces, constructors, and methods as necessary. You are responsible for determining the appropriate internal design and relationships.
> Example Client Usage After Refactoring
> PaymentProcessor processor = new PaymentProcessor();
> processor.setPaymentType("CREDIT");
> System.out.println(processor.processPayment(100.0));
> processor.setPaymentType("PAYPAL");
> System.out.println(processor.processPayment(50.5));
> processor.setPaymentType("BANK");
> System.out.println(processor.processPayment(250.0));
> The expected output is unchanged. Notice that the same PaymentProcessor instance is used for all three payments. The client code is provided for illustration only. You are not required to submit a client or driver program.
>
>
> Part B — JUnit 5 Testing (5 Points)
> Complete the following JUnit 5 test class. The test method names and Javadoc comments describe the required behavior. You are responsible for implementing the test logic and appropriate JUnit assertions.
> PaymentProcessorTest.java
> package org.howard.edu.lsp.finalexam.question1;
> import org.junit.jupiter.api.BeforeEach;
> import org.junit.jupiter.api.Test;
> import static org.junit.jupiter.api.Assertions.*;
>  
> public class PaymentProcessorTest {
>     private PaymentProcessor processor;
>     @BeforeEach
>     void setUp() {
>         processor = new PaymentProcessor();
>     }
>     /**
>      * Verifies that a Credit Card payment of $100.0
>      * returns the expected payment message.
>      */
>     @Test
>     void testCreditCardPayment() {
>         // TODO: Implement test
>     }
>     /**
>      * Verifies that a PayPal payment of $50.5
>      * returns the expected payment message.
>      */
>     @Test
>     void testPayPalPayment() {
>         // TODO: Implement test
>     }
>     /**
>      * Verifies that a Bank Transfer payment of $250.0
>      * returns the expected payment message.
>      */
>     @Test
>     void testBankTransferPayment() {
>         // TODO: Implement test
>     }
>     /**
>      * Verifies that the same PaymentProcessor instance
>      * can switch from Credit Card to PayPal and then
>      * to Bank Transfer at runtime.
>      * Process a payment of $100.0 using each payment
>      * type and verify all three results.
>      */
>     @Test
>     void testSwitchingPaymentTypes() {
>         // TODO: Implement test
>     }
>
>
> PaymentProcessorTest.java (continued)
>     /**
>      * Verifies that a previously selected payment type
>      * can be selected again. Using the same instance,
>      * process a $200.0 Credit Card payment, switch to PayPal,
>      * process another $200.0 payment, then switch back to
>      * Credit Card and process a third payment. Verify all three results.
>      */
>     @Test
>     void testSwitchBackToOriginalPaymentType() {
>         // TODO: Implement test
>     }
>     /**
>      * Verifies that the original behavior is preserved
>      * for zero and negative payment amounts.
>      * Process a $0.0 Credit Card payment and a
>      * $-10.0 PayPal payment. Verify both results.
>      */
>     @Test
>     void testZeroAndNegativeAmounts() {
>         // TODO: Implement test
>     }
>     /**
>      * Verifies that payment type names are case-insensitive.
>      * Select "credit" and process a $100.0 payment.
>      * Verify the expected Credit Card payment message.
>      */
>     @Test
>     void testCaseInsensitivePaymentType() {
>         // TODO: Implement test
>     }
>     /**
>      * Verifies that selecting an unsupported payment
>      * type throws IllegalArgumentException with the
>      * required exception message.
>      */
>     @Test
>     void testUnsupportedPaymentType() {
>         // TODO: Implement test
>     }
>     /**
>      * Verifies that attempting to process a payment
>      * before selecting a payment type throws IllegalStateException.
>      */
>     @Test
>     void testPaymentWithoutSelectingType() {
>         // TODO: Implement test
>     }
> }
>
>
> Testing Requirements
> Do not modify the supplied test method names or method signatures.
> Implement all required test logic and assertions.
> Each test must exercise the actual functionality of your implementation.
> Hardcoding results or writing assertions that do not meaningfully verify the required behavior will not receive credit.
> All nine tests must execute successfully.
> Part C — Design Explanation and Justification (5 Points)
> Answer the following questions in answers.md.
> A. Pattern Identification (2 Points)
> Identify the design pattern used in your refactored implementation. Explain how your implementation demonstrates the pattern.
> B. Design Justification (3 Points)
> Explain why you selected this design pattern and how your refactored design improves upon the original implementation. Your explanation must reference your actual implementation.
> Part D — Requirements Evolution (5 Points)
> Suppose Howard University introduces two additional payment methods: Apple Pay and Google Pay.
> In answers.md, explain what changes would be necessary in your actual refactored implementation to accommodate these new requirements. Identify the specific classes, interfaces, and methods that would need to be added or modified. You are not required to implement these changes.
> Submission Requirements
> Upload all source code, JUnit tests, and documentation to your GitHub repository. Place Java implementation and tests in org.howard.edu.lsp.finalexam.question1. Place answers.md and References.md in org.howard.edu.lsp.finalexam.question1.doc.
> Each Java class or interface must be placed in its own appropriately named .java file. All classes and public methods must include meaningful Javadoc comments.
> Grading Rubric
> Component
> Points
> Correct design pattern selection and implementation
> 10
> Required public API and preservation of functionality
> 5
> Runtime switching of payment-processing behavior
> 5
> Correct implementation of nine JUnit tests
> 5
> Pattern identification
> 2
> Design justification
> 3
> Requirements evolution
> 5
> Total
> 35
>
>
> Question 2 — Object-Oriented Design and Refactoring (35 Points)
> An application generates PDF, Word, and Text documents and must maintain an application-wide count of generated documents. The existing implementation uses conditional logic and maintains a separate registry for each generator. Refactor the application using appropriate design patterns discussed in class. No actual files need to be produced; document generation is represented by a string.
> Given Code — DocumentRegistry.java
> package org.howard.edu.lsp.finalexam.question2;
> public class DocumentRegistry {
>     private int documentCount = 0;
>     public void recordDocument() { documentCount++; }
>     public int getDocumentCount() { return documentCount; }
> }
> DocumentGenerator.java
> package org.howard.edu.lsp.finalexam.question2;
> public class DocumentGenerator {
>     private DocumentRegistry registry = new DocumentRegistry();
>     public String generate(String type) {
>         String result;
>         if (type.equalsIgnoreCase("PDF")) {
>             result = "Generating PDF document";
>         } else if (type.equalsIgnoreCase("WORD")) {
>             result = "Generating Word document";
>         } else if (type.equalsIgnoreCase("TEXT")) {
>             result = "Generating Text document";
>         } else {
>             throw new IllegalArgumentException("Unsupported document type");
>         }
>         registry.recordDocument();
>         return result;
>     }
>     public int getDocumentCount() { return registry.getDocumentCount(); }
> }
> Existing Client Code
> DocumentGenerator generator1 = new DocumentGenerator();
> DocumentGenerator generator2 = new DocumentGenerator();
> System.out.println(generator1.generate("PDF"));
> System.out.println(generator2.generate("WORD"));
> System.out.println(generator1.generate("TEXT"));
> System.out.println("Generator 1 count: " + generator1.getDocumentCount());
> System.out.println("Generator 2 count: " + generator2.getDocumentCount());
> Current Output
> Generating PDF document
> Generating Word document
> Generating Text document
> Generator 1 count: 2
> Generator 2 count: 1
>
>
> Part A — Object-Oriented Refactoring (20 Points)
> Document Creation
> Support PDF, Word, and Text documents and preserve the original generation messages exactly.
> Separate the responsibility for creating document objects from the code that uses them.
> Allow new document types to be introduced by adding classes without modifying existing document creator implementations.
> Eliminate document-type conditional logic from the generation functionality.
> Use appropriate object-oriented abstractions, inheritance, and polymorphism.
> Shared Document Registry
> Only one DocumentRegistry instance may exist in the application.
> Every document generator must use the same DocumentRegistry instance, regardless of the number of generators.
> Application code must not be able to directly create additional registry instances.
> Each successful document generation increments the count exactly once. Unsuccessful generation does not increment the count.
> All generators must report the same application-wide count.
> You may modify the supplied classes and client code and introduce additional classes and interfaces. Preserve existing functionality except for the corrected count. More than one design pattern may be necessary. No client or driver submission is required.
> Expected Output After Refactoring
> Generating PDF document
> Generating Word document
> Generating Text document
> Generator 1 count: 3
> Generator 2 count: 3
> The client implementation may differ after refactoring.
> Part B — JUnit 5 Testing (5 Points)
> Complete the following JUnit 5 test class. Do not change the supplied test method names or assertions. Replace placeholders with actual test logic. You may add assertions. Do not hardcode results. All five tests must pass. Account for shared registry state between tests.
>
>
> DocumentGeneratorTest.java
> package org.howard.edu.lsp.finalexam.question2;
> import org.junit.jupiter.api.Test;
> import static org.junit.jupiter.api.Assertions.*;
>  
> public class DocumentGeneratorTest {
>     /** Verifies generating PDF produces the expected message. */
>     @Test void testPDFGeneration() {
>         // TODO
>         String result = null;
>         assertEquals("Generating PDF document", result);
>     }
>     /** Verifies generating Word produces the expected message. */
>     @Test void testWordGeneration() {
>         // TODO
>         String result = null;
>         assertEquals("Generating Word document", result);
>     }
>     /** Verifies generating Text produces the expected message. */
>     @Test void testTextGeneration() {
>         // TODO
>         String result = null;
>         assertEquals("Generating Text document", result);
>     }
>     /** Verifies repeated requests for the registry return the same object. */
>     @Test void testSharedRegistryIdentity() {
>         // TODO
>         DocumentRegistry registry1 = null;
>         DocumentRegistry registry2 = null;
>         assertNotNull(registry1);
>         assertSame(registry1, registry2);
>     }
>     /** Verifies three documents through different generators increment
>      * the shared count by exactly three. Do not assume initial count zero. */
>     @Test void testApplicationWideDocumentCount() {
>         // TODO
>         int initialCount = 0;
>         int finalCount = 0;
>         assertEquals(3, finalCount - initialCount);
>     }
> }
> Part C — Design Explanation and Justification (5 Points)
> In answers.md, identify the design patterns used and explain how your implementation demonstrates them (2 points). Justify your design choices (2 points) and explain how the patterns work together (1 point). Refer to your actual implementation.
> Part D — Requirements Evolution (5 Points)
> Suppose Howard University introduces two additional document formats: HTML and CSV. All document generators must continue to share the same document registry.
> In answers.md, explain what changes would be necessary in your actual refactored implementation to accommodate these new requirements. Identify the specific classes, interfaces, and methods that would need to be added or modified. You are not required to implement these changes.
> Submission Requirements
> Upload all source code, JUnit tests, and documentation to your GitHub repository. Place Java implementation and tests in org.howard.edu.lsp.finalexam.question2. Place answers.md and References.md in org.howard.edu.lsp.finalexam.question2.doc.
> Each Java class or interface must be placed in its own appropriately named .java file. All classes and public methods must include meaningful Javadoc comments.
> Grading Rubric
> Component
> Points
> Document creation pattern and implementation
> 10
> Shared registry pattern and implementation
> 7
> Preservation of functionality and accurate counting
> 3
> JUnit tests
> 5
> Design explanation and justification
> 5
> Requirements evolution
> 5
> Total
> 35
>
>
> Question 3 — Evaluating Object-Oriented Design (20 Points)
> Background
> Howard University has developed an application to manage reservations for university facilities, including classrooms, conference rooms, and auditoriums. The application processes reservation requests, determines reservation costs, maintains reservation records, and notifies individuals when their reservations are confirmed.
> The university anticipates expanding the application and has requested an evaluation of its existing object-oriented design before proceeding with further development. Study the following implementation and answer the questions that follow.
> Provided Class — ReservationProcessor.java
> import java.io.FileWriter;
> import java.io.IOException;
> import java.time.LocalDateTime;
>  
> public class ReservationProcessor {
>     public String requesterName;
>     public String requesterEmail;
>     public String facilityName;
>     public String facilityType;
>     public String requesterType;
>     public int hours;
>  
>     public void processReservation() {
>         double hourlyRate = 0.0;
>         if (facilityType.equals("CLASSROOM")) {
>             hourlyRate = 50.0;
>         } else if (facilityType.equals("CONFERENCE_ROOM")) {
>             hourlyRate = 100.0;
>         } else if (facilityType.equals("AUDITORIUM")) {
>             hourlyRate = 250.0;
>         } else {
>             throw new IllegalArgumentException("Unsupported facility type");
>         }
>         double total = hourlyRate * hours;
>         if (requesterType.equals("STUDENT")) {
>             total = total * 0.50;
>         } else if (requesterType.equals("FACULTY")) {
>             total = total * 0.75;
>         }
>         System.out.println("Reservation Confirmation");
>         System.out.println("Requester: " + requesterName);
>         System.out.println("Facility: " + facilityName);
>         System.out.println("Hours: " + hours);
>         System.out.println("Total: $" + total);
>         try (FileWriter writer =
>                 new FileWriter("reservations.txt", true)) {
>             writer.write(requesterName + ","
>                     + facilityName + ","
>                     + hours + ","
>                     + total + "\n");
>         } catch (IOException e) {
>             e.printStackTrace();
>         }
>         System.out.println("Sending confirmation to " + requesterEmail);
>         System.out.println("Reservation processed at " + LocalDateTime.now());
>     }
> }
> Part A — Object-Oriented Design Evaluation (8 Points)
> Evaluate the object-oriented design of the ReservationProcessor class based on the principles and design heuristics discussed in class. Identify the design deficiencies in the existing implementation and explain why they represent poor object-oriented design decisions. Your evaluation must reference specific aspects of the supplied implementation. Focus on object-oriented design rather than coding style, missing functionality, or potential runtime errors.
> Part B — Proposed Improved Design Using CRC Cards (8 Points)
> Redesign the application to improve its object-oriented structure while preserving its existing functionality. Express your proposed design using CRC (Class–Responsibility–Collaborator) cards. Your CRC cards must identify the classes in your proposed design, their respective responsibilities, and their collaborators. Use the following format for each CRC card:
> Class:
> Responsibilities:
> Collaborators:
> You are responsible for determining the appropriate classes, responsibilities, and collaborations.
> Part C — Justification of Proposed Design (4 Points)
> Explain why your proposed design is an improvement over the original implementation. Your explanation must reference your proposed CRC cards and address the design deficiencies identified in Part A.
> Submission Requirements
> Submit evaluation.md (Part A), design.md (Part B), justification.md (Part C), and References.md to your GitHub repository in the following directory:
> src/org/howard/edu/lsp/finalexam/question3/doc/
> No Java implementation, JUnit tests, or UML diagrams are required for this question.
> Grading Rubric
> Component
> Points
> Design evaluation
> 8
> CRC-based proposed design
> 8
> Design justification
> 4
> Total
> 20
>
>
> Question 4 — Personal Reflection (10 Points)
> IMPORTANT: The use of AI tools and Internet resources is strictly prohibited for this question. Your response must be entirely your own.
> If AI can write the code, why are you still pursuing a degree in computer science?
> Base your response on our classroom discussions throughout the semester, your personal experiences, and your own perspective.
> There is no predetermined correct answer. You will be evaluated on the thoughtfulness and substance of your personal reflection.
> Submission Requirements
> Submit reflection.md and References.md to your GitHub repository in the following directory:
> src/org/howard/edu/lsp/finalexam/question4/doc/
> Include the statement "No AI tools or Internet resources were used in preparing this response." in References.md.
> Grading Rubric
> Component
> Points
> Thoughtfulness and substance of personal reflection
> 10
> Total
> 10
> Final Examination Point Summary
> Question
> Points
> Question 1
> 35
> Question 2
> 35
> Question 3
> 20
> Question 4
> 10
> Total
> 100

---

**Claude** (Mon Dec 7, 6:23 PM):

AI is allowed for Questions 1–3, so I'll do those. Question 4 has to be your own work with no AI, so I won't write any of it, not even a draft or outline. Starting with Question 1. I'll use the Strategy pattern, since the spec asks for payment behavior that can be swapped at runtime.

Now the Question 1 test class. I'm keeping the supplied method names and signatures exactly as given.

All 9 Question 1 tests pass. Now `answers.md` for Question 1.

Now Question 2. I'll use **Factory Method** so each document type has its own generator subclass, and **Singleton** for the one shared `DocumentRegistry`.

Now Question 3's three documents. First, `evaluation.md` (Part A):

Now `design.md` (Part B), with the CRC cards in the required Class / Responsibilities / Collaborators format:

The transcript has all 12 turns and contains no personal details. I'll spot-check where the exam starts:

Final check: compile everything with JavaDoc checks, rerun all exam tests, then commit and push.

Written for: your CSCI 363 instructor, who will grade the exam.

Questions 1–3 are done and pushed to your GitHub repo (commit `de1963c`). **Question 4 is entirely yours.** The exam bans AI for it, so I didn't write anything for it.

**Question 1: Strategy pattern**
- Each payment method is its own class behind a `PaymentStrategy` interface.
- `PaymentProcessor` has the required constructor, `setPaymentType` and `processPayment` exactly as specified, and `processPayment` has no if/else on payment type.
- All 9 tests pass, and the test method names are unchanged.

**Question 2: Factory Method plus Singleton**
- `DocumentGenerator` is now an abstract class, and each document type has its own generator subclass.
- `DocumentRegistry` has a private constructor and a `getInstance()` method, so only one registry can exist.
- All 5 tests pass. A quick client run prints the expected output, ending with "Generator 1 count: 3" and "Generator 2 count: 3".
- With one class per document type there's no type string left, so the original "Unsupported document type" error can't happen. `answers.md` explains this.

**Question 3:** `evaluation.md` lists seven numbered design problems. `design.md` has the CRC cards in the required format, and `justification.md` ties each card back to a problem.

**References:** each question has its own `References.md` linking to a full transcript of this conversation, `src/org/howard/edu/lsp/finalexam/doc/AI_TRANSCRIPT.md`, made the same way as your Assignment 4 transcript. It shows that I declined Question 4.

**Before you submit:**
1. **Write Question 4 yourself.** Put `reflection.md` and `References.md` in `src/org/howard/edu/lsp/finalexam/question4/doc/`. Your `References.md` must include the exact sentence "No AI tools or Internet resources were used in preparing this response."
2. **Refresh the transcript.** It was generated mid-task, so it's missing my last few messages, including this one. Send me any message, like "update the transcript", and I'll regenerate it and push. Do this before writing Question 4, so nothing about Question 4 happens in an AI conversation.
3. **Check "Other resources" in each References.md.** It says "No other external resources used." If you used your class notes or the textbook for Questions 1–3, add them.
4. **Read the answers** so you can explain them.

The compiler gives 12 minor warnings because some classes rely on Java's automatic constructor, which has no JavaDoc comment. Every class and public method does have JavaDoc, which is what the exam asks for. During the check I mistakenly printed a "no doc warnings" message even though those warnings appeared.

---

**Me** (Mon Dec 7, 6:30 PM):

> Update the transcript with all messages up to this point and regenerate the transcript. Push the updated transcript to GitHub. Do not make any changes to Question 4.

---

**Claude** (Mon Dec 7, 6:30 PM):

The transcript now runs through your latest request. Let me confirm my previous closing summary made it in, then push only this file.

I regenerated the transcript and pushed it to GitHub (commit `60814a4`). It now includes every message up to and including your request to update it, along with my full closing summary from the previous turn. The commit changed only `src/org/howard/edu/lsp/finalexam/doc/AI_TRANSCRIPT.md`, and the Question 4 folder doesn't exist in the repo.

This reply isn't in the transcript, because it's written after the file was generated. It only confirms the update, so the transcript still shows all the work on Questions 1–3.

You can write Question 4 now. Do it outside this conversation, so the record shows no AI involvement.

---

**Me** (Mon Dec 7, 6:32 PM):

> How can I Open your final exam project in VS Code

---

**Claude** (Mon Dec 7, 6:32 PM):

Your final exam files are in your course repository folder. Open that folder in VS Code; the exam is inside it.

**1. Open the folder**

In VS Code, choose **File → Open Folder…** and select:

```
Desktop/LSP Assignments/LSP_REPO_Large_Scale_Programming
```

Or run this in Terminal:

```bash
open -a "Visual Studio Code" ~/Desktop/"LSP Assignments"/LSP_REPO_Large_Scale_Programming
```

**2. Find the exam files**

In the Explorer sidebar, go to `src → org → howard → edu → lsp → finalexam`:
- `question1/`: the payment classes, `PaymentProcessorTest.java`, and `doc/` with `answers.md` and `References.md`
- `question2/`: the document classes, `DocumentGeneratorTest.java`, and `doc/`
- `question3/doc/`: `evaluation.md`, `design.md`, `justification.md`, `References.md`
- `doc/AI_TRANSCRIPT.md`: the AI transcript

To read a `.md` file formatted, open it and press **Cmd+Shift+V**.

**3. Run the tests (optional)**

You'll need the **Extension Pack for Java** from Microsoft, installed from the Extensions panel (Cmd+Shift+X).

1. Open the **Testing** panel (the flask icon on the left).
2. If it offers **Enable Java Tests**, click it and choose **JUnit Jupiter**. VS Code downloads the JUnit jars into a `lib/` folder, which is already in `.gitignore`.
3. Click the run button next to `finalexam`. You should see 14 passing tests: 9 for Question 1 and 5 for Question 2.

If the tests don't appear, you may need to add JUnit as a library: in the **Java Projects** panel, click **Referenced Libraries → +** and add the JUnit jar.

---

**Me** (Mon Dec 7, 6:43 PM):

> Update the transcript with all messages up to this point and regenerate the transcript. Push the updated transcript to GitHub. Do not make any changes to Question 4.

---

**Claude** (Mon Dec 7, 6:44 PM):

Found the earlier session's log, so I can regenerate the transcript from it. Checking how it ends now.

The current request was dropped because it arrived bundled with IDE context. Fixing the filter to strip that context instead of skipping the message.

