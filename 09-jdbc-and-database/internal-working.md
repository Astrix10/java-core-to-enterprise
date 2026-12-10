# Internal Working — JDBC and Transactions

## JDBC call path
Application code invokes JDBC interfaces. The driver converts calls into the database wire protocol, sends requests and maps protocol responses to JDBC objects. The database parses/plans/executes SQL, applies transaction and lock rules, and returns rows or update counts. Driver buffering and prepared-statement handling vary by implementation.

## PreparedStatement
A PreparedStatement separates SQL structure from bound parameter values. The driver may use server-side prepared statements, client-side parameter substitution or a hybrid strategy according to the database and configuration. The security benefit comes from correct parameter binding, not from assuming one fixed protocol implementation.

## ResultSet cursor
A forward-only ResultSet typically fetches rows as the application advances. Scrollable and updatable result sets require driver/database support and may have different costs. Fetch size is a hint; driver-specific behaviour determines whether data is streamed or buffered.

## Transaction boundaries
With auto-commit enabled, statement execution is generally its own transaction. With auto-commit disabled, application code owns commit/rollback. Closing a connection with an active transaction has driver/database-specific consequences; explicitly commit or rollback instead of relying on close side effects.

## Connection pools
A pooled DataSource leases a logical connection to a borrower. close() typically returns that lease to the pool after resetting connection state. Leaked connections exhaust the pool; long-lived transactions keep scarce database sessions occupied.

## Locks and isolation
The database coordinates concurrent transactions through locks, MVCC or both. The JDBC API exposes isolation levels and transaction controls but does not make all databases behave identically. Diagnose using the specific database's documentation and execution plans.
