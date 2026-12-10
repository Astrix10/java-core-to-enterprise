# J2EE and Jakarta EE Enterprise APIs

**Baseline:** Java 21 LTS. **Platform target:** Jakarta EE 11. **Prerequisites:** Core Java, OOP, JDBC, Servlets and web fundamentals.

This chapter studies container-managed enterprise APIs without Spring or Spring Boot.

## Learning outcomes
- Explain the evolution from J2EE and Java EE to Jakarta EE.
- Distinguish web containers from full Jakarta EE platform runtimes.
- Use CDI for dependency injection and contextual lifecycle.
- Map entities and relationships with Jakarta Persistence (JPA).
- Define transactional boundaries with Jakarta Transactions (JTA).
- Understand Enterprise Beans (EJB) roles and lifecycle.
- Apply Jakarta Validation to object constraints.
- Package and deploy a Jakarta EE application.

## Study sequence
1. Read [theory](theory.md) and [container internals](internal-working.md).
2. Review [platform diagrams](diagrams/flow-diagrams.md).
3. Run/inspect the [enterprise API lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then review [explained answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Version and container boundary
Jakarta EE 11 supports Java SE 17 or newer, so it is compatible with Java 21. It includes CDI 4.1, Persistence 3.2, Transactions 2.0, Enterprise Beans 4.0 and Validation 3.1. The platform uses jakarta.* namespaces. A full Jakarta EE 11 compatible server is required for the complete set of container services; Tomcat alone is not such a server.

## Completion checklist
- [ ] Explain platform/container responsibilities.
- [ ] Inject dependencies with CDI and choose scope correctly.
- [ ] Explain EntityManager and persistence context.
- [ ] Define transaction boundaries and propagation.
- [ ] Use entity validation and database constraints.
- [ ] Distinguish EJB services from CDI-managed beans.
