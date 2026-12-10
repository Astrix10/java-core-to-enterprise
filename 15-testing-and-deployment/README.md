# Java Testing, Maven, Packaging and Deployment

**Baseline:** Java 21 LTS. **Prerequisites:** Core Java, JDBC and the web/enterprise chapters.

This chapter turns Java code into a tested, reproducible and deployable artifact.

## Learning outcomes
- Design tests at unit, integration, contract and end-to-end boundaries.
- Use JUnit 5 assertions, parameterized tests and lifecycle hooks.
- Understand test doubles and the limits of mocks.
- Read and maintain Maven POMs and dependency scopes.
- Explain Maven lifecycle phases, plugins and reproducible builds.
- Package JAR/WAR artifacts and manage runtime configuration.
- Design CI checks, deployment strategies, health checks and rollback plans.

## Study sequence
1. Read [theory](theory.md) and [build/test internals](internal-working.md).
2. Review [quality and deployment diagrams](diagrams/flow-diagrams.md).
3. Run the [Maven/JUnit lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then read [explained answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Lab commands
- mvn clean test
- mvn clean verify
- mvn package
- mvn dependency:tree

## Completion checklist
- [ ] Write isolated tests around observable behaviour.
- [ ] Know when to use mocks versus real collaborators.
- [ ] Explain Maven lifecycle and dependency scopes.
- [ ] Build artifacts with Java 21 release targeting.
- [ ] Configure environments and secrets outside source code.
- [ ] Deploy with health checks, observability and rollback readiness.
