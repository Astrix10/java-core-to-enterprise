# Java Collections Framework

**Baseline:** Java 21 LTS. **Prerequisites:** Chapters 1–3.

The Collections Framework provides standard interfaces and implementations for storing, retrieving, ordering and processing groups of objects.

## Learning outcomes
- Navigate Collection and distinguish it from Map.
- Choose List, Set, Queue, Deque and Map implementations based on behaviour and complexity.
- Explain hashing, collisions, resizing, tree bins and equality contracts.
- Select iteration and mutation strategies safely.
- Use comparators, immutable factories and concurrent collections appropriately.

## Study sequence
1. Read [detailed theory](theory.md) and [implementation behaviour](internal-working.md).
2. Trace [collection flows](diagrams/flow-diagrams.md).
3. Run the [collections lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then inspect [answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview answers](interview-preparation.md).

## Decision guide
| Requirement | Starting point |
|---|---|
| Indexed sequence, frequent reads | ArrayList |
| Frequent operations at both ends | ArrayDeque |
| Uniqueness without ordering | HashSet |
| Uniqueness with sorted iteration | TreeSet |
| Key-value lookup | HashMap |
| Sorted key-value lookup | TreeMap |
| FIFO or priority processing | ArrayDeque or PriorityQueue |

Complexity depends on implementation, data distribution and operation. Treat average-case and worst-case claims separately.

## Completion checklist
- [ ] Choose a collection based on contract, not habit.
- [ ] Explain equals/hashCode and their impact on hash collections.
- [ ] Explain HashMap collisions and resize conceptually.
- [ ] Distinguish fail-fast behaviour from thread safety.
- [ ] Use Comparator and Comparable correctly.
- [ ] Select immutable or concurrent collections deliberately.

## Interactive lab

[Interactive Collections Playground](simulations/collections-playground.html) — use this browser-based simulation alongside the theory and practical Java examples.
