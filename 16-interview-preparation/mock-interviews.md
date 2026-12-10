# Java Mock Interview Rounds

Run each round aloud. Give a direct answer first, then deepen when prompted. Suggested timing is for self-practice, not a strict exam clock.

## Round 1 — Core Java foundations
1. Explain String immutability and pooling.
2. Explain equals/hashCode and their collection impact.
3. Compare checked and unchecked exceptions.
4. Explain generics and type erasure.
5. Explain record shallow immutability.
6. Describe class loading, linking and initialization.
7. Explain a memory leak in a garbage-collected language.
8. Explain JVM heap, stack and method-area concept.
9. Show how try-with-resources handles suppressed exceptions.
10. Explain a design decision where composition is preferable to inheritance.

## Round 2 — Collections and functional Java
1. Choose a collection for insertion order and uniqueness.
2. Explain HashMap lookup and resize.
3. Explain a mutable-key failure.
4. Design a comparator with deterministic tie-breaking.
5. Explain fail-fast iterators.
6. Build a stream pipeline for filtering and grouping.
7. Explain map vs flatMap.
8. Explain reduce vs collect.
9. Diagnose a parallel stream data race.
10. Explain how you benchmark collection choices responsibly.

## Round 3 — Concurrency and JVM
1. Explain race condition and happens-before.
2. Compare synchronized, volatile and atomics.
3. Explain deadlock prevention.
4. Design bounded task execution.
5. Explain CompletableFuture chaining and exception handling.
6. Explain virtual-thread workload fit.
7. Interpret a thread dump with BLOCKED threads.
8. Diagnose heap retention with a heap dump.
9. Explain a GC pause trade-off.
10. Distinguish Java heap from native memory.

## Round 4 — I/O, JDBC and Jakarta
1. Explain byte vs character I/O.
2. Trace ByteBuffer flip/compact.
3. Explain TCP message framing.
4. Design JDBC transaction ownership.
5. Explain isolation and lost updates.
6. Explain servlet lifecycle and thread safety.
7. Refactor JSP scriptlets to MVC and JSTL.
8. Explain CDI scope and JPA persistence context.
9. Explain REST idempotency for payment creation.
10. Threat-model a multi-tenant API.

## Round 5 — Testing and engineering maturity
1. Explain test pyramid trade-offs.
2. Design deterministic async tests.
3. Explain Maven lifecycle and dependency scopes.
4. Explain Surefire vs Failsafe.
5. Plan a backwards-compatible schema migration.
6. Design blue-green deployment health gates.
7. Explain how to respond to a vulnerable dependency.
8. Describe a production debugging process with logs, metrics, traces and dumps.

## Follow-up drill
For every answer ask:
- What is the exact contract?
- What happens on failure?
- How would you prove it with a test?
- What changes under concurrency?
- What would you monitor in production?
