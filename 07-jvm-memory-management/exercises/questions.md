# JVM — Exercises

## Beginner
1. Run the diagnostic demo with different -Xms and -Xmx values and record Runtime memory values.
2. Explain which local variables and static references may keep an object reachable.
3. Use jcmd -l and inspect a running demo process.

## Intermediate
4. Create two classes with static initializers and observe active-use initialization.
5. Capture a thread dump and identify RUNNABLE, WAITING and BLOCKED threads.
6. Enable unified GC logging and correlate allocation with collection events.
7. Create a WeakReference experiment and document why collection timing is nondeterministic.

## Advanced
8. Capture a heap dump from a controlled memory-growth workload and identify a dominator.
9. Create a class-loader retention example and explain which reference prevents unloading.
10. Use JFR to inspect allocation hotspots and lock contention.
11. Compare G1 and a supported alternative on the same workload with latency and throughput measurements.
12. Write a memory-incident report separating heap, Metaspace, direct buffers, stacks and code cache.

## Acceptance criteria
- Do not claim GC timing is deterministic.
- Distinguish JVM-spec areas from HotSpot implementation details.
- Use measurements and retaining paths to support diagnosis.
- Record JDK version and flags with every experiment.
