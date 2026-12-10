# OOP Exercises

Attempt each design before reading the [solution guidance](solutions/README.md).

## Beginner
1. Create an Employee class with validated id, name and salary. Prevent negative salary.
2. Create an immutable Address value type. Decide whether defensive copying is required.
3. Demonstrate overloading and overriding in separate examples.

## Intermediate
4. Model a Library and Book relationship. Decide whether it is association, aggregation or composition and justify lifecycle ownership.
5. Replace a long payment-type conditional with polymorphic implementations.
6. Implement equals and hashCode for a value identifier and test the contract.
7. Refactor a class that calculates invoices and sends email.

## Advanced
8. Review a subclass that overrides a method called from the superclass constructor. Explain and refactor the unsafe state.
9. Design a notification policy that supports new channels without changing the orchestration service.
10. Evaluate a proposed inheritance hierarchy using Liskov substitution.

## Acceptance criteria
- No mutable public state.
- Invalid transitions are rejected at the domain boundary.
- Public contracts are cohesive.
- Tests assert externally visible behaviour, not private field layout.
