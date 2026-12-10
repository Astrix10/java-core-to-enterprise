# Java Interview Method

## A reliable 4-step answer
1. **Define:** Give the precise meaning in one or two sentences.
2. **Mechanism:** Explain what Java/JVM/the API actually does.
3. **Example:** Give a small example or realistic use case.
4. **Trade-off:** Mention a limitation, edge case or alternative.

## Example: volatile vs synchronized
“volatile gives visibility and ordering for reads and writes of one variable, but it does not make compound operations atomic. synchronized protects a critical section with mutual exclusion and establishes a happens-before edge from unlock to a later lock of the same monitor. I use volatile for a simple status flag and a lock or atomic operation for read-modify-write state.”

## When asked a scenario
- Clarify the invariant and failure symptom.
- Identify ownership of state and resources.
- Trace the execution/transaction/request lifecycle.
- State the smallest correct fix.
- Add tests, metrics and rollback/operational safeguards.

## Speaking discipline
- Lead with the answer, not history.
- Avoid absolute claims where the specification permits implementation differences.
- Say “in HotSpot” when describing implementation details.
- State assumptions when the database, container or deployment runtime matters.
- If unsure, explain how you would verify instead of bluffing.

## Practice loop
Record a 60–90 second answer, listen for filler and missing mechanism, then retry with a compact example. For advanced questions, follow with one trade-off and one failure mode.
