# JVM — Lifecycle and Memory Diagrams

## Class lifecycle
```mermaid
flowchart TD
 A[Load] --> B[Link]
 B --> C[Verify]
 C --> D[Prepare]
 D --> E[Resolve]
 E --> F[Initialize]
 F --> G[First active use]
```

Linking contains verification, preparation and resolution. Some resolution may be lazy.

## Runtime data areas
```mermaid
flowchart TB
 subgraph Shared[Shared across JVM threads]
 H[Heap: objects and arrays]
 M[Method-area concept: class metadata and runtime constant pools]
 end
 subgraph PerThread[Per-thread runtime data]
 P[PC register]
 S[JVM stack: method frames]
 N[Native method stack]
 end
```

## Reachability
```mermaid
flowchart TD
 A[GC roots] --> B[Strongly reachable graph]
 B --> C[Objects retained]
 D[Objects no longer reachable from roots] --> E[Eligible for reclamation]
```

Eligibility is not a promise of immediate collection.

## JIT optimization
```mermaid
flowchart LR
 A[Bytecode execution and profiling] --> B[Hot method detected]
 B --> C[Compile and optimize]
 C --> D[Optimized machine code]
 D --> E{Assumptions still valid?}
 E -- Yes --> F[Continue optimized execution]
 E -- No --> G[Deoptimization]
 G --> A
```
