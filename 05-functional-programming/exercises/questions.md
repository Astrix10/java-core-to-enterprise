# Functional Java — Exercises

## Beginner
1. Write a Predicate that validates an email-like identifier and compose it with a predicate for an active user.
2. Convert imperative list filtering and mapping into a stream pipeline.
3. Use Optional to safely traverse a nested value without chained null checks.
4. Use LocalDate and Period to calculate age on a supplied reference date.

## Intermediate
5. Group orders by status and produce counts and total amounts using downstream collectors.
6. Build a word-frequency map with groupingBy and counting.
7. Flatten a List<List<String>> with flatMap and remove blank values.
8. Implement a pure transformation Function and compose two transformations with andThen.
9. Compare orElse and orElseGet using an instrumented fallback supplier.

## Advanced
10. Build a parallel-safe custom Collector and explain its supplier, accumulator, combiner and finisher.
11. Demonstrate why a subtraction reduction is not suitable for arbitrary parallel execution.
12. Refactor a stateful parallel pipeline into a correct collector-based solution.
13. Compare ordered and unordered processing while preserving correctness requirements.
14. Use JMH to compare a loop, sequential stream and parallel stream on a realistic dataset.

## Acceptance criteria
- Keep behavioural parameters stateless and non-interfering.
- Use the right terminal operation.
- Avoid floating-point arithmetic for currency.
- Explain whether encounter order is required.
