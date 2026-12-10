# Multithreading and Concurrency — Practical Lab

Source: [ConcurrencyDemo.java](src/com/astrix/concurrency/ConcurrencyDemo.java)

Compile and run from PowerShell:

    javac --release 21 -d out src/com/astrix/concurrency/ConcurrencyDemo.java
    java -cp out com.astrix.concurrency.ConcurrencyDemo

## Experiments
1. Change the fixed-pool size and observe task completion order (do not assume order).
2. Remove the atomic increment and explain the race condition if the field is shared and mutable.
3. Add an explicit executor to the CompletableFuture chain.
4. Replace the virtual-thread executor with a fixed platform-thread pool and compare the programming model.
5. Add cancellation and restore interruption correctly.

Output order of independently scheduled tasks may vary. Assert results and invariants, not incidental scheduling.
