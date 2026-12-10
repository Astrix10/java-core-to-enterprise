# Collections Framework — Practical Lab

Source: [CollectionsDemo.java](src/com/astrix/collections/CollectionsDemo.java)

Compile and run from PowerShell:

    javac --release 21 -d out src/com/astrix/collections/CollectionsDemo.java
    java -cp out com.astrix.collections.CollectionsDemo

## Lab checklist
- Observe duplicate elimination in LinkedHashSet.
- Compare insertion order with sorted order.
- Use a Comparator chain rather than subtraction.
- Build a frequency map with merge.
- Use a PriorityQueue to inspect priority order.
- Remove through Iterator.remove.
- Compare an unmodifiable snapshot with a live view.

Modify the input data and explain which behaviours are API guarantees and which performance statements are implementation-dependent.
