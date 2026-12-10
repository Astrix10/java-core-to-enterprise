# Collections Framework — Solution Guidance

1. Use Map.merge(word, 1, Integer::sum); normalize case and punctuation before counting.
2. Use LinkedHashSet when equality semantics match the desired duplicate definition and encounter order must remain.
3. Compose comparators explicitly with comparing, reversed and thenComparing.
4. Use Deque, typically ArrayDeque; push and pop at one end.
5. Keep the heap comparator consistent with the desired top-K ordering and specify tie-breaking so output is deterministic.
6. Override removeEldestEntry for a simple LRU policy; access-order mode changes iteration order on reads.
7. Mutating a hash-relevant field changes hash/equality state after placement. Make key values immutable.
8. List.copyOf produces an unmodifiable snapshot; Collections.unmodifiableList returns a view backed by the original list.
9. Use iterator.remove or removeIf when the predicate is safe and non-interfering.
10. HashMap is the general unordered lookup option; TreeMap gives sorted keys and navigable range operations at logarithmic costs.
11. Use compute/merge and value types with appropriate atomicity. Avoid compound read-modify-write sequences that are not atomic.
12. Use JMH or repeated controlled tests, not one System.nanoTime measurement. Measure the production-like operation pattern.
13. Ensure comparator result zero matches domain equality where sorted Set/Map semantics rely on that equivalence.
14. Return an immutable snapshot, a defensive copy or a documented read-only view; choose based on whether subsequent internal changes should be visible.
