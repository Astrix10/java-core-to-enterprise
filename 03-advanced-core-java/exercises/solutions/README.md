# Advanced Core Java — Solution Guidance

1. Decide whether null is rejected, treated as empty, or represented explicitly; do not let null behaviour emerge accidentally.
2. Put transition validation in the enum or a domain object that owns current state. Keep the allowed transition graph explicit.
3. A checked exception should communicate an actionable recovery path. Use a constructor accepting both message and cause.
4. Use a record canonical constructor to validate and normalize components. Copy mutable component state when required.
5. Define a type parameter with the narrowest useful bound. Avoid returning null when Optional or an explicit result type is clearer.
6. Use PECS: source is List<? extends T>, destination is List<? super T>.
7. The try body exception remains primary; close failures are suppressed. Preserve both when reporting the failure.
8. Use RUNTIME retention and appropriate targets. Reflection must respect module access.
9. Use pattern matching over sealed variants and cover all permitted subtypes.
10. Replace raw collections with parameterized collections at the boundary. Localize and document any unavoidable unchecked conversion.
11. Copy on input and avoid leaking mutable internal references. A shallow copy does not clone mutable elements.
12. Prefer explicit schema formats for new systems. Treat legacy deserialization as a constrained migration boundary with filters.
13. Erasure is visible in method descriptors; bridge methods may preserve generic overriding relationships.
14. Use multiple warmups and forks with a proper harness such as JMH before drawing performance conclusions.
