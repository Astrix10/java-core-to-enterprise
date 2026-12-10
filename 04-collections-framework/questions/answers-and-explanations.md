# Collections Framework — Answers and Explanations

1. Iterable exposes an iterator; Collection adds group operations such as size, add and remove.
2. A Map models key-value associations, not individual elements. Its keySet, values and entrySet provide collection views.
3. ArrayList is a strong default for ordered, indexed data with frequent reads and append operations.
4. A Set prevents duplicate elements according to its equality or ordering semantics.
5. LinkedHashSet preserves encounter/insertion order; HashSet makes no such order promise.
6. TreeSet uses natural ordering or a supplied Comparator.
7. Queue represents processing order; Deque supports insertion and removal at both ends.
8. poll returns null when empty; remove throws NoSuchElementException.
9. put returns the previous value associated with the key, or null if there was no mapping (with a null-value ambiguity for HashMap).
10. They create unmodifiable collections/maps and reject null elements, keys or values.
11. Equal keys must have equal hash codes. Hashing locates a candidate bucket; equals distinguishes keys within it.
12. Mutation of hash/equality state may cause lookup to search a different bucket from where the entry was stored.
13. Multiple keys can map to one bucket. HashMap checks hashes and key equality within the bin; modern OpenJDK can treeify dense bins under certain conditions.
14. A table resize occurs when mappings exceed the current threshold based on capacity and load factor.
15. ArrayList gives constant-time indexed reads; LinkedList indexed access traverses. Middle insertion in ArrayList shifts elements; LinkedList must first locate the node, so it is not automatically faster.
16. Comparable defines natural ordering in the type; Comparator supplies an external ordering strategy.
17. Subtraction can overflow. Use compare methods or comparator factories.
18. A fail-fast iterator may detect structural changes outside its own supported mutation operations and throw ConcurrentModificationException.
19. Use Iterator.remove when supported, or collection-specific bulk operations. Do not structurally mutate the collection through another reference during iteration.
20. The priority queue guarantees access to the head according to ordering, not that its iterator traverses all elements in sorted order.
21. A view reflects changes through its backing collection; a snapshot captures membership at creation. Both can be unmodifiable through the returned reference.
22. TreeSet uses compareTo/compare, not equals, to determine ordering-equivalence. Inconsistency can make Set semantics surprising.
23. OpenJDK may convert a dense bucket to a balanced tree when implementation thresholds/capacity conditions are met. This is not part of the Map interface contract.
24. The iterator sees the array snapshot taken at iterator creation; later writes are not visible to that iterator.
25. Iteration spans multiple synchronized calls. The caller must lock the wrapper for the entire traversal to prevent interleaving.
26. Hashtable is a legacy synchronized map; ConcurrentHashMap is designed for concurrent access and provides atomic compound operations.
27. It atomically computes a missing mapping for a key. The mapping function should be short and should not recursively update the same map in problematic ways.
28. Extra links preserve encounter/access order, at additional memory and write-maintenance cost.
29. Threshold is derived from capacity and load factor. A higher load factor saves space but can increase collisions; exact resizing is implementation-specific.
30. Fail-fast is best-effort detection of incorrect structural modification; it provides no synchronization or visibility guarantees.
31. Three elements remain; duplicates are allowed in a List.
32. One remains for each pair of equal elements, assuming equals/hashCode are correct.
33. Lexicographical natural String order, according to String.compareTo.
34. The smallest integer is returned first.
35. No. List.copyOf returns an unmodifiable snapshot of source elements at creation.
36. LinkedHashMap maintains insertion order by default.
37. Use Comparator.comparingInt(Student::score).reversed().thenComparing(Student::name), with clear tie-break rules.
38. CopyOnWriteArrayList can fit read-heavy, low-write workloads, accepting copy cost on mutation.
39. Hash lookup can become unreliable because the stored bucket was chosen using the old hash.
40. Return List.copyOf(internalList), a defensive copy, or a documented unmodifiable view depending on required semantics.
