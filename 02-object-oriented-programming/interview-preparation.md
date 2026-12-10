# Interview Preparation — OOP

## 45-second overview
Java OOP models a domain through objects that combine state and behaviour. I use encapsulation to protect invariants, abstraction to define stable contracts, and polymorphism to vary behaviour behind those contracts. I use inheritance only when a subtype can preserve the parent's behavioural promises; otherwise, composition is usually more flexible. I keep equality and hashing consistent and use SOLID as practical design heuristics.

## High-value speaking points
- Private fields are insufficient if public methods allow invalid transitions.
- Constructors establish invariants and should not call overridable methods.
- Overloading is compile-time selection; overriding uses runtime dispatch.
- Fields and static methods are not dynamically overridden.
- Interfaces model roles; abstract classes can share state and implementation.
- Composition makes delegation and lifecycle boundaries explicit.
- SOLID helps identify coupling, but does not demand an abstraction for every class.

## Follow-ups to practise
1. Explain an inheritance design that violates substitutability.
2. Design a payment strategy with two implementations.
3. Explain why a record is only shallowly immutable.
4. Explain equals/hashCode using a HashSet example.
5. Describe constructor and initialization order.

## Answer pattern
Define the concept → explain the contract → give a Java example → name a common failure mode.
