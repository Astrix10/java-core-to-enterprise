# Advanced Core Java — Exercises

## Beginner
1. Build a String normalization utility that trims, collapses repeated whitespace and defines null behaviour.
2. Create an enum OrderStatus with allowed transitions and reject invalid transitions.
3. Write a custom checked exception for a recoverable import failure and preserve the original cause.
4. Convert a mutable data carrier into a record with constructor validation.

## Intermediate
5. Implement a generic firstNonNull method using a bounded type parameter.
6. Write copyInto(List<? super T> destination, List<? extends T> source).
7. Demonstrate try-with-resources with two resources; make one close operation fail and inspect suppressed exceptions.
8. Create a runtime annotation and a small reflection-based validator.
9. Model a closed result domain with a sealed interface and exhaustive switch.

## Advanced
10. Review code using raw collections and remove unchecked operations without weakening the public contract.
11. Design an immutable value object containing a collection and explain its immutability depth.
12. Create a versioned migration note for a legacy Serializable type; explain why untrusted streams are rejected.
13. Inspect compiled generic code with javap -c -v and identify erased signatures and bridge methods.
14. Compare string construction strategies with a repeatable benchmark harness; do not infer performance from one wall-clock run.

## Acceptance criteria
- Explain design decisions, not only syntax.
- Avoid raw types and unchecked casts.
- Make null and exception behaviour explicit.
- Do not claim deep immutability unless nested mutable state is controlled.
