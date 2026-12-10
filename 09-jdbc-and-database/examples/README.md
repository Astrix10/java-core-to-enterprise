# JDBC — Practical Transaction Lab

This lab demonstrates a money transfer using JDBC and PostgreSQL. The Java source compiles using only Java SE APIs; runtime requires a PostgreSQL JDBC driver and a database.

## Files
- [TransferFundsDemo.java](src/com/astrix/jdbc/TransferFundsDemo.java)
- [schema.sql](schema.sql)

## Database setup
1. Create a local PostgreSQL database.
2. Run schema.sql against that database.
3. Add the PostgreSQL JDBC driver to the runtime classpath using Maven or IntelliJ IDEA.
4. Set JDBC_URL, DB_USER and DB_PASSWORD environment variables.

Example environment shape (use your own local values):
- JDBC_URL=jdbc:postgresql://localhost:5432/java_learning
- DB_USER=java_app
- DB_PASSWORD=your_local_secret

Never commit credentials. Use a least-privilege database user.

## Compile
Compile the source with javac --release 21. To run, add the PostgreSQL JDBC driver JAR to the classpath and provide the environment variables.

## What to inspect
- PreparedStatement binding for all values.
- setAutoCommit(false), commit and rollback.
- SELECT ... FOR UPDATE to lock rows during the transfer.
- Deterministic lock order to reduce deadlocks.
- try-with-resources for Connection and PreparedStatement.
