# Core Java and OOP — Interview Questions

## Language and runtime
1. Explain JDK, JVM and Java platform.
2. Trace source compilation to class-file execution.
3. What makes Java platform-independent?
4. Explain class loading, linking and initialization.
5. What is the String pool?
6. Why is String immutable?
7. Distinguish == and equals.
8. Explain equals and hashCode contract.
9. What are wrapper classes and boxing?
10. What happens when null is unboxed?
11. Compare final, finally and finalize.
12. Explain checked vs unchecked exceptions.
13. How does try-with-resources work?
14. What are records and when are they suitable?
15. What are sealed classes and interfaces?
16. Explain enum initialization and use cases.
17. What is reflection and what are its limits?
18. Explain annotations and retention policies.
19. What is type erasure?
20. Why are generic collections invariant?

## OOP and design
21. Explain encapsulation with an invariant.
22. Compare abstraction and encapsulation.
23. Explain inheritance vs composition.
24. Overloading vs overriding.
25. Dynamic dispatch and runtime polymorphism.
26. What is the Liskov Substitution Principle?
27. What is dependency inversion?
28. Why prefer immutable value objects?
29. What makes a class thread-safe?
30. How do you design an extensible but controlled type hierarchy?

## Answer checkpoints
- Mention the language/API guarantee before an implementation detail.
- Use equals for value equality; do not rely on String or wrapper reference identity.
- Explain record shallow immutability.
- Explain why constructors/factories enforce valid state.
- Give a counterexample when describing inheritance or polymorphism.
