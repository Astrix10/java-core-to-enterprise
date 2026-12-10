# Jakarta EE — Practical API Lab

This source set demonstrates CDI-managed application services, Jakarta Persistence entities and container-managed transactions. Target Java 21 and Jakarta EE 11 APIs.

## Files
- src/main/java/com/astrix/enterprise/Account.java
- src/main/java/com/astrix/enterprise/TransferService.java
- src/main/resources/META-INF/persistence.xml

## Runtime requirement
Deploy to a full Jakarta EE 11-compatible server with a configured JTA DataSource bound as java:app/jdbc/JavaLearningDS. Tomcat alone is not sufficient because it does not provide the full platform services used here.

The Jakarta EE API dependency should be declared with provided scope in the Maven build; the server supplies implementations. Configure credentials and JDBC URL in server resource configuration, not in persistence.xml or source code.

## What to inspect
- CDI @ApplicationScoped and dependency injection.
- JPA managed entity lifecycle and @Version optimistic locking.
- @Transactional boundary and rollback behaviour.
- Validation constraints on entity state.
- JTA DataSource reference supplied by deployment configuration.
