# Jakarta EE — Answers and Explanations

1. Jakarta EE is a set of enterprise Java specifications and APIs implemented by compatible runtimes.
2. J2EE evolved into Java EE and transferred to the Eclipse Foundation as Jakarta EE.
3. Namespace transition began with Jakarta EE 9; packages use jakarta.* and older Java EE used javax.*.
4. A container/runtime manages lifecycle, dependency injection, transactions, security and other platform services.
5. CDI is the Contexts and Dependency Injection specification for injection and contextual lifecycle.
6. @Inject asks CDI to resolve and provide a dependency.
7. JPA is the Jakarta Persistence API for object-relational mapping and persistence contexts.
8. EntityManager manages entity lifecycle and interacts with the persistence context.
9. JTA provides transaction coordination across resources.
10. It defines declarative object constraints and validation APIs.
11. Request scope lasts a request; application scope lasts the application.
12. A qualifier disambiguates beans of the same type.
13. New, managed, detached and removed.
14. persist makes a new entity managed; merge copies detached state to a managed instance and returns that instance.
15. It tracks managed entity instances and changes for a unit of work.
16. It establishes declarative transactional behaviour in a supporting container/interceptor environment.
17. The provider checks a version field during update and detects conflicting concurrent changes.
18. A container-managed EntityManager associated with the configured persistence unit.
19. Stateless beans do not retain conversational state for one client; stateful beans do and have lifecycle/passivation considerations.
20. It receives messages asynchronously through container-managed messaging integration.
21. A proxy can route calls to the contextual instance associated with the active scope.
22. The bean is shared across requests, so field state can race or leak across users.
23. Flush synchronizes persistence-context changes to SQL; commit completes the transaction. Flush can occur before commit.
24. merge copies state into a managed instance; the input detached object does not become managed again.
25. The method declares whether it joins, starts, suspends or requires a transaction according to its transaction model.
26. Lazy data needs an open persistence context/provider session; accessing after detachment can fail.
27. Entities carry persistence concerns and lazy relationships; response models should define an explicit stable API contract.
28. No. Validation does not enforce database uniqueness or prevent concurrent write races.
29. Tomcat implements Servlet/Pages web APIs but not all platform services such as CDI, JPA, JTA and EJB.
30. The major javax.* to jakarta.* namespace/API compatibility transition.
31. The provider detects managed-state changes and synchronizes them at flush/transaction completion.
32. It detects a version mismatch caused by concurrent modification.
33. No. A normal HTTP call is an external side effect and is not automatically enlisted in the database transaction.
34. The application context lifetime, shared across requests.
35. No. A newly constructed entity is transient until made managed through persistence operations or loaded by EntityManager.
36. Shared mutable state is unsafe and can leak one request's user identity to another; use request-scoped context or explicit parameters.
37. Continue with the managed instance returned by merge.
38. Mark rollback-only/roll back so partial transactional updates are not committed.
39. CDI/JPA/JTA implementations and full Jakarta EE integration may be absent.
40. Use pessimistic locks, optimistic @Version checks or atomic conditional updates with a clear retry/conflict policy.
