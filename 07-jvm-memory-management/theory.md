# JVM Architecture and Memory — Detailed Theory

## 1. JVM, JRE and JDK
The JVM is the abstract machine that executes class-file bytecode. The Java SE platform provides libraries and runtime services. A JDK adds development tools such as javac, javadoc, jcmd and jlink. JRE remains useful conceptually for the runtime environment, though modern JDK distributions do not always ship a separate JRE package.

## 2. Class loading lifecycle
Class loading obtains a binary representation and creates a Class object. Linking comprises verification, preparation and resolution. Initialization executes class variable initializers and static initializer blocks in the specified order.

The parent-delegation model is common in built-in class loaders: a loader delegates to its parent before local lookup. User-defined loaders can implement different strategies. Class identity depends on binary name and defining class loader; same-name classes from different defining loaders are distinct types.

Initialization is triggered by active uses defined by language/JVM rules, such as creating an instance, invoking a declared static method, assigning a non-constant static field or using reflective initialization. Reading a compile-time constant does not necessarily initialize its declaring class.

## 3. Runtime data areas
The JVM specification defines:
- **Heap:** shared by threads; class instances and arrays are allocated here.
- **Method area:** shared area for per-class structures, runtime constant pools and method data. The specification does not prescribe its physical implementation.
- **JVM stacks:** each thread has frames for method invocations, local variables, operand stacks and dynamic linking.
- **PC register:** each thread tracks its current JVM instruction; its value is undefined while executing a native method.
- **Native method stacks:** support native execution, with implementation-dependent representation.

In HotSpot, class metadata is commonly stored in native-memory Metaspace, while compiled code resides in a code cache. Do not confuse the specification's method area with a mandated physical region.

## 4. Stack frames and method calls
A frame is created for a method invocation and destroyed when it completes normally or abruptly. It contains a local-variable array, operand stack and reference to the runtime constant pool for the current method's class. Recursion creates additional frames. Deep recursion can cause StackOverflowError; large or retained object graphs can contribute to heap exhaustion.

## 5. Heap and object allocation
The heap stores objects and arrays and is managed by the garbage collector. Many collectors use generations or regions to exploit object-lifetime patterns, but exact layout and allocation strategy depend on collector and JVM implementation. Escape analysis may allow an optimizing JVM to eliminate some allocations or scalar-replace objects; do not assume every source-level new must correspond to a surviving heap object.

## 6. Reachability and garbage collection
An object is eligible for reclamation when no path from GC roots reaches it through strong references. Typical roots include live thread stacks, static references and JNI references. The exact root set varies with runtime state.

- Strong references keep objects reachable.
- Soft references may be cleared under memory pressure; do not use them as a predictable cache policy.
- Weak references do not keep an object strongly reachable.
- Phantom references support post-mortem cleanup coordination with ReferenceQueue; they do not provide access to the referent.

Finalization is deprecated for removal and should not be used for resource management. Use try-with-resources and explicit lifecycle APIs.

## 7. Garbage collector goals
Collectors trade throughput, pause-time behaviour, footprint and CPU cost. Serial collectors use simpler single-threaded collection; Parallel collectors emphasize throughput; G1 uses regions and targets pause-time goals; low-latency collectors such as ZGC target very short pauses with different trade-offs. Availability, defaults and capabilities depend on JDK build and platform. Measure under representative load before changing collectors.

## 8. JIT compilation
The JVM can interpret bytecode and compile frequently executed code to native machine code. Profiling and optimization may inline calls, eliminate redundant work and specialize hot paths. If assumptions become invalid, the runtime can deoptimize and return to less optimized execution. Warmup matters for performance measurements.

## 9. Diagnostics
- jcmd queries diagnostic operations for a running JVM.
- jstack prints thread stacks and synchronization information.
- jmap can inspect or dump heap information, subject to runtime permissions/options.
- Java Flight Recorder captures allocation, CPU and lock-contention events.
- Unified logging can report GC details, for example -Xlog:gc*.

Capture evidence before changing heap sizes or collectors. A large heap is not proof of a leak; inspect retention paths and allocation rate.

## 10. Memory troubleshooting workflow
1. Identify the symptom: rising heap after GC, long pauses, high allocation, thread growth or native-memory growth.
2. Capture repeatable telemetry and a baseline.
3. Inspect heap occupancy and object retention.
4. Identify dominators and retaining paths in a heap dump.
5. Distinguish Java heap from native memory and thread stacks.
6. Change one variable and compare under the same load.
