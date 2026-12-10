# OOP Answers and Explanations

1. A class defines a type; an object is a runtime instance; a reference is a value used to reach that instance. Multiple references can alias one object.
2. Methods can still permit invalid transitions. Encapsulation means the class owns and enforces its invariants.
3. Constructors are not inherited. A default no-argument constructor may be supplied only when the class declares no constructor.
4. Overloading is selected at compile time by signatures. Overriding is runtime dispatch for eligible instance methods.
5. Interfaces model capabilities and support multiple implementation inheritance. Abstract classes can hold instance state and constructors; a class has one direct superclass.
6. Superclass initialization precedes subclass initialization. Each class's instance initializers run before that class's constructor body.
7. Field access is resolved from the compile-time type of the reference; method dispatch is a separate runtime mechanism.
8. Use composition when behaviour should be replaceable, lifecycle ownership differs, or the subtype cannot honour the parent's contract.
9. equals must be reflexive, symmetric, transitive, consistent and false for null. Equal objects must have equal hash codes.
10. Association is collaboration; aggregation is a weak whole-part relationship; composition implies stronger lifecycle ownership. None is a Java keyword.
11. The receiver is already a subclass object, but subclass initializers may not have run. An override can observe default or incomplete state.
12. A subtype must preserve behavioural promises clients rely on. Rejecting valid parent inputs or violating postconditions breaks substitution.
13. A changed hash may select a different bucket on lookup than the one where the entry was stored.
14. Dependency inversion is a design principle; dependency injection is one technique for supplying a concrete dependency.
15. Sealed types suit a deliberately closed domain where known alternatives can be handled exhaustively.
16. The runtime receiver class selects the override when the method is eligible.
17. Fields are selected from the reference's declared type; hidden child fields do not replace parent fields.
18. Trace superclass field/instance initializers, superclass constructor, then subclass initializers and constructor.
19. Records generate equals/hashCode from component values; equal component values generally mean equal record values.
20. Static methods are hidden, not overridden; selection is based on the qualifying compile-time type.
21. Liskov substitution is at risk because the subtype weakens the accepted input contract.
22. Introduce a payment contract and implementations, then select at a configuration or composition boundary.
23. Return a defensive copy or a clearly documented unmodifiable view; do not leak write access to internal state.
24. Avoid virtual calls during construction. Pass required values or invoke explicit initialization after construction completes.
25. The type may have multiple unrelated reasons to change, indicating low cohesion and a Single Responsibility concern.
