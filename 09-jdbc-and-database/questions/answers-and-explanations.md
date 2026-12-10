# JDBC — Answers and Explanations

1. JDBC is Java's standard API for relational database access.
2. The driver implements database-specific communication behind JDBC interfaces.
3. Connection represents a database session and owns transaction state.
4. Statement executes SQL text; PreparedStatement binds parameter values separately and is the default for dynamic values.
5. ResultSet is a cursor over query results, initially before the first row.
6. Closing releases database/network resources and returns pooled connections to the pool.
7. Each statement is generally its own transaction when auto-commit is enabled.
8. DataSource is a connection-factory abstraction commonly used with pooling and managed environments.
9. The affected-row count for INSERT, UPDATE or DELETE statements.
10. Parameter binding prevents values from being interpreted as SQL syntax and avoids injection through those values.
11. Application -> JDBC API -> driver -> database protocol -> database engine.
12. DriverManager is a simple connection entry point; DataSource supports configured, pooled and managed acquisition.
13. It closes ResultSet, Statement and Connection deterministically, including exceptional exits.
14. Commit makes a successful transaction durable according to database guarantees; rollback discards its uncommitted changes.
15. Atomicity, Consistency, Isolation and Durability.
16. They define visibility/concurrency guarantees, but exact semantics and supported levels vary by database.
17. It locks selected rows for update in databases that support this syntax, coordinating concurrent writers.
18. It reuses physical database connections and bounds concurrent sessions.
19. It groups repeated updates to reduce client/server round trips.
20. Create the PreparedStatement with RETURN_GENERATED_KEYS, execute, then read getGeneratedKeys when supported.
21. Requests may not close connections, transactions may run too long, pool size may be too small, or the database may be slow.
22. A logical connection is the borrower's lease; the physical connection is the underlying database session owned by the pool.
23. Two transactions overwrite each other's result. Use row locks, atomic updates or version-column optimistic locking.
24. Placeholders bind values only; identifiers and keywords require a strict allowlist if dynamic SQL structure is needed.
25. Fetch size is a hint and server-side cursor/streaming behaviour depends on driver configuration and transaction mode.
26. Restore auto-commit, isolation, read-only, schema and other mutable settings before returning the connection.
27. A version column is checked in the update predicate; if no row is updated, another writer changed the record.
28. It holds locks and a scarce connection while depending on an unrelated network service, increasing contention and failure coupling.
29. Use SQLState for broad categories and vendor codes for database-specific diagnosis; do not expose sensitive details to clients.
30. Shared mutable connection state and transaction boundaries can interleave unpredictably. Use a per-unit-of-work connection.
31. false.
32. No. Placeholders represent values, not SQL identifiers.
33. Roll back the debit as well so the operation remains atomic.
34. In a pool it normally returns the lease and allows the pool to reuse the physical connection.
35. No. Isolation levels are exposed by JDBC but implementation semantics vary.
36. Use PreparedStatement with bound parameters; allowlist any dynamic identifier.
37. Inspect active/idle/borrowed counts, wait time, leak detection, transaction age, query duration and exception paths.
38. Lock rows in a deterministic global order or use a retry policy for deadlock victims.
39. After getInt, call wasNull; alternatively map to Integer/nullable type with suitable retrieval.
40. Guarantee all-or-nothing behaviour using one database transaction, rollback on failure and preserve the primary exception.
