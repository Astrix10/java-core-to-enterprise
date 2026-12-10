# Advanced Core Java — Practical Lab

Source: [AdvancedCoreDemo.java](src/com/astrix/advanced/AdvancedCoreDemo.java)

Compile and run from PowerShell:

    javac --release 21 -d out src/com/astrix/advanced/AdvancedCoreDemo.java
    java -cp out com.astrix.advanced.AdvancedCoreDemo

## What to inspect
1. String content equality differs from reference identity.
2. Generic methods preserve caller type information at compile time.
3. Upper- and lower-bounded wildcards support safe producer/consumer APIs.
4. A record validates its value in the canonical constructor.
5. Try-with-resources closes an AutoCloseable object.
6. A sealed interface makes the set of direct implementations explicit.

## Experiments
- Change the generic helper to accept List<Object> and observe why it cannot accept List<String>.
- Change a record component to a mutable list and explain why record immutability is shallow.
- Add a checked exception to a method and decide which caller should handle it.
- Use javap -c -p to inspect the compiled class. Do not assume a particular concatenation instruction sequence.
