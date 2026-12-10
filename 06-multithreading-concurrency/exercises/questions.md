# Concurrency — Exercises

## Beginner
1. Submit Callable tasks to a fixed executor and collect results through Future.
2. Implement a counter with synchronized and AtomicInteger; compare the contracts.
3. Use CountDownLatch to make several workers begin together.
4. Demonstrate cooperative cancellation with interruption.

## Intermediate
5. Implement producer-consumer using BlockingQueue and bounded capacity.
6. Compose three asynchronous stages with CompletableFuture and a deliberate executor.
7. Create a deadlock using two locks, then resolve it with global lock ordering.
8. Implement a task timeout and define cancellation for the underlying work.
9. Compare platform-thread and virtual-thread-per-task executors for a blocking simulation.

## Advanced
10. Implement a thread-safe reservation service where a multi-field invariant must hold atomically.
11. Design bounded executor admission and rejection behaviour for an API workload.
12. Use a stress test to explore a data race; explain why a passing run is not proof of correctness.
13. Implement producer/consumer with explicit shutdown and poison-pill or interruption policy.
14. Diagnose thread contention using thread dumps and JFR.

## Acceptance criteria
- Define task lifecycle and executor shutdown.
- Preserve interruption.
- State the happens-before mechanism protecting shared state.
- Bound scarce resources and queued work.
- Test invariants, not a particular thread schedule.
