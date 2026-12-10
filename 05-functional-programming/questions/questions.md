# Functional Java — Question Bank

Attempt these before checking the [answers and explanations](answers-and-explanations.md).

## Beginner
1. What is a functional interface?
2. Why does @FunctionalInterface help?
3. What is a lambda expression?
4. What is a method reference?
5. Name four common functional interfaces from java.util.function.
6. What does effectively final mean?
7. What is a Stream?
8. Distinguish intermediate and terminal stream operations.
9. What is Optional intended to represent?
10. What is the difference between LocalDate and Instant?

## Intermediate
11. Why can a Stream not be reused after a terminal operation?
12. Explain stream laziness.
13. Distinguish map and flatMap.
14. Compare reduce and collect.
15. What does groupingBy produce?
16. What is the difference between orElse and orElseGet?
17. Why should stream behavioural parameters be non-interfering?
18. What is a primitive stream?
19. How does Predicate composition work?
20. When is a method reference clearer than a lambda?

## Advanced
21. What does associativity mean for parallel reduction?
22. Why is subtraction a poor parallel reduction operator?
23. What is a stateful intermediate operation?
24. Explain short-circuiting stream operations.
25. What role does Spliterator play?
26. What does Collector define?
27. Why can parallel streams contend with unrelated work?
28. Why should blocking I/O generally be avoided in common-pool parallel streams?
29. How does encounter order affect forEach and forEachOrdered?
30. When should a loop be preferred over a Stream?

## Output-based
31. Does a filter execute when a stream pipeline is only constructed?
32. How many times can a stream instance be used after collect?
33. What value does Optional.orElse return for a present value?
34. Does toList preserve encounter order for an ordered stream?
35. Does map change the source collection?

## Scenario-based
36. A pipeline appends results to a shared ArrayList inside parallel forEach. What is wrong?
37. A fallback factory is expensive. Which Optional method should be used?
38. A pipeline groups transactions by currency and sums amounts. Which collector composition fits?
39. A calculation is non-associative. What is the risk of parallel reduce?
40. A pipeline has several side effects and nested lambdas. How could it be simplified?
