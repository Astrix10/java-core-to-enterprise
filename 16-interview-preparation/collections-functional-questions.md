# Collections and Functional Java — Interview Questions

1. Distinguish List, Set, Map, Queue and Deque.
2. Why is Map not a subtype of Collection?
3. How does ArrayList grow conceptually?
4. Explain HashMap bucket lookup and collisions.
5. What triggers a HashMap resize?
6. What are HashMap tree bins in OpenJDK?
7. Why must hash keys remain stable?
8. HashSet vs LinkedHashSet vs TreeSet.
9. HashMap vs LinkedHashMap vs TreeMap.
10. Comparable vs Comparator.
11. Why should a comparator avoid subtraction?
12. What does fail-fast mean?
13. Why is ConcurrentModificationException not thread safety?
14. CopyOnWriteArrayList use cases and trade-offs.
15. synchronizedList iteration requirements.
16. PriorityQueue ordering guarantees.
17. Unmodifiable view vs immutable snapshot.
18. What is a functional interface?
19. How does lambda target typing work?
20. What is effectively-final capture?
21. map vs flatMap.
22. Intermediate vs terminal stream operations.
23. Why is Stream single-use?
24. reduce vs collect.
25. What is a downstream collector?
26. Why must parallel reduction be associative?
27. orElse vs orElseGet.
28. Stateless vs stateful stream operations.
29. forEach vs forEachOrdered.
30. When is a loop clearer than a stream?

## Answer checkpoints
Explain API contract, expected complexity and data shape. For stream questions mention laziness and terminal execution. For concurrency collections explain snapshot/atomic semantics rather than saying “thread safe” generically.
