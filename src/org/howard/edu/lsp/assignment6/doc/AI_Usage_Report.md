# AI Usage Report — Assignment 6

## AI conversations

- **Tool:** Claude (Anthropic), through the Claude Code extension in VS Code.
- **Date:** November 16, 2026.
- **Link:** Claude Code conversations run locally in VS Code and do not produce a
  public claude.ai share URL, so there is no link to give.

**What it was used for:** I pasted the full Assignment 6 prompt, including the
`IntegerSetTest.java` template from Appendix A. Claude copied my Assignment 5
`IntegerSet.java` into the `assignment6` package, changing only the package
declaration. Claude then filled in all 47 predefined test methods using the
Arrange–Act–Assert pattern. It kept every method name and Javadoc unchanged and
added one private helper, `setOf(int...)`, which builds a new set for each test.
Claude also drafted this report.

**How the result was checked:** The tests were checked by hand against the
Assignment 5 behavior of `IntegerSet`. They cover normal, empty, boundary
(`Integer.MIN_VALUE` / `Integer.MAX_VALUE`), exception (`assertThrows` for
`largest()` and `smallest()`), non-mutation, and result-independence cases. They
also check the exact `toString()` format. The suite was compiled with JDK 25 and
run with the JUnit 5 console launcher (JUnit Platform 1.10.2): all 47 tests
passed. As an extra check, Claude ran the suite against 7 copies of
`IntegerSet`, each with one deliberate bug (for example, reversed `complement`,
missing space in `toString()`, `union` changing its input, and `isSubsetOf`
checking the wrong direction). Each bug made at least one test fail. Those
copies were temporary and are not part of the submission.

## External websites and references

- None were used.
