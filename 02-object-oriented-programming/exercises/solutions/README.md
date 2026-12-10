# OOP Exercise — Solution Guidance

1. Keep fields private, validate constructor input and expose narrow operations that validate changes.
2. Use a record or final class when value semantics fit. Records are shallowly immutable; mutable components need defensive copies.
3. Overloading differs by parameter list and is resolved at compile time. Overriding replaces an inherited eligible instance method and is dynamically dispatched.
4. Explain lifecycle ownership. A Book can exist outside one Library, which usually argues against strong composition.
5. Define a PaymentMethod contract and move each algorithm to an implementation; keep checkout orchestration independent.
6. Base equals and hashCode on the same stable logical identity components. Never mutate those components while used as a hash key.
7. Separate invoice calculation from notification delivery and coordinate them through an application service.
8. Do not call overridable methods from constructors. Pass required values into construction or initialize after construction completes.
9. Depend on a small interface and inject the chosen implementation at a composition boundary.
10. Check every inherited operation: a subtype must preserve the parent's valid input domain and postconditions. Prefer composition when it cannot.
