# Testing, Maven and Deployment — Detailed Theory

## 1. Testing as a feedback system
A test is an executable statement about observable behaviour. Tests should detect regressions, document contracts and make changes safer. A useful test has clear setup, action and assertions, with failures that point to one cause.

Test the public behaviour of a component rather than private implementation details. Tests tightly coupled to method call order or internal fields often break during harmless refactoring.

## 2. Test levels
- Unit tests exercise a small unit without external infrastructure.
- Integration tests exercise real boundaries such as JDBC, files, HTTP clients or a database.
- Contract tests verify interactions against a published interface/schema.
- End-to-end tests exercise a deployed system through representative user/system journeys.
- Performance, load, resilience and security tests validate non-functional requirements.

The test pyramid is a heuristic: prefer many fast focused tests, fewer integration tests and a smaller number of end-to-end tests. Risk and architecture should determine the actual mix.

## 3. JUnit 5
JUnit Jupiter provides test annotations, assertions, parameterized tests and lifecycle callbacks. @Test marks a test; @BeforeEach and @AfterEach run around each test; @BeforeAll and @AfterAll run once per test class under the configured lifecycle. @ParameterizedTest runs the same behaviour for multiple inputs.

Use assertThrows to assert failure contracts and assertAll to group related assertions. Prefer deterministic tests; do not depend on wall-clock timing, random values or uncontrolled external systems. Inject a Clock, random source or collaborator when deterministic control is needed.

## 4. Test doubles and mocking
A stub supplies predetermined answers; a fake is a lightweight working implementation; a mock verifies interactions; a spy wraps a real object while observing selected calls. Use test doubles to isolate boundaries, not to mock every object.

Excessive mocking verifies implementation choreography instead of outcomes. Prefer real value objects and small in-memory fakes where practical. When mocking is appropriate, assert meaningful interactions such as an external command being issued exactly once.

## 5. Test data and isolation
Each test should own its data and clean up resources. Avoid shared mutable fixtures across tests unless reset is guaranteed. Database integration tests need schema isolation, transaction cleanup or disposable databases. Test ordering should not be a hidden dependency.

For asynchronous and concurrent code, coordinate with latches/barriers, deadlines and deterministic test hooks. Avoid Thread.sleep as a synchronization mechanism. A stress test can reveal a race but cannot prove its absence.

## 6. Maven project model
The POM describes coordinates (groupId, artifactId, version), packaging, properties, dependencies, repositories, build plugins and profiles. Dependency scopes include compile, provided, runtime, test and system (system scope is generally discouraged). Transitive dependencies are resolved through the dependency graph.

Use dependency:tree to inspect why an artifact is present. Dependency convergence, exclusions and version management should be deliberate. Keep secrets out of POM files and settings committed to source control.

## 7. Maven lifecycle
The default lifecycle includes validate, compile, test, package, verify, install and deploy. Invoking a later phase executes earlier phases in order. clean is a separate lifecycle. Plugins bind goals to lifecycle phases; the lifecycle phase and plugin goal are not the same thing.

Surefire runs unit tests in the test phase. Failsafe is commonly used for integration-test and verify phases so post-test checks/cleanup can occur. The exact plugin behaviour depends on configuration and version.

## 8. Compiler and reproducibility
Set maven.compiler.release to 21 (or use the compiler plugin's release setting) to compile against Java 21 language rules and documented platform APIs. This is preferable to only setting source and target. Record Maven/JDK versions, plugin versions and dependency versions. Reproducible builds also require stable inputs and controlled timestamps/environment where supported.

## 9. Packaging
JAR packages Java classes/resources for libraries and executable applications. WAR packages a web application for a servlet/Jakarta web container. EAR can aggregate enterprise modules for runtimes supporting that packaging. The packaging type does not itself supply the required runtime APIs.

A compile-time API dependency marked provided is expected from the deployment runtime. Do not package conflicting container APIs in the WAR.

## 10. Configuration and secrets
Build one artifact and promote it through environments. Keep database URLs, passwords, keys and environment-specific endpoints outside source code and artifacts. Use environment variables, deployment configuration or a secrets manager with restricted access and rotation.

Validate configuration at startup. Fail clearly when mandatory settings are missing; do not silently run in an insecure fallback mode.

## 11. CI pipeline
A reliable pipeline checks out code, installs the target JDK, resolves dependencies, compiles, tests, verifies formatting/static analysis where required, packages artifacts and publishes immutable outputs. Restrict workflow permissions, pin trusted actions according to organizational policy, protect release credentials and retain test/build reports.

Do not deploy when required checks fail. Separate untrusted pull-request validation from privileged release workflows.

## 12. Deployment patterns
Rolling deployment replaces instances gradually; blue-green switches traffic between two environments; canary releases a small portion of traffic first. Each approach needs health checks, metrics, rollback criteria and compatible database migrations.

Database changes should follow expand/contract principles where old and new application versions may overlap. Add backward-compatible schema first, deploy code that supports both forms, migrate data, then remove obsolete schema in a later release.

## 13. Runtime operations
Expose readiness and liveness concepts distinctly. A process can be alive but not ready to serve traffic. Capture structured logs, metrics and traces with correlation identifiers. Define latency/error/saturation indicators, resource limits, graceful shutdown, timeouts and retry policies.

## 14. Definition of done
- Tests cover success, validation, boundary and failure paths.
- Integration dependencies are isolated and repeatable.
- Build targets the intended Java release.
- Artifact coordinates and dependencies are controlled.
- Secrets/configuration are externalized.
- Deployment has health checks, observability and rollback.
