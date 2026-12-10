# Collections Framework — Question Bank

Attempt these before consulting [answers and explanations](answers-and-explanations.md).

## Beginner
1. What is the difference between Iterable and Collection?
2. Why is Map not a subtype of Collection?
3. When would you choose ArrayList?
4. What does a Set guarantee?
5. How does LinkedHashSet differ from HashSet?
6. What does TreeSet use to order elements?
7. What is the purpose of Queue and Deque?
8. What is the difference between poll and remove?
9. What does Map.put return?
10. What do List.of and Map.of create?

## Intermediate
11. Explain the equals/hashCode contract for hash collections.
12. Why should a map key be immutable?
13. Explain HashMap collision handling conceptually.
14. What causes a HashMap resize?
15. Compare ArrayList and LinkedList for indexed reads and middle insertions.
16. Explain Comparable versus Comparator.
17. Why should a comparator avoid subtraction?
18. What is a fail-fast iterator?
19. How should an element be removed while iterating?
20. Why is PriorityQueue iteration not necessarily sorted?

## Advanced
21. What is the difference between an unmodifiable view and an unmodifiable snapshot?
22. Why does a TreeSet comparator ideally remain consistent with equals?
23. Explain HashMap tree bins without presenting thresholds as API guarantees.
24. What does CopyOnWriteArrayList iterator snapshot behaviour mean?
25. Why does synchronizedList still require external synchronization during iteration?
26. How does ConcurrentHashMap differ from Hashtable?
27. Why is computeIfAbsent useful and what should its mapping function avoid?
28. Explain the time/space trade-off of LinkedHashMap access order.
29. How do load factor and capacity relate?
30. Why is ConcurrentModificationException not a thread-safety mechanism?

## Output-based
31. What is the size of a list initialized with three elements including a duplicate?
32. How many elements remain after adding repeated equal values to a HashSet?
33. In what order does a TreeSet iterate strings by natural ordering?
34. What does a PriorityQueue.poll return first with natural integer ordering?
35. Does List.copyOf reflect later changes to the source list?

## Scenario-based
36. A cache needs predictable insertion-order iteration. Which map is a starting point?
37. A leaderboard needs sorted ranking by score and then name. How would you define the ordering?
38. A collection is read constantly and very rarely modified. Which concurrent list might fit?
39. A key object changes a field used by hashCode after insertion. Explain the risk.
40. A method returns its internal mutable list. How can it preserve encapsulation?
