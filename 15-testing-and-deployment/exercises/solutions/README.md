# Testing and Deployment — Solution Guidance

1. Assert exact money values with BigDecimal and verify invalid inputs fail consistently.
2. Use CsvSource/MethodSource so each case exercises the same behaviour contract.
3. Inspect XML/text reports, failure traces and test counts rather than relying only on the process exit code.
4. Inspect META-INF/MANIFEST.MF and class/resource paths; runtime dependencies may not be bundled in a plain JAR.
5. Use disposable database/schema state and clean it regardless of test outcome.
6. A fake is useful when the collaborator's behaviour matters but exact mock interactions do not.
7. Configure integration-test and verify goals so teardown/reporting runs after integration tests.
8. Set up Java 21, use Maven wrapper if committed, run clean verify and publish reports/artifact only on success.
9. Mark APIs supplied by the container as provided; test libraries as test; drivers needed at runtime as runtime or normal compile scope according to use.
10. Await an event/future with a deadline; fail with diagnostics on timeout and always release/stop workers.
11. Pin plugins/dependencies, record JDK/Maven versions and avoid dynamic version ranges.
12. Add new column, deploy compatible readers/writers, backfill, switch traffic, then remove old column in a later release.
13. Define readiness, smoke tests, error/latency thresholds, observation window and automatic/manual traffic rollback.
14. Inspect transitive dependencies and severity/exploitability, upgrade or mitigate, then rerun tests and scan.
