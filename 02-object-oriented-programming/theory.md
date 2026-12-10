# Object-Oriented Programming in Java

## 1. The object model
A class declares fields, constructors, methods and nested types. An object is a runtime instance. A reference variable stores a reference value, not the object itself. Multiple references may point to the same object, creating aliasing.

Separate three ideas:
- **Identity:** which particular object this is.
- **State:** the values represented by its fields.
- **Behaviour:** the operations and rules it exposes.

Two different objects can be value-equal while having different identities.

## 2. Encapsulation and invariants
Encapsulation is control over state transitions, not merely private fields. A BankAccount should not expose a public balance setter that lets any caller create an invalid balance. Prefer deposit and withdraw methods that validate each transition.

Use the narrowest visibility that supports the contract: private for implementation state, package-private for package collaboration, protected only for intentional subclass extension points, and public for supported API. Do not leak mutable internal collections. A defensive copy and an unmodifiable view have different semantics: a view still reflects changes made through the backing collection.

## 3. Constructors and initialization
A constructor initializes a new instance, has no return type and is not inherited. If no constructor is declared, the compiler may provide a no-argument default constructor. Declaring any constructor prevents that implicit default from being supplied.

A constructor's first statement may delegate with this(...) or invoke a superclass constructor with super(...). If neither is written, an implicit super() is inserted where legal.

Superclass initialization precedes subclass initialization. Avoid calling overridable methods from constructors: dispatch can reach subclass code before the subclass's field initializers have executed.

## 4. Inheritance and polymorphism
Inheritance expresses an is-a relationship. A subclass inherits accessible members and may override eligible instance methods; it does not inherit constructors.

Overloading is resolved using compile-time types and parameter signatures. Overriding is dynamically dispatched for eligible instance-method calls. Static methods are hidden, not overridden. Private methods are not overridden in the polymorphic sense. Final methods cannot be overridden.

A reference's declared type controls which members are available at compile time. The runtime object's class selects the override. Fields are not polymorphic: field access is resolved using the reference's compile-time type.

## 5. Interfaces and abstract classes
An interface defines a capability or contract that unrelated classes can implement. It can declare abstract, default, static and private methods, but no per-instance state. An abstract class can hold state, constructors and shared implementation while preventing direct instantiation.

A class can extend one class but implement multiple interfaces. Prefer small, cohesive interfaces over broad interfaces that force clients to depend on irrelevant methods.

## 6. Association, aggregation and composition
- **Association:** objects know about or collaborate with one another.
- **Aggregation:** a whole refers to parts that can conceptually exist independently.
- **Composition:** a whole has stronger ownership of the part's lifecycle or invariant.

These are design semantics, not Java keywords. Java references do not enforce ownership. Composition often gives more flexibility than inheritance because behaviour can be delegated to replaceable collaborators.

## 7. Object contracts
equals should be reflexive, symmetric, transitive and consistent, and return false for null. If two objects are equal, their hashCode values must be equal. Unequal objects may share a hash code.

Use stable state for equality. Mutating equality-relevant fields while an object is a HashMap key can break lookup. toString should aid diagnostics without exposing secrets. Records can provide value-oriented equality for data carriers, but record immutability is shallow when components reference mutable objects.

## 8. SOLID as design heuristics
- **Single Responsibility:** one cohesive reason to change.
- **Open/Closed:** extend through stable contracts instead of repeatedly editing fragile conditionals.
- **Liskov Substitution:** subtypes preserve behavioural promises of the parent.
- **Interface Segregation:** clients should not depend on methods they do not use.
- **Dependency Inversion:** high-level policy should not depend tightly on low-level construction details.

SOLID is a set of heuristics, not a requirement to add an interface or layer for every class.

## 9. Design workflow
Identify domain invariants, assign behaviour to the object that owns the state, prefer immutable values when mutation is unnecessary, define small collaboration contracts, and test public behaviour including invalid transitions.
