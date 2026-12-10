# JDBC and Database Connectivity

**Baseline:** Java 21 LTS. **Prerequisites:** OOP, exceptions, collections, I/O and SQL fundamentals.

This chapter uses standard JDBC APIs to connect Java applications to relational databases. The examples target PostgreSQL, while JDBC concepts are portable across compliant drivers.

## Learning outcomes
- Explain JDBC architecture, driver loading and connection lifecycle.
- Use Connection, PreparedStatement, ResultSet and DataSource.
- Implement CRUD with parameterized SQL.
- Manage transactions, isolation, rollback and resource cleanup.
- Explain connection pooling and safe resource ownership.
- Diagnose SQL errors and avoid injection and connection leaks.

## Study sequence
1. Read [theory](theory.md) and [driver/transaction internals](internal-working.md).
2. Review [JDBC flow diagrams](diagrams/flow-diagrams.md).
3. Inspect the [schema and transfer lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then review [explained answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Runtime setup
- PostgreSQL database for the hands-on transaction lab.
- A current PostgreSQL JDBC driver added through Maven; check the official pgJDBC release page before pinning a version.
- Configure JDBC_URL, DB_USER and DB_PASSWORD as environment variables. Never commit real credentials.

## Completion checklist
- [ ] Explain JDBC interfaces and driver role.
- [ ] Use PreparedStatement for all user-supplied values.
- [ ] Close JDBC resources deterministically.
- [ ] Implement a transaction with commit and rollback.
- [ ] Explain transaction isolation and lost-update risks.
- [ ] Explain why a pooled connection must be returned, not physically closed by application code.
