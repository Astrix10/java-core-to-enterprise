# JVM Architecture, Memory Management and Garbage Collection

**Baseline:** Java 21 LTS. **Prerequisites:** Java platform, OOP and concurrency fundamentals.

## Learning outcomes
- Explain class loading, linking and initialization.
- Distinguish JVM runtime data areas and per-thread versus shared memory.
- Explain object reachability, GC roots and reference strengths.
- Compare garbage-collection strategies conceptually.
- Understand JIT compilation and deoptimization.
- Use JVM diagnostic tools and interpret heap/GC evidence.

## Study sequence
1. Read [theory](theory.md) and [runtime internals](internal-working.md).
2. Review [memory and class lifecycle diagrams](diagrams/flow-diagrams.md).
3. Run the [JVM diagnostic lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then inspect [explained answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Tooling
The examples use the JDK. For investigation, learn jcmd, jstack, jmap, jfr and GC logging. Tool availability and options depend on JDK distribution and runtime environment.

## Completion checklist
- [ ] Explain load, link and initialize.
- [ ] Distinguish heap, thread stacks, PC registers and method-area concepts.
- [ ] Identify common GC roots and reachability states.
- [ ] Explain why System.gc is only a request/hint.
- [ ] Compare throughput, pause time and footprint goals.
- [ ] Collect evidence before proposing a memory fix.

## Interactive lab

[Interactive Object Reachability Playground](simulations/reachability-playground.html) — use this browser-based simulation alongside the theory and practical Java examples.
