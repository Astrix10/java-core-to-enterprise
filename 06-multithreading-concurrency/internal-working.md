# Internal Working — Concurrency and the Java Memory Model

## Thread execution
A platform thread is backed by an operating-system thread. A virtual thread is scheduled by the Java runtime over a smaller set of carrier platform threads. Virtual threads can park and unpark as supported blocking operations allow; the runtime can unmount a virtual thread from its carrier for supported operations.

## Monitor semantics
Entering synchronized acquires the associated monitor; leaving the block releases it, including exceptional exits. A successful lock acquisition observes actions that happened-before the corresponding unlock. Reentrancy permits the owning thread to enter the same monitor again.

## Volatile semantics
A write to a volatile variable synchronizes-with subsequent reads of that variable in the defined order. The edge establishes visibility and ordering around the write/read pair. It does not transform a multi-step expression into an atomic operation.

## Atomic variables
Atomic classes use compare-and-set style operations to update state atomically. The API promises atomic operations; implementation may use hardware instructions or runtime support. CAS loops can retry under contention. Use locks when multiple values must satisfy one invariant together.

## Executors
ExecutorService controls submission and lifecycle. A pool has worker threads, a task queue and a rejection policy. Queue capacity is part of application overload behaviour. A pool is not a guarantee that submitted work will execute promptly.

## CompletableFuture
A completion stage records a value or failure and triggers dependent actions when completion conditions are met. Non-async continuations may execute on the thread completing the prior stage. Async continuations use the supplied executor or default asynchronous facility. Avoid expensive blocking work in an unspecified completion thread.

## JMM boundary
The JMM defines legal observable outcomes, not a single CPU cache architecture. The same source can behave differently across runtimes if it relies on data races. Use synchronization constructs and documented happens-before relationships instead of assumptions about cache flushing or instruction order.
