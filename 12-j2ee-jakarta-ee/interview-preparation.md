# Jakarta EE — Interview Preparation

## 60-second overview
Jakarta EE is a collection of enterprise Java specifications implemented by a compatible runtime. CDI manages injection and contextual lifecycle, JPA manages entity persistence through a persistence context, JTA coordinates transactions, and Jakarta Validation enforces object constraints. I choose bean scopes based on lifetime and concurrency, keep transactions short, and use database constraints and optimistic or pessimistic locking for persisted invariants. I also verify that the target server implements the platform APIs I use; Tomcat alone is only a Servlet/Pages container.

## High-value distinctions
- Java EE javax.* vs Jakarta EE jakarta.*.
- Servlet container vs full Jakarta EE runtime.
- CDI injection vs service locator.
- Request scope vs application scope.
- Entity states and persist vs merge.
- Persistence context vs database transaction.
- Flush vs commit.
- Optimistic versioning vs pessimistic row locks.
- Stateless vs stateful session beans.

## Answer pattern
Name the specification → describe the container responsibility → explain component scope/lifecycle → state transaction and persistence behaviour → confirm server compatibility.
