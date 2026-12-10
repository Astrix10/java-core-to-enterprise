# Advanced Core Java — Answers and Explanations

1. A String cannot change after creation. Operations return new values, enabling safe sharing, stable hashes and pooling.
2. == compares references; equals compares wrapper values. Caching makes reference identity misleading.
3. Use a builder for repeated appends, especially in loops. Compilers optimize many simple concatenations, so measure before replacing readable expressions.
4. Checked exceptions are declared and must be caught or propagated; unchecked exceptions are RuntimeException subclasses; Error signals serious conditions applications generally should not recover from.
5. It closes AutoCloseable resources deterministically, in reverse declaration order, including exceptional exits.
6. An enum is a nominal type with a fixed set of instances and can carry behaviour and data. It avoids invalid arbitrary values.
7. A record gets component fields, accessors, a canonical constructor (unless provided), and value-based equals/hashCode/toString.
8. SOURCE annotations are discarded by compilation, CLASS annotations are stored in class files but not required at runtime, and RUNTIME annotations are available through reflection.
9. Reflection inspects runtime type metadata and can access members subject to Java access and module rules.
10. Deserialization can construct unexpected object graphs and expose gadget chains or resource exhaustion. Do not deserialize untrusted native object streams.
11. Literals are interned and explicit interning can canonicalize strings, but equal content does not imply identical references. Always compare text with equals.
12. Unboxing null throws NullPointerException. Validate nullable wrappers or use primitives where null is not meaningful.
13. Generic types are invariant: List<String> cannot be used as List<Object>, because a caller could add a non-String element.
14. Producer Extends, Consumer Super: use extends for values you read as T, super for values you write as T.
15. An extends wildcard provides a safe read view but prevents inserting a concrete T. A super wildcard accepts T values but reads are only safely Object.
16. Erasure removes most generic type arguments from runtime class/method signatures and inserts casts where required.
17. Heap pollution occurs when a parameterized variable refers to a value that violates its type promise, often via raw types, unchecked casts or unsafe varargs.
18. A static nested class has no enclosing-instance reference. A non-static inner class is tied to an enclosing instance and can access its members.
19. A record's component reference is final, but the referenced object may be mutable. Copy mutable inputs and avoid exposing mutable internals if value semantics require it.
20. Sealed types express a deliberately restricted set of direct subtypes and support exhaustive reasoning over known alternatives.
21. Arrays are reified and covariant, while generic arguments are erased and invariant. Generic array creation could permit a store the runtime cannot type-check.
22. Overload resolution may find multiple unrelated reference parameter types applicable to null, making the invocation ambiguous.
23. Erasure can make an overriding generic method's erased signature differ from the inherited method signature. A bridge method preserves dispatch after erasure.
24. Resources close in reverse order. If the body throws, that exception stays primary and close failures become suppressed exceptions.
25. Strong encapsulation can prevent deep reflection into a package its module has not opened. Classpath presence does not grant reflective access.
26. Declare checked exceptions only when callers can reasonably recover or respond. Preserve causes and avoid wrapping every failure generically.
27. Field changes, class hierarchy changes and custom serialization logic can affect stream compatibility. serialVersionUID alone is not a robust schema.
28. Optional models a possibly absent return value. Fields and parameters can introduce awkward nested optionality; use a clear domain type for richer input states.
29. A switch expression produces a value, uses arrow rules and must be complete for its type domain. A traditional switch is primarily a statement and may fall through.
30. Use sealed types when variants are intentionally controlled and finite. Use an open interface when external implementations are expected.
31. == is false for separately constructed Strings; equals is true when contents match.
32. Unboxing attempts primitive conversion and throws NullPointerException.
33. The exact subtype is unknown; adding an Integer could violate a List<Double> passed through that reference.
34. The second declared resource closes first, then the first resource.
35. The body exception is primary. Close exceptions are recorded as suppressed and can be inspected with getSuppressed().
36. Accept List<? extends Object> or, preferably, the narrowest useful producer bound.
37. Copy the list on construction and do not expose its mutable backing list; List.copyOf is a common shallow snapshot.
38. Replace untrusted native deserialization with a schema-based format, strict parsing and validation. Isolate any unavoidable legacy boundary and apply filters.
39. Use RUNTIME retention for reflection-based discovery; account for module readability, exports and opens.
40. Use a sealed hierarchy when variants are controlled and finite, enabling exhaustive switch handling. Use an open interface when external producers must add variants.
