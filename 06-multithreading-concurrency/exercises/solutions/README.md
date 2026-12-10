# Concurrency — Solution Guidance

1. Submit Callable instances and call Future.get; handle timeout, interruption and execution failure deliberately.
2. synchronized protects the whole critical section; AtomicInteger offers atomic operations for a single value.
3. CountDownLatch(1) is a simple start gate; workers await and the coordinator calls countDown once.
4. Set a cancellation flag or interrupt the worker. Blocking code should propagate or restore interruption and exit.
5. Use a bounded ArrayBlockingQueue or LinkedBlockingQueue and define what happens when producers outpace consumers.
6. Pass an explicit executor to async stages; compose dependent work with thenCompose.
7. Acquire locks in a single documented order so opposite-order cycles cannot form.
8. Timeout the waiting stage and also define cancellation/cleanup for the actual operation; a timeout alone may not stop remote work.
9. Use a blocking workload with a realistic downstream limit. Compare throughput, resource use and latency, not just thread creation counts.
10. Protect the complete reservation invariant with one lock or atomically replace one immutable state value.
11. Use a bounded queue, explicit rejection policy, metrics and caller-facing overload response.
12. A race may not manifest on every run. Use memory-model reasoning and tools; do not infer safety from successful output.
13. Stop producers before consumers or use a defined termination message; ensure blocked workers can exit during shutdown.
14. Capture thread dumps to inspect BLOCKED/WAITING states and use JFR to locate contention and scheduling behaviour.
