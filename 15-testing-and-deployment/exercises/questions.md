# Testing and Deployment — Exercises

## Beginner
1. Add tests for normal, boundary and invalid inputs to PriceCalculator.
2. Add a parameterized test for multiple tax rates and amounts.
3. Run Maven clean test and inspect the Surefire report.
4. Inspect the built JAR and identify its classes and metadata.

## Intermediate
5. Add a repository integration test against a disposable database.
6. Replace a mock-heavy service test with a fake repository where appropriate.
7. Configure Failsafe for integration-test and verify phases.
8. Add a CI workflow using Java 21 and run clean verify.
9. Document compile/provided/runtime/test scope for a web application dependency set.

## Advanced
10. Create a test that controls asynchronous completion with a latch and bounded timeout.
11. Add a reproducible build checklist including dependency and plugin version controls.
12. Design expand/contract migration steps for renaming a persisted field.
13. Define health checks and rollback criteria for a blue-green release.
14. Conduct a dependency tree and vulnerability review.

## Acceptance criteria
- Tests assert behaviour and invariants.
- Integration dependencies are isolated and repeatable.
- Build uses Java 21 release targeting.
- Secrets remain outside source control.
- Deployment has health checks and rollback criteria.
