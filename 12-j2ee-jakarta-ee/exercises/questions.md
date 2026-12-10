# Jakarta EE — Exercises

## Beginner
1. Create a CDI bean with constructor injection and a qualifier.
2. Model an immutable request DTO and validate it with Jakarta Validation constraints.
3. Create a JPA entity with a generated identifier and non-negative balance rule.
4. Trace an entity from new through managed, detached and removed states.

## Intermediate
5. Configure a JTA persistence unit backed by a container DataSource.
6. Implement a transactional transfer service with row locks and deterministic lock ordering.
7. Add a @Version field and handle optimistic locking conflicts.
8. Compare request-, session- and application-scoped beans with use cases.
9. Add cascaded validation and translate violations at an application boundary.

## Advanced
10. Design a CDI service whose dependencies and scopes remain safe under concurrent requests.
11. Demonstrate flush versus commit with a constraint violation.
12. Refactor an entity exposed directly by a REST endpoint into a DTO boundary.
13. Compare container-managed transactions with explicitly managed transactions in plain JDBC.
14. Document deployment requirements for a Jakarta EE 11-compatible server and a servlet-only container.

## Acceptance criteria
- Use jakarta.* namespace consistently.
- Define scope and transaction ownership explicitly.
- Protect persisted invariants with database constraints.
- Avoid request-specific state in shared beans.
- Deploy only to a runtime that implements the required APIs.
