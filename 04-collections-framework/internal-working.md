# Internal Working — Collections Framework

## ArrayList
ArrayList stores references in a backing array. When capacity is insufficient, it allocates a larger array and copies existing references. The growth policy is an implementation detail, so depend on amortized append complexity rather than an exact growth factor. Pre-size when a reliable element count is known.

## HashMap
HashMap spreads hash bits and maps a key's hash to a bucket index in a power-of-two table. Each bucket can contain multiple nodes. Lookup compares hash information and then uses key equality. Collisions are normal; a collision does not mean two keys are equal.

When the table crosses its threshold (capacity multiplied by load factor), it resizes. In modern OpenJDK implementations, heavily populated bins can become balanced tree bins when implementation thresholds and capacity conditions are met. These thresholds are implementation details, not Map API guarantees. Tree bins improve collision handling but do not make poor hash functions desirable.

A key whose hash/equality state changes after insertion may be stored in a bucket chosen from its old hash and searched using its new hash. Immutable keys are safest.

## LinkedHashMap and TreeMap
LinkedHashMap maintains additional links that preserve encounter order or access order. TreeMap is a balanced search tree ordered by natural comparison or a Comparator; basic operations are logarithmic.

## Fail-fast iterators
Many general-purpose collection iterators capture a structural modification count and compare it during iteration. A mismatch may trigger ConcurrentModificationException. This is best-effort detection and is not a memory-visibility or thread-safety mechanism.

## Copy-on-write collections
CopyOnWriteArrayList publishes a fresh backing array for each mutation. Iterators observe a snapshot of the array at iterator creation and do not see later writes. This suits workloads where iteration greatly outnumbers mutation.

## Complexity caution
Big-O summaries assume a specific operation and workload. Include lookup cost, traversal, resize, allocation, cache locality and contention in real design decisions. The API contract does not guarantee every internal detail described for OpenJDK.
