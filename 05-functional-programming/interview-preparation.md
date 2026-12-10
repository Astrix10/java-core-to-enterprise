# Functional Java — Interview Preparation

## 60-second overview
Java's functional style passes behaviour through functional interfaces and composes transformations with lambdas and method references. Streams provide lazy pipelines over sources: intermediate stages describe transformations, and terminal operations trigger processing. I use map for one-to-one transformation, flatMap for flattening, collectors for grouped or mutable results, and reduce for associative aggregation. I keep stream functions stateless and non-interfering, and I use parallel streams only when workload and measurement justify them.

## High-value distinctions
- Functional interface: exactly one abstract method.
- Lambda capture: captured local variables must be final or effectively final.
- Stream: single-use pipeline, not a collection.
- map vs flatMap: transform vs transform-and-flatten.
- reduce vs collect: scalar combination vs result-container accumulation.
- orElse vs orElseGet: eager fallback vs lazy supplier.
- Parallel reduction: requires associative, contract-compatible combination.
- forEach vs forEachOrdered: no encounter-order guarantee vs preserve order when defined.

## Answer pattern
Describe the pipeline, identify laziness and the terminal trigger, explain how data is accumulated, and call out state, ordering or parallelism constraints.
