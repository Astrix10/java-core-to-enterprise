# Testing and Deployment — Interview Preparation

## 60-second overview
I treat tests as executable behaviour contracts at multiple levels: focused unit tests, real-boundary integration tests, contract checks and a smaller set of end-to-end paths. Maven provides a repeatable project model and lifecycle; I target Java 21 with release configuration, keep dependency scopes correct and use verify as a quality gate. Deployment promotes the same tested artifact, externalizes configuration/secrets, uses health checks and observability, and plans rollback and backward-compatible database migrations.

## High-value distinctions
- Unit vs integration vs contract vs end-to-end tests.
- Stub vs fake vs mock vs spy.
- Maven phase vs plugin goal.
- package vs verify vs install.
- Surefire vs Failsafe.
- compile vs provided vs runtime vs test scope.
- JAR vs WAR vs EAR.
- Readiness vs liveness.
- Rolling vs blue-green vs canary.
- Build once/promote vs rebuild per environment.

## Answer pattern
State the behaviour/quality risk → select the appropriate test boundary → explain deterministic setup and cleanup → describe build artifact and runtime contract → mention rollout and rollback.
