# Concurrency and JVM — Interview Questions

1. Concurrency vs parallelism.
2. Runnable vs Callable.
3. Explain Java thread states.
4. What is a race condition?
5. Why is count++ not atomic?
6. synchronized vs volatile.
7. AtomicInteger vs LongAdder.
8. Explain happens-before.
9. What edges are created by start and join?
10. What is safe publication?
11. Explain monitor reentrancy.
12. How does ReentrantLock differ from synchronized?
13. What is deadlock and how do you prevent it?
14. Starvation vs livelock.
15. CountDownLatch vs CyclicBarrier.
16. ExecutorService lifecycle and shutdown.
17. Bounded queue vs unbounded queue.
18. Future vs CompletableFuture.
19. thenApply vs thenCompose.
20. Why can a non-async continuation block an unexpected thread?
21. Platform vs virtual threads.
22. When should virtual threads not be used?
23. What does class-loader identity mean?
24. JVM runtime data areas.
25. Heap vs stack vs Metaspace.
26. What are GC roots?
27. Strong vs soft vs weak vs phantom references.
28. Why is System.gc not deterministic?
29. Compare throughput and low-pause collector goals.
30. Explain JIT compilation and deoptimization.
31. How would you investigate a memory leak?
32. Why can native memory grow while heap stays stable?
33. What are thread dumps and JFR useful for?
34. What is false sharing?
35. Why is sleep not a synchronization mechanism?

## Answer checkpoints
State the invariant and happens-before edge. For JVM internals distinguish specification from HotSpot. For diagnostics state which evidence you would capture and how it isolates the cause.
