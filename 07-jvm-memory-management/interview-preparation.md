# JVM — Interview Preparation

## 60-second overview
The JVM loads and verifies classes, initializes them on active use, and executes bytecode with runtime data areas for shared heap/class data and per-thread execution state. Garbage collection reclaims objects no longer reachable from roots. JIT compilation optimizes hot code, and deoptimization can occur when assumptions change. In production I use GC logs, heap dumps, thread dumps, jcmd and JFR to distinguish retained heap, allocation pressure and native-memory growth before tuning flags.

## High-value distinctions
- JVM specification vs HotSpot implementation.
- Heap vs thread stack vs Metaspace/native memory.
- Loading vs linking vs initialization.
- Reachability vs immediate collection.
- Allocation rate vs retained live set.
- Throughput vs pause-time goals.
- Interpretation, compilation and deoptimization.
- Java heap sizing vs total process memory.

## Answer pattern
Identify the memory area or lifecycle phase → explain the runtime mechanism → name diagnostic evidence → distinguish portable guarantees from implementation details.
