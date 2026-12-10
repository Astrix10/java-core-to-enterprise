# Functional Java — Solution Guidance

1. Use small Predicate values and compose with and/or/negate. Keep validation semantics explicit.
2. Use filter for selection and map for transformation; keep one responsibility per stage.
3. Use Optional.map/flatMap through each nullable boundary and decide where absence should become a domain error.
4. Use Period.between(birthDate, referenceDate); validate future birth dates.
5. Use groupingBy with downstream counting or a reducing collector. For BigDecimal totals, reduce from BigDecimal.ZERO with BigDecimal::add.
6. Use groupingBy(word -> word, counting()) after consistent normalization.
7. Use flatMap(List::stream), then filter with a non-blank predicate.
8. Function.andThen applies the second transformation after the first; compose applies it before.
9. Use a counter or logging supplier to show that orElse evaluates eagerly while orElseGet is lazy.
10. A concurrent collector needs a correct concurrent accumulation contract; do not mark a collector CONCURRENT without proving the accumulator is safe.
11. Subtraction is not associative; a partitioned reduction can produce a different answer.
12. Use collect, groupingByConcurrent or partitioned immutable results rather than shared unsynchronized mutation.
13. Preserve ordering only when the domain needs it; unordered processing may improve parallel flexibility but changes guarantees.
14. Use a benchmark harness with warmup/forks and realistic source sizes, not a single ad-hoc timing.
