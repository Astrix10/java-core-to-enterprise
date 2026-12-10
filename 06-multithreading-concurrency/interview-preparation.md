# Concurrency — Interview Preparation

## 60-second overview
Java concurrency is about correctness before throughput. I identify shared mutable state and the invariant it represents, then protect it with a happens-before mechanism such as synchronized, volatile for visibility, or atomic operations for single-value updates. I prefer ExecutorService for task lifecycle and CompletableFuture for stage composition. I bound queues and downstream concurrency, preserve interruption, and choose virtual threads for high-concurrency blocking workloads—not to accelerate CPU-bound work.

## Frequently tested distinctions
- Concurrency vs parallelism.
- Runnable vs Callable.
- synchronized vs volatile vs atomic.
- Unlock/lock happens-before and volatile write/read.
- shutdown vs shutdownNow.
- thenApply vs thenCompose.
- Deadlock vs starvation vs livelock.
- Platform vs virtual threads.
- Thread-safe collection vs atomic multi-operation workflow.

## Answer pattern
Name the invariant → identify the race or visibility problem → choose the synchronization contract → explain lifecycle, cancellation and overload → mention how you would test and observe it.
