# CPSC 2150 Final Benchmark: Patterns and Testing

You have **150 minutes** to complete this benchmark. **AI tools are not permitted**.

This benchmark assesses your ability to apply abstraction, Builder, Strategy, and Observer in Java, connect those components into a small system, and implement JUnit tests from a supplied test plan.

## Time and points

| Phase       |  Suggested Time |  Points |
|-------------|----------------:|--------:|
| Builder     |      15 minutes |      10 |
| Strategy    |      40 minutes |      25 |
| Observer    |      20 minutes |      15 |
| Integration |      20 minutes |      10 |
| Testing     |      55 minutes |      40 |
| **Total**   | **150 minutes** | **100** |

The suggested times are guidance. Move between phases based on your progress and the verification output.

## Project structure

```text
src/main/java/cpsc2150/finalbenchmark/builder/
src/main/java/cpsc2150/finalbenchmark/strategy/
src/main/java/cpsc2150/finalbenchmark/observer/
src/main/java/cpsc2150/finalbenchmark/integration/
src/test/java/cpsc2150/finalbenchmark/testing/
```

Each production phase has its own README. The testing directory contains its own README and the single supplied test plan. Read the relevant README before editing a phase.

## Required environment

- Amazon Corretto **25.0.3**
- Gradle **9.6.1**, supplied through the wrapper
- JUnit **6.0.0**, configured in `build.gradle`

Do not modify Gradle configuration.

## Rules about supplied code

These rules are essential because the autograder relies on the supplied API.

1. **Do not rename, move, or delete any supplied file.**
2. **Do not change any package declaration.**
3. **Do not add classes or interfaces.**
4. **Do not change an existing class name, interface name, constructor, method name, parameter list, return type, or visibility unless a TODO and the phase README explicitly direct you to complete that declaration.**
5. You may add private helper methods when useful, but no helper is required by the specification or autograder.
6. Do not modify `build.gradle`, `settings.gradle`, Gradle wrapper files, or instructor-provided verification/support files.
7. Do not modify `TEST_PLAN.md`.

Changing a required public API will likely cause the affected phase to receive no credit because the autograder cannot call an API that no longer matches the specification.

## Verification commands

Run commands from the project root if you use the terminal, or run them from anywhere with Gradle tool window

```bash
./gradlew verifyBuilder
./gradlew verifyStrategy
./gradlew verifyObserver
./gradlew verifyIntegration
```

To attempt all four production verifications even when one phase has a compilation failure:

```bash
./gradlew verifyAll
```

To compile and run all three of your test suites:

```bash
./gradlew verifyTesting
```

The three testing suites are attempted independently so that a problem in one pattern does not automatically prevent testing credit for the other patterns.

## Meaning of verification results

Verification is a limited diagnostic, **NOT GRADING**. The autograder checks additional requirements, edge cases, and implementation details.

### `COULD NOT COMPILE`

The phase did not compile, so its behavioral verification checks could not run. Use the compiler failure message and the phase README to correct the Java/API problem.

### `MAJOR ISSUES DETECTED`

The phase compiled, but it did not satisfy one or more _fundamental_ public verification requirements. Significant corrections are likely needed.

### `NEEDS MORE WORK`

The phase compiled and satisfied some broad verification requirements, but several important issues remain. Continue working on the phase when time permits.

### `MOSTLY READY`

The phase compiled and satisfied most broad verification requirements. Minor corrections may still be needed. Moving on is reasonable when time is limited.

### `READY TO MOVE ON`

The phase compiled and satisfied all broad public verification requirements. Hidden grading checks may still identify missing behavior or edge cases.

A passing or favorable verification result does **NOT** guarantee full credit and does not predict a particular score. Use the READMEs and your understanding of the material to decide whether the work is complete.

## Failure isolation

The benchmark confines errors as much as possible:

- Builder, Strategy, and Observer are compiled and graded independently.
- Integration imports and uses all three pattern APIs. An API or compilation error in an earlier phase may also prevent Integration from compiling.
- Each pattern's student test suite is compiled independently. A broken production phase may prevent its corresponding local test suite from running, but should not block the other two suites.
- The hidden autograder also runs student tests against an instructor reference implementation before performing seeded-defect testing. This allows the testing work to be evaluated separately from the student's production implementation whenever the required test API is intact.

The isolation cannot make code that is (intentionally) coupled together magically work when a dependency is failing. 

## Testing phase

Implement all **13** test methods supplied in:

```text
src/test/java/cpsc2150/finalbenchmark/testing/
```

The tests are distributed across three files, but all test cases are specified in the single `TEST_PLAN.md` file. Each supplied test initially contains a `fail()` call. Remove that call after implementing the test.

The local `verifyTesting` task confirms that each suite compiles and passes against the corresponding code currently in the project. The autograder additionally checks the suites against a correct reference implementation and a small bank of seeded defects.
This means that, like with the production code verification tasks, a good verification report is not a guarantee of a very good or even passing grade.

## Submission

To submit, just drag the entire src folder from IntelliJ into Gradescope. Do not zip anything.

[Submission Link](https://www.gradescope.com/courses/1315268/assignments/8316528/submissions)

Do not forget to end your recording and then submit the recording link to Canvas.