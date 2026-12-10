# Advanced Core Java — Question Bank

Attempt first; write the governing rule and a short example before checking the [answers](answers-and-explanations.md).

## Beginner
1. Why is String immutable, and what does immutability enable?
2. What is the difference between == and equals for wrappers?
3. When should StringBuilder be preferred?
4. Distinguish checked exceptions, unchecked exceptions and errors.
5. What does try-with-resources guarantee?
6. What is an enum, and when is it preferable to constants?
7. What does a record generate for its components?
8. What is the purpose of annotation retention?
9. What is reflection?
10. Why is native Java deserialization dangerous for untrusted input?

## Intermediate
11. Explain String pooling and why reference equality must not be used for text.
12. What happens when a null wrapper is unboxed?
13. Explain generic invariance with List<String> and List<Object>.
14. Explain the PECS rule.
15. Distinguish ? extends T and ? super T.
16. What is type erasure?
17. What is heap pollution?
18. Compare static nested and non-static inner classes.
19. Why is a record only shallowly immutable?
20. What problem do sealed types solve?

## Advanced
21. Why can generic array creation be unsafe?
22. Why can overloads become ambiguous with null?
23. What are bridge methods?
24. Explain exception suppression in try-with-resources.
25. Why can reflective access fail when a class is present?
26. How should a library design checked exception contracts?
27. What compatibility concerns arise when evolving a serialized class?
28. Why is Optional usually more suitable as a return type?
29. How do switch expressions differ from traditional switch statements?
30. When is a sealed hierarchy better than an open interface?

## Output-based
31. Compare two separately constructed equal Strings using == and equals.
32. What happens when Integer value = null is unboxed into int?
33. Why can List<? extends Number> be read as Number but not safely accept an Integer?
34. What is the close order for two try-with-resources declarations?
35. What happens when both the try body and close method throw?

## Scenario-based
36. A generic API accepts List<Object> but callers need List<String>. How should its signature change?
37. A public record contains a mutable list. What is required for a stable value contract?
38. A system consumes serialized Java objects from an external queue. What should be reconsidered?
39. A framework scans classes for runtime metadata. What retention and module constraints matter?
40. A parser supports a finite set of message variants. Would a sealed type or open interface fit better?
