# Concurrency — Question Bank

## Beginner
1. Distinguish concurrency and parallelism.
2. What resources do threads in one process share?
3. Compare Runnable and Callable.
4. Name the Java Thread.State values.
5. What does interruption represent?
6. What is a race condition?
7. What does synchronized protect?
8. What does volatile guarantee?
9. What is an ExecutorService?
10. What is a Future?

## Intermediate
11. Why is count++ not atomic?
12. Explain monitor reentrancy.
13. What is a happens-before relationship?
14. Compare synchronized and ReentrantLock.
15. When should AtomicInteger be used?
16. Difference between shutdown and shutdownNow?
17. Explain thenApply versus thenCompose.
18. What happens when CompletableFuture completes exceptionally?
19. Explain deadlock and its four necessary conditions.
20. Why must InterruptedException not be silently swallowed?

## Advanced
21. Why does volatile not make a compound invariant safe?
22. Explain safe publication.
23. How do thread start and join create happens-before edges?
24. What is a lost update?
25. Compare CountDownLatch and CyclicBarrier.
26. Explain bounded queues and executor rejection policies.
27. Why can non-async CompletableFuture continuations be surprising?
28. What is starvation, and how does it differ from deadlock?
29. What is false sharing, conceptually?
30. How do virtual threads differ from platform threads?

## Output and reasoning
31. Does Thread.State.RUNNABLE prove a thread currently has a CPU?
32. Can two synchronized instance methods on the same object execute concurrently?
33. Does volatile int count make count++ atomic?
34. Does Future.get return before the submitted task completes?
35. Does virtual-thread use make CPU-bound work execute faster than available processors allow?

## Scenario-based
36. A fixed executor has an unbounded queue. What overload risk exists?
37. Two threads acquire locks in opposite orders. How would you prevent deadlock?
38. A request pipeline uses blocking I/O in parallelStream. What concern arises?
39. A counter is the only shared variable. What options exist for safe increments?
40. A task ignores interruption and blocks forever. What can the executor guarantee?
