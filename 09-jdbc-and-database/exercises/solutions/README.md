# JDBC — Solution Guidance

1. Use a PreparedStatement with named variables in application code and explicit SQL parameter positions.
2. Map result rows while the ResultSet is open; return immutable values rather than leaking JDBC resources.
3. Check update counts and treat unexpected zero/multiple rows as meaningful outcomes.
4. Read secrets from environment/secret manager and never log them.
5. Disable auto-commit, perform all statements, commit on success and rollback on any failure.
6. Add NOT NULL and CHECK constraints to protect invariants under concurrent writers.
7. Request generated keys and read the statement's generated-key ResultSet before closing it.
8. Add rows to a batch and executeBatch; consider transaction size and database limits.
9. Use wasNull after primitive getter or retrieve a nullable wrapper with appropriate JDBC type handling.
10. Add version column and update with WHERE id = ? AND version = ?; zero affected rows indicates a conflict.
11. Use two independent connections and barriers to control interleaving; compare row locks and optimistic update behaviour.
12. Track pool active/idle/pending counts, borrow latency, timeout count and database session load.
13. Set bounded timeouts and translate exceptions without discarding causes or SQLState.
14. Trace connection ownership and close paths, parameter binding, transaction lifecycle and SQL result handling.
