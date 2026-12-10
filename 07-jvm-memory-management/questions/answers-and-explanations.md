# JVM — Answers and Explanations

1. The JVM loads and executes class-file bytecode and provides runtime services.
2. JDK includes development tools and runtime components; JVM executes bytecode. JRE remains a conceptual runtime term, though separate JRE packages are not universal today.
3. Loading obtains bytes and creates class identity; linking verifies/prepares/resolves; initialization runs class initializers.
4. The shared runtime area where class instances and arrays are allocated.
5. A per-invocation structure containing local variables, operand stack and runtime linking context.
6. It tracks the current JVM instruction for a thread; it is undefined while that thread executes native code.
7. Runtime references from which reachability is traced, such as live thread stacks, static references and JNI references.
8. An object is reachable when a reference path exists from a GC root.
9. The runtime compiles frequently executed bytecode into native code and applies optimizations.
10. It is a request/hint; runtime policy and conditions determine whether and when collection occurs.
11. Verification checks class-file correctness and bytecode constraints; preparation establishes static storage with defaults; resolution converts symbolic references.
12. Runtime type identity includes both binary name and defining loader.
13. Heap is shared object storage; each thread stack stores that thread's method frames.
14. HotSpot's native-memory area for class metadata; not a mandated JVM-spec physical layout.
15. Strong references keep objects reachable; soft may be cleared under pressure; weak do not keep objects strongly reachable; phantom supports cleanup coordination after reachability ends.
16. Higher throughput may allow longer pauses; lower pause goals can require more CPU and memory overhead.
17. Many allocated objects die young, so collectors can optimize around short-lived objects.
18. The runtime exits optimized compiled execution when assumptions are invalidated and resumes in a less optimized form.
19. Native memory, stacks, direct buffers, code cache, metadata and other process allocations are outside Java heap sizing.
20. jcmd requests diagnostics from a process; jstack prints thread stacks and lock state.
21. Examples include creating an instance, invoking a declared static method, assigning a non-constant static field and reflective initialization.
22. Compile-time constant variables can be inlined into client code and reading them need not initialize the declaring class.
23. Thread-local allocation buffers let a thread allocate from a reserved region cheaply. They are a HotSpot optimization, not a language guarantee.
24. They help a collector track references across regions/generations without scanning the entire heap every time.
25. A long-lived reference to a class loader, such as from a static registry, ThreadLocal or thread, can keep its classes and metadata alive.
26. A leak is unintended retention of objects; high allocation rate creates short-lived objects and may cause GC work without long-term retention.
27. A dominator is an object whose retention path dominates another object; removing it can make dominated objects unreachable.
28. Finalization is nondeterministic, can delay reclamation, resurrect objects and create security/maintenance complexity. Use explicit cleanup.
29. It can eliminate some allocations or replace objects with scalar values when escape analysis proves the object does not escape.
30. G1 targets balanced throughput and pause-time goals; low-latency collectors target shorter pauses with different CPU/footprint trade-offs. Measure on the target JDK.
31. Not necessarily; optimized execution may keep values in registers or eliminate storage.
32. No. Eligibility does not guarantee immediate reclamation.
33. No. -Xmx limits Java heap, not all native memory or thread stacks.
34. Yes. The defining class loader participates in runtime class identity.
35. No. Methods may be interpreted before becoming hot and can be deoptimized later.
36. Capture comparable heap dumps, inspect dominators/retaining paths, allocation profiles and GC logs, then identify growing owner graphs.
37. Inspect direct buffers, native allocations, thread count/stacks, Metaspace, code cache, JNI and native libraries.
38. A retained application class loader can keep its loaded classes and metadata alive after redeploy.
39. Inspect pause phases, live-set size, allocation, promotion, humongous allocation, CPU and collector logs under representative load.
40. It adds unpredictable work and pause costs, and the runtime may ignore it. Diagnose allocation and retention instead.
