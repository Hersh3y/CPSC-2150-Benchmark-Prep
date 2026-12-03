# Testing Phase — 40 Points

Suggested time: **55 minutes**

Implement the **13** supplied JUnit test methods using `TEST_PLAN.md` as the specification.

The tests are separated into three files so that Builder, Strategy, and Observer testing can be compiled and graded as independently as possible:

- `TestShipmentBuilder.java` — 3 tests
- `TestDeliveryStrategy.java` — 4 tests
- `TestShipmentObserver.java` — 5 tests

There are no student-written Integration tests in this benchmark.

## Required work

For every supplied test method:

1. Write the test according to the test plan and proper Junit test setup for "good" Junit tests
2. Remove the starter `fail("TODO: Test not implemented.")` call.

The method name in each JUnit file exactly matches the `Test Name` in `TEST_PLAN.md`.

## Restrictions

- Do not rename, remove, or add test classes.
- Do not rename, remove, or change the signature of any supplied test method.
- Do not change package declarations.
- Do not modify `TEST_PLAN.md`.
- Do not add Integration tests.
- Private helper methods inside the supplied test classes are permitted, but none are required.

## Local verification

From the project root, attempt all three suites with:

```bash
./gradlew verifyTesting --continue
```

The three suites are compiled and run independently. The local task runs each suite against the corresponding production code currently in this project.

Passing local verification only means the tests compile and pass against that code. The autograder separately runs the tests against an instructor reference implementation and a small bank of seeded defects to evaluate whether the tests detect incorrect behavior.
