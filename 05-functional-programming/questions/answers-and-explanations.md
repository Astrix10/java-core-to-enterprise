# Functional Java — Answers and Explanations

1. It has exactly one abstract method, making it a target type for lambdas and method references.
2. The annotation asks the compiler to enforce the one-abstract-method contract.
3. A lambda expression provides an implementation of a functional interface in a concise, target-typed form.
4. A method reference names an existing method or constructor when its signature matches the target functional method.
5. Predicate, Function, Consumer and Supplier; primitive specializations also exist.
6. A local variable is final or is assigned once and never reassigned after initialization, allowing safe capture.
7. A Stream is a pipeline abstraction for processing a source of elements, not a storage collection.
8. Intermediate operations build lazy stages; terminal operations trigger evaluation and produce a result or side effect.
9. Optional models a value that may be absent, most commonly as a method return.
10. LocalDate is a calendar date without a time zone; Instant is a point on the UTC timeline.
11. A Stream represents one traversal/pipeline execution and is consumed by its terminal operation.
12. Intermediate operations are generally deferred until the terminal operation starts traversal.
13. map transforms one element into one value; flatMap transforms an element into a stream-like sequence and flattens results.
14. reduce combines to a single value; collect accumulates into a result container using a Collector contract.
15. A map keyed by classifier values, commonly mapping each key to a list or downstream aggregate.
16. orElse evaluates its argument eagerly; orElseGet calls a supplier only when the Optional is empty.
17. Interfering with the source or relying on mutable shared state can invalidate assumptions and break sequential or parallel correctness.
18. IntStream, LongStream and DoubleStream provide primitive-specialized operations and reduce boxing.
19. and/or/negate compose predicates into reusable boolean rules.
20. When the lambda merely calls an existing method and the reference makes intent clearer.
21. Associativity means grouping does not change the result: (a⊕b)⊕c = a⊕(b⊕c). Parallel tasks combine partial results in different groupings.
22. Subtraction is not associative; different partitioning/grouping can produce a different result.
23. An operation that may need information across elements, such as sorted or distinct, and may buffer or coordinate data.
24. They can stop processing once enough information is known, for example anyMatch or findFirst.
25. It traverses and can split a source for sequential or parallel processing, with characteristics describing the source.
26. A supplier, accumulator, combiner, finisher and characteristics that define mutable reduction.
27. Parallel streams commonly share the ForkJoin common pool, so CPU tasks can compete with other work using that pool.
28. Blocking tasks can occupy common-pool workers and reduce throughput for unrelated computations; use a deliberate I/O execution strategy.
29. forEach does not promise encounter order; forEachOrdered preserves it for ordered streams, often with coordination cost.
30. Prefer a loop when it is clearer, involves complex mutation/control flow, or makes error handling more direct.
31. No. Intermediate stages are lazy; the terminal operation initiates evaluation.
32. Once. The stream is consumed; create a new pipeline from the source for another traversal.
33. The contained value, and the fallback expression is still evaluated before the call.
34. Yes, for an ordered stream the resulting list follows encounter order.
35. No. Stream operations create a processing pipeline; they do not mutate the source by default.
36. ArrayList is not thread-safe for concurrent mutation; use a collector or a correctly synchronized/concurrent destination.
37. orElseGet, because it evaluates the supplier only when the Optional is empty.
38. Use groupingBy with a downstream reducing collector. For monetary values, reduce BigDecimal from BigDecimal.ZERO with BigDecimal::add, not double.
39. Parallel partitions can combine in a different order/grouping and change the result.
40. Extract pure transformations and predicates, use collectors for accumulation, and move required effects to a clear terminal boundary.
