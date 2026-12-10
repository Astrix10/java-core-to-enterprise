# Java Interview Evaluation Rubric

Score every response from 0 to 4 in each dimension.

| Dimension | 0 | 2 | 4 |
|---|---|---|---|
| Correctness | Incorrect | Mostly right, key gaps | Precise and technically sound |
| Mechanism | No explanation | Partial mechanism | Explains lifecycle/runtime/API contract |
| Example | None | Generic | Concrete and relevant Java example |
| Edge cases | Missed | One caveat | Identifies failure mode and trade-off |
| Communication | Unclear | Understandable | Direct, structured and concise |

## Interpretation
- 0–7: revisit fundamentals and rebuild the explanation.
- 8–13: partial understanding; practise examples and edge cases.
- 14–17: interview-ready on the topic with a few gaps.
- 18–20: strong explanation; test deeper follow-ups.

## Red flags
- Claiming volatile makes increment atomic.
- Saying HashMap is always O(1) without assumptions.
- Treating fail-fast as thread safety.
- Assuming TCP preserves messages.
- Saying a client timeout means a server transaction rolled back.
- Exposing database entities directly as API contracts.
- Calling System.gc to solve an unexplained memory issue.
- Saying Tomcat is a complete Jakarta EE server.
- Relying on frontend validation for authorization.
- Describing HotSpot implementation choices as JVM guarantees.

## Self-review template
Topic:
Question:
Score by dimension:
What I explained correctly:
What I missed:
One concrete example:
One edge case:
Revised 60-second answer:
