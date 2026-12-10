# Multithreading and Concurrency — Detailed Theory

## 1. Concurrency and parallelism
Concurrency is overlapping progress on multiple tasks. Parallelism is simultaneous execution on multiple processing resources. A single-core process can be concurrent through interleaving without executing instructions at the same instant.

Threads in one process share heap objects and process resources, while each thread has its own execution stack and program counter. Shared memory makes communication efficient but requires explicit correctness rules.

## 2. Tasks and thread creation
Thread represents an execution thread. Runnable describes a task without a result; Callable describes a task that returns a value and can throw a checked exception. Prefer submitting tasks to ExecutorService over manually creating one thread per unit of work.

Future represents a result that may become available later. get blocks until completion and can throw InterruptedException, ExecutionException or TimeoutException. Preserve interruption when it cannot be propagated: restore the interrupt flag with Thread.currentThread().interrupt().

## 3. Thread states and interruption
Thread.State values are NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING and TERMINATED. RUNNABLE includes a thread that may be executing or ready to run; it does not prove it currently owns a CPU.

Interruption is a cooperative cancellation signal. Blocking methods such as sleep, wait and join commonly clear interrupted status when throwing InterruptedException. Code should stop or propagate cancellation rather than silently swallow it.

## 4. Race conditions and critical sections
A race condition exists when correctness depends on unpredictable timing. count++ is a read-modify-write sequence, not one atomic action. Two threads can both read the same old value and overwrite one another's updates.

A critical section protects an invariant over shared state. Protection must cover the complete invariant, not just an individual field. A thread-safe map does not automatically make a multi-step check-then-act sequence atomic.

## 5. Intrinsic locks and synchronized
Every Java object can be used as a monitor. An instance synchronized method locks this; a static synchronized method locks the Class object. A synchronized block names a monitor explicitly.

Only one thread at a time can own a given monitor. Monitor release happens-before a subsequent acquisition of that same monitor. Prefer a private final lock object when state should be protected without exposing the object's intrinsic monitor.

## 6. volatile and atomic variables
A volatile read observes a value written by a preceding volatile write according to the Java Memory Model. Volatile also provides ordering/visibility guarantees, but it does not make compound operations such as count++ atomic.

AtomicInteger, AtomicLong and related classes provide atomic operations such as incrementAndGet and compareAndSet. They suit independent counters and state transitions. Multiple fields that must change together usually need a lock or one immutable state value updated atomically.

## 7. Locks and coordination utilities
ReentrantLock offers explicit lock/unlock, optional fairness, interruptible acquisition and condition variables. Always release a lock in finally. ReadWriteLock permits concurrent readers while coordinating writers, but has overhead and workload-dependent benefits.

CountDownLatch is a one-shot gate; CyclicBarrier coordinates a fixed group repeatedly; Semaphore limits concurrent access to permits; BlockingQueue supports producer-consumer handoff and backpressure. Choose a primitive whose lifecycle matches the problem.

## 8. Executors and task lifecycle
ExecutorService separates task submission from execution. Configure pool size, queue capacity and rejection behaviour deliberately. shutdown stops accepting new tasks while allowing submitted tasks to finish; shutdownNow requests interruption of running tasks and returns tasks that never commenced. Neither can force arbitrary code to stop.

A fixed pool bounds workers but an unbounded queue can still permit unbounded memory growth. Use bounded queues and an explicit overload policy for production systems.

## 9. CompletableFuture
CompletableFuture composes asynchronous stages with thenApply, thenCompose, thenCombine, exceptionally and handle. thenApply transforms a completed value; thenCompose flattens a future-producing function. Async variants use a supplied executor or a default asynchronous facility if none is given. Pass a deliberate executor when isolation, capacity or lifecycle matters.

join throws unchecked CompletionException for exceptional completion; get exposes checked exceptions. Cancellation and timeouts should be part of the task contract rather than added after resource exhaustion.

## 10. Java Memory Model and happens-before
The JMM defines visibility and ordering between actions in different threads. Important happens-before edges include:
- Program order within one thread.
- Monitor unlock before a later lock of the same monitor.
- A volatile write before a subsequent read of that same field.
- Thread.start before actions in the started thread.
- All actions in a thread before another thread successfully returns from join on it.
- Transitivity of happens-before.

Without a happens-before relationship, unsynchronized reads and writes may observe stale values or reorderings allowed by the model. Do not use sleeps as a substitute for synchronization.

## 11. Deadlock, starvation and livelock
Deadlock requires mutual exclusion, hold-and-wait, no preemption and circular wait. Establish a global lock order, reduce nested locks, or use timed/interruptible acquisition to lower risk. Starvation means a thread cannot obtain needed resources; livelock means threads remain active but make no useful progress.

## 12. Virtual threads in Java 21
Virtual threads are lightweight threads managed by the Java runtime and are useful for high-concurrency, mostly blocking workloads. They support a thread-per-task style without dedicating an OS thread to every task. They do not make CPU-bound work faster; CPU parallelism remains bounded by available processors.

Do not pool virtual threads merely to limit their number. Use semaphores or other admission controls for scarce downstream resources. Be aware of pinning and blocking interactions for the specific JDK release, and validate with diagnostics when performance matters.

## 13. Practical rules
- Minimize shared mutable state.
- Keep lock scope as small as correctness allows.
- Never swallow InterruptedException without a deliberate cancellation policy.
- Bound queues and external resource concurrency.
- Prefer immutable messages between tasks.
- Test invariants repeatedly; a passing run does not prove absence of races.
