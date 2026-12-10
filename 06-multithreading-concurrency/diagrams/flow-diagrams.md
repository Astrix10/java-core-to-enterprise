# Concurrency — Execution and Memory Diagrams

## Executor task lifecycle
```mermaid
flowchart TD
 A[Client submits task] --> B[Executor accepts or rejects]
 B -->|Accepted| C[Task queue]
 C --> D[Worker takes task]
 D --> E[Execute]
 E --> F[Complete Future]
 B -->|Rejected| G[Rejection policy]
```

## Monitor happens-before
```mermaid
sequenceDiagram
 participant T1 as Thread 1
 participant M as Monitor
 participant T2 as Thread 2
 T1->>M: acquire
 T1->>T1: update shared state
 T1->>M: release
 T2->>M: acquire same monitor
 Note over T1,T2: Unlock happens-before later lock
 T2->>T2: observe protected state
```

## CompletableFuture composition
```mermaid
flowchart LR
 A[supplyAsync: fetch] --> B[thenApply: map]
 B --> C[thenCompose: dependent async call]
 C --> D[handle: normalize outcome]
```

## Virtual-thread model
```mermaid
flowchart TD
 A[Many virtual threads] --> B[Runtime scheduler]
 B --> C[Carrier platform threads]
 C --> D[Operating system threads]
 B --> E[Virtual thread parks during supported blocking operation]
 E --> B
```

Virtual threads reduce the cost of thread-per-task concurrency for blocking workloads; they do not increase CPU core count.
