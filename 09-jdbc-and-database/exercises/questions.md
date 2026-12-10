# JDBC — Exercises

## Beginner
1. Create a Student table and implement insert/select with PreparedStatement.
2. Read ResultSet rows into immutable record objects.
3. Implement update and delete methods and verify their update counts.
4. Configure connection details with environment variables rather than source constants.

## Intermediate
5. Implement a bank transfer with debit, credit, commit and rollback.
6. Add a database constraint preventing negative balances.
7. Retrieve generated keys after inserting an employee.
8. Execute 1,000 inserts using batch updates and compare round trips.
9. Demonstrate SQL NULL handling with wasNull and nullable wrapper types.

## Advanced
10. Add optimistic locking with a version column.
11. Simulate a lost update under two concurrent transactions and compare row-lock/version solutions.
12. Configure a connection pool and measure wait time under controlled load.
13. Add query timeout, transaction timeout policy and safe exception translation.
14. Review a repository method for injection, resource leakage and transaction-boundary defects.

## Acceptance criteria
- Use prepared statements for values.
- Close every JDBC resource.
- Make transaction ownership explicit.
- Preserve rollback failures as suppressed exceptions.
- Back domain invariants with database constraints.
