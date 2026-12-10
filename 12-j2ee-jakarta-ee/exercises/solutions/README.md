# Jakarta EE — Solution Guidance

1. Use @Inject constructor injection and a qualifier when two beans share a type.
2. Apply constraints to input DTOs and trigger cascaded validation with @Valid.
3. Use entity identity and column constraints; validate domain transitions in methods too.
4. persist moves a new entity to managed; detach/clear/close detaches; remove marks deletion.
5. Configure a JTA DataSource on the server and reference it from persistence.xml.
6. Lock both rows in deterministic order and keep the transactional method narrow.
7. Use @Version; catch/translate optimistic lock failures and allow a controlled retry where safe.
8. Select request scope for per-request context and application scope for stateless shared services.
9. Validate input before side effects and map constraint violations to safe responses.
10. Keep shared beans stateless or protect shared state; pass user/request data as method arguments or request-scoped context.
11. Flush can execute SQL and surface constraints while commit remains pending; failure should roll back.
12. Use DTOs to avoid lazy-loading leaks and accidental exposure of persistence fields.
13. Container-managed transactions are coordinated by the runtime; plain JDBC code owns setAutoCommit/commit/rollback explicitly.
14. Match Java 21, Jakarta EE 11 APIs, namespace and server implementation; a Servlet-only container does not supply all Jakarta EE services.
