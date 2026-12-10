# Advanced Core Java — Interview Preparation

## 60-second summary
Advanced Core Java is about using language features safely at their boundaries: immutable values, precise exception contracts, type-safe generics and appropriate runtime metadata. I use StringBuilder for repeated local composition, understand wrapper unboxing and null behaviour, apply PECS to generic APIs, and use records or sealed types when the domain semantics fit. I treat reflection as a controlled runtime mechanism and avoid native Java deserialization for untrusted data.

## Frequently tested distinctions
- == compares references; equals compares content.
- StringBuilder is mutable and unsynchronized; StringBuffer synchronizes individual methods.
- Checked exceptions express declared recoverable conditions; unchecked exceptions commonly express programming or contract violations.
- List<String> is not a subtype of List<Object>.
- ? extends T is a producer view; ? super T is a consumer view.
- Records are shallowly immutable; sealed types restrict direct subtypes.
- Reflection is subject to module access rules; serialization is a security boundary.

## Answer structure
State the rule, explain why it exists, give a compact example, then mention one edge case. For implementation questions, explain both the API contract and runtime guarantee; label HotSpot-specific details as implementation details.

## Follow-up prompts
1. What does type erasure mean for overloads and runtime checks?
2. Why does unboxing null fail?
3. Why should records defensively copy a mutable list?
4. How are suppressed exceptions different from the primary exception?
5. When would you choose an enum, sealed interface or open interface?
