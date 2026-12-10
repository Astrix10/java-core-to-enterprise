# Java Debugging and Production Scenarios

For each scenario: identify the symptom, gather evidence, find the invariant/boundary, propose a minimal correction and describe regression validation.

## Language and API
1. A HashMap lookup fails after a key object is mutated. Explain and fix.
2. A null Integer causes a production NullPointerException. Trace the unboxing path.
3. A generic API uses raw collections and fails with ClassCastException. Remove the unsafe boundary.
4. A record is assumed deeply immutable but exposes a mutable list. Repair the value contract.
5. A resource close fails while the request body already threw. Explain suppressed exceptions.

## Collections and streams
6. A HashSet stores apparent duplicates. Inspect equals/hashCode.
7. A TreeSet drops elements that are not equals. Inspect comparator consistency.
8. A parallel stream corrupts a shared ArrayList. Replace side-effect accumulation.
9. A parallel reduce gives different totals. Inspect associativity and numeric type.
10. A CopyOnWriteArrayList update is not visible to an existing iterator. Explain snapshot semantics.

## Concurrency and JVM
11. A counter loses increments. Select a correct atomicity mechanism.
12. A service has stale flag reads. State the missing happens-before edge.
13. Two workers deadlock. Inspect lock ordering and thread dump.
14. A bounded executor rejects tasks. Decide backpressure/rejection contract.
15. Virtual threads do not improve CPU-bound throughput. Explain why.
16. Heap grows after each major collection. Inspect dominators and retaining paths.
17. RSS grows but heap does not. Inspect native memory, direct buffers and stacks.
18. Metaspace grows after redeploy. Inspect class-loader retention.

## I/O, database and web
19. A UTF-8 file corrupts on one machine. Inspect charset defaults and decoding.
20. A TCP service truncates messages. Add protocol framing and read loops.
21. A server allocates using client length prefix. Add bounded validation.
22. JDBC connections exhaust. Inspect pool metrics, transaction duration and close paths.
23. A transfer debits without credit. Enforce one transaction and rollback.
24. A servlet leaks request data between users. Remove shared mutable instance state.
25. A JSP executes SQL in scriptlets. Move work into service/controller.
26. A user changes an object ID and views another tenant's data. Enforce object-level authorization.
27. REST command is duplicated after timeout. Add durable idempotency semantics.
28. A file upload overwrites server paths. Generate names and validate storage boundaries.
29. A SOAP endpoint fetches external XML entities. Harden XML parsing.

## Build and deployment
30. Tests fail only in parallel CI. Inspect shared fixtures, ports and data.
31. WAR has Servlet API classes packaged. Correct dependency scope.
32. Deployment is healthy but cannot receive traffic. Inspect readiness.
33. New code overlaps old schema in rolling deployment. Use expand/contract migration.
34. A transitive dependency is vulnerable. Trace dependency path, update and retest.
35. A production issue cannot be correlated across logs. Add request/trace identifiers and safe structured logging.
