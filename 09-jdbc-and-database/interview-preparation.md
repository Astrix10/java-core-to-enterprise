# JDBC — Interview Preparation

## 60-second overview
JDBC provides a standard API while a database-specific driver handles protocol communication. I obtain connections from a DataSource, use PreparedStatement for values, map ResultSet rows while resources are open, and close all resources deterministically. For multi-step business operations I define a clear transaction boundary, commit only after every operation succeeds and roll back on failure. I also account for isolation, row locks or optimistic versions, connection pooling and database constraints.

## High-value distinctions
- Statement vs PreparedStatement.
- DriverManager vs DataSource.
- Logical pooled connection vs physical database session.
- Auto-commit vs explicit transaction.
- Commit vs rollback.
- Isolation vs locking.
- Pessimistic row locking vs optimistic versioning.
- Bindable values vs dynamic SQL identifiers.

## Answer pattern
Explain the API contract → identify the transaction boundary → describe resource/connection ownership → state concurrency and security controls → mention database-specific behaviour.
