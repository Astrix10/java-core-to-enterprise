# Internal Working — Jakarta EE Containers

## Dependency injection lifecycle
The container discovers bean definitions, resolves injection points by type and qualifiers, creates contextual instances and applies lifecycle callbacks. Contextual proxies can route calls to the instance associated with the active context. Scope determines instance lifetime and contextual identity.

## Persistence context
An EntityManager interacts with a persistence context that tracks managed entity instances. Changes to managed state are detected and synchronized with the database during flush/transaction completion. The persistence context provides a first-level identity map for entities within its scope. Flush is not the same as commit: SQL may be sent before the surrounding transaction is committed.

## Transactions
The transaction manager coordinates begin/join/commit/rollback semantics across enlisted resources. A container-managed component joins the transaction context according to its transaction attribute/annotation. A failed operation may mark the transaction rollback-only; later commit then results in rollback rather than partial success.

## EJB concurrency and lifecycle
Stateless instances may be pooled; they do not represent one user session. Stateful instances retain conversational state and may be passivated/activated by the container. Message-driven components are invoked by container-managed messaging infrastructure. Do not assume a fixed instance count or thread affinity.

## Validation integration
The validation provider evaluates declared constraints and cascades through @Valid. The application controls when to validate and how to translate violations. Validation metadata does not enforce database-level uniqueness or prevent races; use database constraints for persisted invariants.

## Container vs library
Jakarta APIs define contracts. The compatible runtime supplies implementations and manages lifecycle. A Servlet container by itself does not implement the full Jakarta EE platform.
