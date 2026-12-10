# Internal Working — Functional Java and Streams

## Lambda implementation
A lambda is translated to an implementation strategy chosen by the compiler/runtime. Modern javac commonly emits invokedynamic call sites linked through LambdaMetafactory. The Java language contract describes target typing and behaviour; it does not require every lambda to allocate a conventional anonymous inner-class object.

## Captured variables
Local variables captured by lambdas must be final or effectively final. The implementation captures the value needed by the lambda. This is not a general shared-variable mechanism. Mutable object references can still point to mutable state, so thread safety remains the programmer's responsibility.

## Stream pipeline construction
Intermediate operations build a pipeline description. A terminal operation initiates traversal of the source and invokes pipeline stages as elements flow through. Stateless stages can often be fused into a single traversal. Stateful stages may buffer, sort or coordinate data. Short-circuiting may stop upstream processing early.

## Spliterators
Streams use Spliterator abstractions to traverse and potentially partition sources. Characteristics such as ORDERED, SIZED, DISTINCT and SORTED can inform implementation choices. Some sources split efficiently; others do not. Parallel performance depends partly on the source's splitting characteristics.

## Collectors and parallel reduction
A Collector defines a supplier, accumulator, combiner, finisher and characteristics. Parallel execution can create partial containers and merge them. Correctness depends on the collector's contract; the combiner must merge partial results properly. CONCURRENT and UNORDERED characteristics affect when shared accumulation can be used.

## Common-pool considerations
Parallel streams commonly use the ForkJoin common pool. This shared resource can interact with unrelated parallel tasks in the same process. Do not use parallel streams as an unbounded I/O concurrency mechanism. For explicit task lifecycle, cancellation, timeouts or isolation, choose an executor designed for the application.

## Specification boundary
The Stream API specifies ordering, laziness, non-interference and reduction semantics. Exact thread assignment, task chunk size, lambda allocation and pipeline fusion are implementation concerns.
