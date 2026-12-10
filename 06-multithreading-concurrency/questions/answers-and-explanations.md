# Concurrency — Answers and Explanations

1. Concurrency is overlapping progress; parallelism is simultaneous execution on multiple processing resources.
2. Threads share heap objects and process resources; each thread has its own stack and program counter.
3. Runnable has no result and cannot declare checked exceptions from run; Callable returns a value and can throw checked exceptions.
4. NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING and TERMINATED.
5. It is a cooperative cancellation/request signal, not a forced thread kill.
6. Correctness depends on unpredictable timing/interleaving of operations.
7. It enforces exclusive monitor ownership and establishes visibility/order through unlock/lock happens-before.
8. Volatile provides visibility and ordering for reads/writes of that variable, not atomicity for compound operations.
9. It accepts tasks and manages their execution and lifecycle.
10. It represents a task result that may complete later and supports waiting/cancellation.
11. It is a read, compute and write sequence; another thread can interleave between steps.
12. A thread can re-enter a monitor it already owns; the monitor tracks ownership and reentrance.
13. A formal ordering relation guaranteeing visibility of earlier actions to later actions.
14. synchronized is language-level monitor locking; ReentrantLock offers explicit lifecycle, timed/interruptible acquisition and conditions.
15. For independent values with atomic operations and no multi-field invariant.
16. shutdown rejects new tasks and lets submitted work finish; shutdownNow requests interruption and returns tasks that did not start.
17. thenApply maps a value; thenCompose maps to another stage and flattens it.
18. Dependent stages observe exceptional completion; use exceptionally, handle or whenComplete according to recovery/observation needs.
19. Deadlock involves mutual exclusion, hold-and-wait, no preemption and circular wait.
20. It is the cooperative cancellation signal. Swallowing it prevents callers/executors from stopping work as requested.
21. A multi-step check-update sequence can interleave even if each volatile access is visible.
22. Publish an object only after its invariants are established, using a happens-before mechanism.
23. Actions before start happen-before actions in the started thread; actions in a thread happen-before another thread successfully returns from join.
24. Two updates read the same old value and one overwrites the other.
25. CountDownLatch is one-shot; CyclicBarrier coordinates a fixed group and can be reused for phases.
26. An unbounded queue can grow without bound under sustained overload; bounded queues plus rejection/backpressure make overload explicit.
27. A non-async continuation may execute on the thread completing the prior stage, affecting latency and blocking.
28. Starvation is prolonged inability to acquire resources; deadlock is a cycle of dependencies with no progress.
29. False sharing occurs when independently updated variables occupy the same cache line, causing cache-coherence traffic.
30. Platform threads map to OS threads; virtual threads are lightweight runtime-managed threads scheduled over carrier platform threads.
31. No. RUNNABLE includes ready-to-run and executing states.
32. Not when both use the same object's monitor; they contend for the same lock.
33. No. The read-modify-write increment is still compound.
34. No. get waits for completion, unless it times out or the waiting thread is interrupted.
35. No. Virtual threads do not add CPU cores or accelerate CPU-bound algorithms.
36. The queue can consume unbounded memory and increase latency before tasks are rejected or fail.
37. Enforce one global lock order, reduce nested locks, or use timed/interruptible acquisition.
38. Blocking work can occupy common-pool workers and interfere with unrelated tasks; use a deliberate I/O concurrency strategy.
39. Use synchronized/lock, AtomicInteger or LongAdder depending on compound invariant and contention profile.
40. It can request interruption but cannot safely force arbitrary task code to stop. The task must cooperate.
