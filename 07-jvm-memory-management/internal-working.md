# Internal Working — JVM, Memory and GC

## Loading, linking and initialization
A defining class loader creates runtime class identity. Verification checks class-file structure and bytecode constraints. Preparation establishes static storage with default values. Resolution converts symbolic references into direct runtime structures as needed. Initialization executes class initializers under JVM-controlled synchronization so class initialization is performed once.

## Frames and operand stacks
Method invocation creates a frame with local-variable slots and an operand stack. Bytecode instructions load values, operate on stack entries and store results. The verifier checks stack types and instruction consistency. JIT compilation can execute optimized native code rather than interpreting every instruction.

## Garbage collection and roots
Collectors identify objects reachable from roots and reclaim storage that is no longer needed. Many collectors move or compact objects, update references and maintain remembered sets/card tables for cross-region references. Exact algorithms vary. Object finalization is not a reliable lifecycle mechanism.

## Generational hypothesis
Many applications allocate numerous short-lived objects and fewer long-lived ones. Generational collectors exploit this by collecting young regions more frequently and treating older objects differently. G1 and other collectors implement different region/generation strategies. Do not extrapolate one collector's layout to all JVMs.

## JIT and deoptimization
Hot code is profiled and may be compiled with speculative assumptions. Inlining and escape analysis can reduce dispatch and allocation costs. If assumptions fail, compiled code can be deoptimized. This dynamic optimization explains why cold-start and steady-state performance differ.

## Metaspace and native memory
In HotSpot, class metadata is stored in native memory in Metaspace. Native memory also includes code cache, thread stacks, direct buffers and other runtime/native allocations. Heap settings do not cap all process memory. When resident memory exceeds expectations, examine native memory as well as Java heap.

## Specification boundary
Heap shape, header layout, exact GC algorithm, object placement, TLABs, compressed references, code-cache organization and JIT heuristics are JVM implementation details. The JVM and Java specifications define the portable contract.
