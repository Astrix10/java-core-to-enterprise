# Collections Framework — Interview Preparation

## 60-second overview
I choose a collection based on its contract and workload. List models an ordered sequence, Set models uniqueness, Map models key-value lookup, and Queue/Deque model processing order and end operations. ArrayList is my default indexed list; HashMap is my default general lookup map; TreeMap/TreeSet are for sorted operations. Hash collections rely on stable equals/hashCode, and fail-fast iterators are only bug detection—not thread safety.

## High-value comparisons
- ArrayList vs LinkedList: array locality and indexed reads versus node-based traversal; LinkedList is not automatically faster for insertion.
- HashMap vs TreeMap: expected constant-time lookup under good hashing versus sorted keys and logarithmic operations.
- HashSet vs TreeSet: hash equality versus comparator-based ordering equivalence.
- synchronized wrappers vs concurrent collections: external locking discipline versus concurrency-oriented contracts.
- CopyOnWriteArrayList vs ArrayList: snapshot iteration and expensive writes versus ordinary mutable storage.

## Interview answer pattern
Start with the interface contract, name a suitable implementation, explain operational complexity, then state a trade-off or caveat. For internals questions, distinguish the Java API contract from OpenJDK details.
