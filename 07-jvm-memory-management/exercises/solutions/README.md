# JVM — Solution Guidance

1. Runtime reports committed, free and maximum heap values; correlate with command-line flags and GC logs rather than treating them as exact live-object size.
2. Strong paths from GC roots retain objects. A local may be optimized or considered dead before method exit when no longer used.
3. Use jcmd -l to identify local JVM processes; inspect only processes you own or are authorized to inspect.
4. Class initialization is triggered by active use according to JLS/JVM rules; use a non-constant static field to demonstrate.
5. Thread state is a snapshot; inspect stack traces, lock owner and repeated dumps to infer whether a thread is making progress.
6. Enable -Xlog:gc* and correlate timestamped phases with workload and allocation.
7. A weak reference may remain non-null until collection and clearing occur; System.gc is only a hint.
8. Compare heap dumps, inspect dominator tree and incoming retaining paths; distinguish intended caches from unintended retention.
9. Remove all strong references to the application ClassLoader, including threads, ThreadLocals, static registries and callbacks.
10. Use JFR recordings with allocation and lock events; attribute hotspots before optimizing.
11. Fix workload, JDK build, heap, warmup and machine conditions; compare p50/p99 pauses, throughput and CPU.
12. Report live heap after collection, retained object types, native memory, thread count, collector configuration and remediation evidence.
