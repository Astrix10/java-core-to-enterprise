# Functional Java — Detailed Theory

## 1. Functional programming in Java
Java supports a functional style alongside object-oriented programming. Behaviour can be passed as a value through a functional interface, making transformations composable without manually managing every loop and temporary collection.

A functional interface has exactly one abstract method. It may still contain default, static and private methods. @FunctionalInterface asks the compiler to verify the intended contract. Common JDK types include Predicate<T>, Function<T,R>, Consumer<T>, Supplier<T> and primitive specializations such as IntPredicate.

## 2. Lambdas and method references
A lambda provides an implementation of a functional interface. Parameter and return types are often inferred from the target type. A lambda is an expression whose target functional interface determines its meaning.

A lambda may capture local variables only when they are final or effectively final. This prevents the captured local from changing after capture. Instance fields can be read or modified, but shared mutable state still needs a concurrency policy when used across threads.

Method references are concise forms of lambdas when the body simply invokes an existing method: String::trim, System.out::println or ArrayList::new. Use them when they improve clarity, not merely to shorten code.

## 3. Function composition
Function.andThen composes a second transformation after the first; compose applies the supplied function before the current function. Predicate.and/or/negate builds reusable boolean rules. Keep composed functions small and side-effect-free where possible.

## 4. Stream fundamentals
A Stream is a pipeline over a source, not a collection that stores elements. Intermediate operations such as filter, map, sorted and distinct are lazy; they describe work. A terminal operation such as collect, reduce, count, forEach or findFirst triggers evaluation. A Stream is single-use and should not be reused after a terminal operation.

Streams can come from collections, arrays, generated values, I/O APIs and other sources. stream() produces a sequential stream; parallelStream() may use parallel execution. Prefer readability and correctness before micro-optimizing.

## 5. Stateful and stateless operations
A stateless operation can process each element without depending on other elements' processing history. A stateful operation such as sorted or distinct may need to buffer or coordinate elements. Short-circuiting operations such as findFirst, findAny, anyMatch and limit can stop processing early, subject to ordering and pipeline semantics.

Stream behavioural parameters should generally be non-interfering (not mutate the source) and stateless. Mutating an external list from forEach while streaming that same list is a common source of errors.

## 6. Reduction and collection
reduce combines elements into one value. A valid parallel reduction depends on an associative accumulator and compatible identity/combine rules. Subtraction is not associative, so parallelizing a subtraction reduction changes the meaning.

collect accumulates into a mutable result container using a Collector. Use Collectors.toList, toSet, joining, groupingBy, partitioningBy and downstream collectors for common transformations. Do not assume a collector's returned list is immutable unless the API explicitly says so.

## 7. Optional
Optional represents a present or absent result and is commonly used as a return type. Prefer map, flatMap, filter, orElseGet and orElseThrow to compose absence handling. orElse evaluates its argument eagerly; orElseGet evaluates the supplier only when empty.

Avoid using Optional as a universal replacement for null: Optional fields, parameters, collection elements and serialization boundaries may make the model harder to use. Choose a clear domain representation.

## 8. Primitive streams and numeric results
IntStream, LongStream and DoubleStream avoid some boxing overhead and provide numeric operations such as sum, average, min and max. mapToInt converts an object stream to an IntStream; boxed converts primitive values back to wrappers.

Be explicit about overflow and numeric precision. An int sum can overflow; money should use BigDecimal with a defined rounding policy.

## 9. Parallel streams
Parallel streams split work across tasks and combine results, commonly using the ForkJoin common pool. They help only when the workload is large enough, decomposable, and the per-element work outweighs coordination overhead.

Avoid blocking I/O in common-pool parallel streams, shared mutable accumulation, assumptions about execution order, and nested parallelism without measurement. forEach does not guarantee encounter order; use forEachOrdered when ordering is required, accepting possible throughput cost.

## 10. Date and time API
java.time types are immutable and thread-safe. Use LocalDate for a date without a time zone, LocalDateTime for a local date-time, Instant for a timeline point, and ZonedDateTime when zone rules matter. Convert at system boundaries deliberately; a local time does not always uniquely identify an instant during daylight-saving transitions.

## 11. Good stream design
- Prefer descriptive pipeline stages over deeply nested lambdas.
- Do not hide important mutation inside map or filter.
- Use a loop when it is clearer than a stream.
- Keep a stream pipeline single-use.
- Choose collectors instead of side-effecting shared lists.
- Benchmark parallelism with a representative workload.
