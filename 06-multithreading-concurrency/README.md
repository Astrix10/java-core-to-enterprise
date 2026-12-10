# Multithreading and Concurrency

**Baseline:** Java 21 LTS. **Prerequisites:** Core Java, OOP, Collections and Functional Java.

## Outcomes
- Explain concurrency versus parallelism and shared process state.
- Create tasks with Runnable/Callable and manage execution with ExecutorService.
- Recognize race conditions, visibility, atomicity and ordering.
- Use synchronized, volatile, locks, atomics and concurrent collections correctly.
- Compose asynchronous work with Future and CompletableFuture.
- Diagnose deadlock, starvation, contention and unsafe shared state.
- Explain Java 21 virtual threads and their workload fit.

## Study path
1. [Theory](theory.md) → [JMM and runtime internals](internal-working.md).
2. Inspect [execution diagrams](diagrams/flow-diagrams.md).
3. Run the [concurrency lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then review [answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Completion checklist
- [ ] Explain race conditions and happens-before.
- [ ] Select synchronized, volatile, locks or atomics based on the invariant.
- [ ] Use executors with explicit lifecycle and overload behaviour.
- [ ] Preserve interruption and define cancellation.
- [ ] Explain virtual-thread strengths and limitations.

## Interactive lab

[Interactive Concurrency Schedule Playground](simulations/concurrency-schedule-playground.html) — use this browser-based simulation alongside the theory and practical Java examples.
