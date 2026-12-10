# JDBC — Detailed Theory

## 1. JDBC architecture
JDBC is the standard Java API for relational database access. Application code calls interfaces such as Connection, PreparedStatement, CallableStatement and ResultSet. A JDBC driver implements the database-specific protocol and translates API operations into requests understood by the database.

The usual layers are application/service logic, JDBC API, driver, network protocol and database engine. A DataSource is the preferred abstraction for obtaining connections in managed or pooled environments. DriverManager remains useful for small programs and simple demonstrations.

## 2. Connection lifecycle
A Connection represents a database session. It owns transaction state and creates statements. Acquire connections close to the work, configure required transaction behaviour, and close them deterministically. In a connection pool, closing the logical connection normally returns it to the pool rather than closing the physical database socket.

Do not share one Connection across unrelated concurrent requests. Define transaction ownership at a clear service boundary.

## 3. Statements
Statement executes SQL text. PreparedStatement binds values to placeholders and is the default choice when input values are dynamic. Binding values prevents those values from being interpreted as SQL syntax and allows drivers/databases to reuse execution plans in suitable cases.

Placeholders represent values, not identifiers or SQL keywords. Dynamic table names, column names and sort direction cannot be safely bound as values; use an allowlist for any dynamic SQL structure.

CallableStatement invokes database routines when required. Avoid stored procedures merely to move ordinary application logic into the database without a reason.

## 4. ResultSet and mapping
ResultSet is a cursor over query results. Initially it is positioned before the first row; call next() to advance. Read columns using names or indexes and map rows into domain objects. Close ResultSet and Statement/PreparedStatement resources with try-with-resources.

Use getLong/getBigDecimal/getObject etc. with deliberate null handling. Primitive getters can return a primitive default for SQL NULL; use wasNull() or a nullable mapping when null matters.

## 5. CRUD and parameter binding
Use INSERT, SELECT, UPDATE and DELETE with prepared statements. Check update counts when the operation contract expects a particular effect. For generated keys, request them through the driver-supported JDBC option and read generated keys from the statement.

Never concatenate untrusted data into SQL. Bind values using typed setters or setObject with understood JDBC type semantics.

## 6. Transactions
A transaction groups operations into one unit of work. With auto-commit enabled, each statement typically commits as its own transaction. For multi-statement business operations, disable auto-commit, perform all related updates, commit on success and rollback on failure.

Always restore connection state if the connection is reused; pooled connections should not leak changed isolation, schema, read-only or auto-commit settings to the next borrower. Transaction ownership should not be split unpredictably across service layers.

## 7. ACID
- Atomicity: all transaction effects happen or none do.
- Consistency: constraints and business invariants remain valid.
- Isolation: concurrent transactions interact according to the configured level.
- Durability: committed effects survive failures according to database guarantees.

Database constraints (primary key, foreign key, unique, check, not null) are a second line of defence for data integrity. Application validation alone is not sufficient for concurrent writes.

## 8. Isolation and anomalies
JDBC exposes isolation levels including READ_UNCOMMITTED, READ_COMMITTED, REPEATABLE_READ and SERIALIZABLE, but exact behaviour and supported levels are database-specific.

Understand dirty reads, non-repeatable reads, phantom reads and lost updates. A transaction isolation label is not a substitute for checking the actual database semantics and query pattern. Pessimistic locking (for example SELECT ... FOR UPDATE in PostgreSQL) can serialize updates to selected rows. Optimistic locking uses a version column and conditional updates.

## 9. Batch and fetch
Batch updates reduce round trips for repeated parameterized operations. Large ResultSets should be read with care: driver fetch-size behaviour may require transaction settings or driver-specific configuration. Avoid loading unbounded result sets into memory.

## 10. Connection pooling
Creating a physical connection is relatively expensive. A pool maintains reusable connections and bounds concurrent database sessions. Pool size should be set based on database capacity, query duration and application concurrency; a huge pool can increase contention and worsen latency.

Keep transactions short and never hold a connection while doing unrelated network calls or waiting on user input.

## 11. JDBC security and reliability
Use prepared statements, least-privilege database accounts, TLS when required, bounded query timeouts and explicit network settings. Do not log passwords, tokens or sensitive result rows. Translate database errors at a suitable application boundary while preserving causes and SQLState information for diagnostics.

## 12. Practical checklist
- Use a DataSource in managed or pooled applications.
- Bind every user-provided value.
- Close ResultSet, Statement and Connection.
- Commit only after all business updates succeed.
- Roll back on failure and preserve the original exception.
- Validate constraints in the database as well as the application.
