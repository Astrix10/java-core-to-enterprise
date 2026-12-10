# Java Collections Framework — Detailed Theory

## 1. The hierarchy
Iterable supports iteration. Collection is the root interface for groups of elements and branches into List, Set and Queue. Map is part of the framework but is not a subtype of Collection because it models key-value associations rather than a group of individual elements.

Interfaces define contracts; implementations provide storage and algorithms. Declare variables using the narrowest useful interface so implementations can change without changing callers.

## 2. List
A List is an ordered sequence that permits positional access. Lists generally permit duplicates and may permit null depending on implementation. ArrayList is a resizable array: indexed reads are constant-time, while insertion/removal in the middle shifts elements. Appending is amortized constant-time.

LinkedList is a doubly linked list and implements List and Deque. It supports end operations efficiently, but indexed access requires traversal. It is not automatically faster for insertion: locating the insertion point still costs time, and node allocation plus pointer chasing can hurt locality. For most general-purpose lists, start with ArrayList and measure before choosing LinkedList.

## 3. Set
A Set prevents duplicate elements according to its equality semantics. HashSet provides expected constant-time basic operations with well-distributed hashes and appropriate capacity. LinkedHashSet preserves insertion order. TreeSet maintains sorted order using natural ordering or a Comparator and provides logarithmic basic operations.

A comparator that returns zero for values that equals considers different can cause a TreeSet to treat them as one element. Keep ordering consistent with equals when expected Set semantics depend on ordinary equality.

## 4. Map
A Map associates unique keys with values. Replacing a value for an existing key does not add a second mapping. HashMap permits one null key and null values; Hashtable is legacy and generally should not be chosen for new code. LinkedHashMap maintains encounter order (or access order when configured). TreeMap sorts keys.

Map.of, Map.ofEntries and Map.copyOf create unmodifiable maps. They reject null keys and values. Unmodifiable means the returned map cannot be changed through that reference; it does not deep-copy mutable objects stored as values.

## 5. Queue and Deque
A Queue models elements awaiting processing. FIFO is common but not required: PriorityQueue orders by priority. Deque supports insertion and removal at both ends and can be used as a queue or stack. Prefer ArrayDeque over legacy Stack for ordinary stack behaviour; ArrayDeque does not permit null elements.

Queue methods come in pairs: add/remove/element throw on failure, while offer/poll/peek return a special value. Choose the contract that suits the call site.

## 6. Hashing and equality
Hash-based collections rely on the equals/hashCode contract. Equal objects must have equal hash codes. Unequal objects may collide. Equality-relevant fields should be stable while an object is used as a key or Set element; mutating them can make an entry effectively unreachable through ordinary lookup.

Choose good value equality for domain identifiers. Do not include mutable display fields or transient operational state without a clear reason.

## 7. Ordering
Comparable defines a type's natural order through compareTo. Comparator supplies an external ordering and can be composed with comparing, thenComparing and reversed. Avoid subtraction-based comparison because integer overflow can produce incorrect results; use Integer.compare or comparator factories.

## 8. Iteration and modification
Enhanced for loops use iteration for Iterable collections. An iterator may support remove() as the safe mutation operation during iteration. Structural modification outside the iterator may trigger ConcurrentModificationException for fail-fast implementations.

Fail-fast is best-effort bug detection, not a synchronization guarantee. It does not make a collection thread-safe. For concurrent access, choose a concurrent collection or protect all relevant access with a common lock.

## 9. Concurrency choices
Collections.synchronizedList wraps a collection with synchronized method access, but iteration still requires external synchronization on the wrapper. CopyOnWriteArrayList is useful for read-heavy workloads with infrequent writes; each write copies the backing array. ConcurrentHashMap supports concurrent access and atomic operations such as computeIfAbsent. Choose based on access pattern and consistency needs.

## 10. Selection checklist
- Need duplicates and index? List.
- Need uniqueness? Set.
- Need key-to-value lookup? Map.
- Need processing order or priority? Queue.
- Need operations at both ends? Deque.
- Need sorted order? Tree-based structure or explicit sorting.
- Need concurrent access? Use a concurrent type or synchronization with a clear ownership policy.
