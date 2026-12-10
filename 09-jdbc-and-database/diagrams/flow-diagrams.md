# JDBC — Architecture and Transaction Diagrams

## JDBC request path
Application/service -> JDBC API -> database-specific driver -> wire protocol -> database engine -> rows/update count -> ResultSet or update count -> application mapping.

## Connection and resource lifecycle
Acquire DataSource connection -> prepare parameterized statement -> bind parameters -> execute -> consume ResultSet -> close ResultSet/statement -> commit or rollback -> close logical connection/return to pool.

## Transfer transaction
```mermaid
flowchart TD
 A[Begin transaction] --> B[Lock source account]
 B --> C[Lock destination account]
 C --> D[Validate balance and amount]
 D --> E[Debit source]
 E --> F[Credit destination]
 F --> G{All operations succeed?}
 G -- Yes --> H[Commit]
 G -- No --> I[Rollback]
 H --> J[Return success]
 I --> K[Propagate failure]
```

Always acquire multiple row locks in a deterministic order to reduce deadlock risk.
