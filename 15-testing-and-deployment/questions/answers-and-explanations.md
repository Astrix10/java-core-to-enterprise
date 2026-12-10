# Testing and Deployment — Answers and Explanations

1. It verifies a small unit's observable behaviour in isolation.
2. Unit tests isolate a unit; integration tests exercise real boundaries/components together.
3. It is the JUnit 5 programming model for tests, lifecycle, assertions and extensions.
4. Runs before each test method.
5. Runs one test definition with multiple input sets.
6. It verifies that an operation throws an expected exception type.
7. A stub, fake, mock or spy substitutes/observes a dependency in a test.
8. Maven is a build and dependency-management tool based on project models and lifecycles.
9. Project Object Model describing coordinates, dependencies, build plugins and configuration.
10. JAR packages Java classes/resources; WAR packages a web application for a web container.
11. validate, compile, test, package, verify, install and deploy are ordered phases; later phases run earlier ones.
12. A goal is a plugin task; a phase is a lifecycle stage to which goals can be bound.
13. compile is available throughout normal compile/runtime; provided is expected from runtime; runtime is needed at runtime but not main compile; test is test-only.
14. It runs preceding phases through verify, including compile, test and package under the default lifecycle.
15. Surefire runs unit tests in test; Failsafe is conventionally used for integration-test and verify.
16. It shows resolved direct/transitive dependencies and why they are present.
17. It targets Java release language/API compatibility in one setting.
18. Order/parallelism can expose cross-test interference and nondeterminism.
19. A fake when a simple real in-memory implementation gives clearer behaviour than interaction assertions.
20. A versioned package built from a specific source commit and dependency/toolchain inputs.
21. Private implementation can change without changing behaviour; tests then fail for irrelevant reasons.
22. Use latches, futures, conditions and bounded deadlines to coordinate on events.
23. Property-based tests explore many generated cases and invariants beyond selected examples.
24. Builds use controlled tool/dependency versions and stable inputs so the same source produces predictable outputs.
25. Provided is expected from the deployment runtime and should not normally be packaged; runtime dependencies are included as needed.
26. Restricts what a compromised workflow or pull request can modify/access.
27. Rolling replaces instances progressively; blue-green switches traffic between environments; canary sends a limited share to a new release.
28. Expand schema compatibly, deploy dual-compatible code, migrate data, then remove old schema later.
29. Readiness decides whether traffic should be routed; liveness indicates whether the process should be restarted.
30. It ensures each environment runs the exact tested binary rather than rebuilding different outputs.
31. No. package precedes verify; it does not execute later phases.
32. Yes. Maven runs preceding phases in the selected lifecycle.
33. No. Test dependencies are limited to test compilation/execution.
34. No. --release also constrains the documented platform API surface for that release.
35. No. Unit tests do not prove database, network, deployment or production configuration behaviour.
36. Inspect static mutable state, shared files/database rows, test order assumptions and non-isolated ports/resources.
37. Classloading conflicts, linkage errors or container API incompatibility may occur; container APIs should normally be provided scope.
38. Use backward-compatible expand/contract migration so old/new instances can operate during overlap.
39. Readiness should fail; process may remain alive while recovering.
40. Resolution can change unexpectedly, builds become less repeatable and newly introduced transitives may contain defects/vulnerabilities.
