# Question 2 — Answers

Avion Hicks · CSCI 363 Large Scale Programming · Final Exam · Fall 2026

## Part C — Design Explanation and Justification

### Design patterns used and how the implementation demonstrates them

I used two patterns: **Factory Method** for creating documents and
**Singleton** for the shared document registry.

**Factory Method.** Factory Method defines an interface for creating an
object, but lets subclasses decide which class to instantiate.

| Role | Class in my implementation |
|---|---|
| Product (interface) | `Document`, with `String generate()` |
| Concrete products | `PdfDocument`, `WordDocument`, `TextDocument`. Each returns one of the original messages. |
| Creator (abstract) | `DocumentGenerator`, which declares the factory method `protected abstract Document createDocument()` |
| Concrete creators | `PdfDocumentGenerator`, `WordDocumentGenerator`, `TextDocumentGenerator`. Each overrides `createDocument()` to return its own document type. |

`DocumentGenerator.generate()` is the code that *uses* documents. It calls
`createDocument()`, calls `generate()` on the returned `Document`, records the
document in the registry, and returns the message. It works only with the
`Document` interface and never names a concrete document class, so it has no
`if/else` on document type. Polymorphism picks the right document: for a
`PdfDocumentGenerator`, `createDocument()` returns a `PdfDocument`.
`generate()` is `final`, so subclasses cannot change the shared steps, such as
recording each document exactly once.

**Singleton.** Singleton ensures a class has only one instance and provides a
global point of access to it.

- `DocumentRegistry` has a **private constructor**, so no application code can
  run `new DocumentRegistry()`.
- It holds its only instance in `private static final DocumentRegistry
  INSTANCE`, created once when the class loads.
- `public static DocumentRegistry getInstance()` always returns that same
  object. `testSharedRegistryIdentity` verifies this with `assertSame`.
- Its methods are `synchronized`, so the count stays correct even if
  generators run on different threads.

### Justification of design choices

- **Why Factory Method:** the requirements are to separate creating
  document objects from the code that uses them, to add new types by adding
  classes, and to remove conditionals. The original `DocumentGenerator`
  mixed all of that into one `if/else` chain in `generate(String type)`. Now
  creation lives in each concrete creator's `createDocument()`, and the use
  of documents lives once in `DocumentGenerator.generate()`. A new format
  means new classes; `PdfDocumentGenerator`, `WordDocumentGenerator` and
  `TextDocumentGenerator` never change (Open/Closed Principle).
- **Why Singleton:** the bug in the original was that each `DocumentGenerator`
  ran `new DocumentRegistry()`. So `generator1` counted 2 documents and
  `generator2` counted 1, even though the application had generated 3. The
  requirements call for exactly one registry that application code cannot
  duplicate, which is the definition of Singleton. I chose *eager*
  initialization (`static final` field) because it is the simplest
  thread-safe form. The registry is tiny, so creating it early costs nothing.
- **Accurate counting:** `generate()` calls `registry.recordDocument()` only
  after `createDocument()` and `document.generate()` have both succeeded. A
  failed generation therefore never changes the count, and each successful
  generation increments it exactly once. If a subclass's factory method
  returned `null`, `generate()` throws `IllegalStateException` *before*
  recording anything.
- **Functionality preserved:** the three messages are unchanged, and the client
  now sees the corrected count: `Generator 1 count: 3`, `Generator 2 count: 3`.
  Because each document type is now its own class, there is no longer a type
  string to misspell. The original "Unsupported document type" error can no
  longer happen: an unsupported type simply has no generator class to
  instantiate, which the compiler catches.

### How the patterns work together

The two patterns meet in `DocumentGenerator`. Every generator, whatever
document type its subclass creates, inherits the same field
`private final DocumentRegistry registry = DocumentRegistry.getInstance();`.
Factory Method varies *what* is created in each subclass. Singleton ensures
that *where it is counted* never varies: every concrete creator records into
the one shared registry. That is why `getDocumentCount()`, which is also
inherited from `DocumentGenerator`, returns the same application-wide value
from any generator, as `testApplicationWideDocumentCount` verifies.

## Part D — Requirements Evolution (HTML and CSV)

To add HTML and CSV documents to my implementation:

**Add four new classes**, each in its own file in
`org.howard.edu.lsp.finalexam.question2`:

| New class | Kind | Implementation |
|---|---|---|
| `HtmlDocument` | Concrete product, `implements Document` | `generate()` returns `"Generating HTML document"` |
| `CsvDocument` | Concrete product, `implements Document` | `generate()` returns `"Generating CSV document"` |
| `HtmlDocumentGenerator` | Concrete creator, `extends DocumentGenerator` | `createDocument()` returns `new HtmlDocument()` |
| `CsvDocumentGenerator` | Concrete creator, `extends DocumentGenerator` | `createDocument()` returns `new CsvDocument()` |

**Modify nothing.**

- The `Document` interface, the `DocumentGenerator` creator class, and its
  `generate()` and `getDocumentCount()` methods stay the same.
- The existing products (`PdfDocument`, `WordDocument`, `TextDocument`) and
  creators (`PdfDocumentGenerator`, `WordDocumentGenerator`,
  `TextDocumentGenerator`) stay the same.
- `DocumentRegistry` stays the same.

**The shared-registry requirement is met automatically.** The new generators
extend `DocumentGenerator`, so they inherit the `registry` field initialized
from `DocumentRegistry.getInstance()` and the `generate()` method that records
each document. They cannot create their own registry because its constructor
is private. HTML and CSV documents are therefore counted in the same
application-wide total.

**Tests:** add tests to `DocumentGeneratorTest` checking the two new messages,
and extend the application-wide count test to include HTML and CSV
generators.
