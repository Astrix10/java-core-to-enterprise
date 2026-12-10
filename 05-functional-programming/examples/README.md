# Functional Java — Practical Lab

Source: [FunctionalDemo.java](src/com/astrix/functional/FunctionalDemo.java)

Compile and run from PowerShell:

    javac --release 21 -d out src/com/astrix/functional/FunctionalDemo.java
    java -cp out com.astrix.functional.FunctionalDemo

## What to inspect
- Predicate composition for reusable filtering.
- A lazy stream pipeline triggered by a terminal operation.
- Grouping and downstream averaging collectors.
- Optional mapping and lazy fallback.
- A pure reduction over numeric input.
- Instant and LocalDate used for distinct temporal concepts.

## Experiments
- Add a filter before and after map and compare readability.
- Replace orElseGet with orElse and add a visible side effect to the fallback factory.
- Try a non-associative reduction and explain why it is unsuitable for parallel execution.
- Replace the stream with a loop and compare clarity.
