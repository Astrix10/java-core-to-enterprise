# Advanced Core Java

**Baseline:** Java 21 LTS. **Prerequisites:** Chapters 1–2.

This chapter covers language and platform features that make Java programs safer, more expressive and easier to evolve.

## Learning outcomes
- Explain String immutability, pooling, concatenation and the roles of StringBuilder and StringBuffer.
- Design exception contracts and use try-with-resources correctly.
- Apply generic bounds, wildcards and PECS without unsafe casts.
- Choose records, enums, nested classes and sealed hierarchies.
- Explain annotations, reflection, serialization risks and modern Java features.

## Study sequence
1. Read [theory](theory.md), then trace [runtime behaviour](internal-working.md).
2. Review [concept maps](diagrams/flow-diagrams.md).
3. Compile and run the [advanced Core Java lab](examples/README.md).
4. Attempt the [question bank](questions/questions.md) before the [explained answers](questions/answers-and-explanations.md).
5. Complete the [exercises](exercises/questions.md), then review [solution guidance](exercises/solutions/README.md).
6. Practise the [interview explanations](interview-preparation.md).

## Compatibility and safety
Examples target Java 21 and use only the JDK. Preview features are not used. Native Java deserialization is discussed for legacy understanding, not recommended for untrusted data. Reflection may be restricted by module boundaries.

## Completion checklist
- [ ] Explain the String pool without confusing identity and content equality.
- [ ] Distinguish checked, unchecked and error conditions.
- [ ] Apply upper- and lower-bounded wildcards correctly.
- [ ] Explain type erasure and heap pollution.
- [ ] Choose records, enums and sealed types appropriately.
- [ ] Explain reflection and serialization trade-offs.
