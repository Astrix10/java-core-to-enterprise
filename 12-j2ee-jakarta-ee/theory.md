# Jakarta EE — Detailed Theory

## 1. From J2EE to Jakarta EE
J2EE evolved into Java EE and later Jakarta EE. Following the transfer of Java EE to the Eclipse Foundation, the namespace changed from javax.* to jakarta.* beginning with Jakarta EE 9. This is a source/binary compatibility boundary: applications and libraries must use compatible API generations rather than mixing javax and jakarta artifacts.

Jakarta EE is a collection of specifications and APIs implemented by compatible runtimes. The platform defines APIs and container contracts; it does not prescribe one vendor's internal implementation.

## 2. Platform and container model
A full Jakarta EE server can provide web, dependency injection, persistence, transaction, validation, messaging and other enterprise services. A Servlet container such as Tomcat implements a subset (notably Servlet and Pages). Do not assume deploying a WAR to a servlet container provides CDI, JPA, JTA or EJB automatically.

The container manages component lifecycle, dependency injection, transactions, security integration, resource lookup and deployment according to supported specifications.

## 3. CDI (Contexts and Dependency Injection)
CDI provides dependency injection, contextual lifecycle, qualifiers, producers, events, interceptors and decorators. @Inject requests a dependency. Qualifiers resolve ambiguity when multiple beans satisfy the same type.

Scopes include @Dependent, @RequestScoped, @SessionScoped, @ApplicationScoped and conversation scope where supported. Scope is a lifecycle/identity contract, not merely a label. A long-lived application-scoped bean must not retain request-specific mutable state. Use normal-scoped proxies according to CDI rules and ensure injected objects have an appropriate context active when invoked.

Constructor injection makes required dependencies visible and supports immutability. Producers are useful when an object cannot be constructed directly by CDI or needs controlled configuration.

## 4. Jakarta Persistence (JPA)
Jakarta Persistence maps Java entity classes to relational database tables. An entity has identity and a lifecycle managed by an EntityManager. The persistence context tracks managed entities and provides identity consistency within its scope.

Entity states are new/transient, managed, detached and removed. find loads or returns a managed instance; persist makes a new entity managed; merge copies state into a managed instance and returns that managed instance; remove marks a managed entity for deletion. Do not assume merge reattaches the original detached object.

Relationships use annotations such as @ManyToOne, @OneToMany, @OneToOne and @ManyToMany. Define ownership, join columns and cascade/orphan-removal semantics deliberately. Lazy relationships may require an active persistence context; avoid exposing entities directly as remote response models.

## 5. Transactions with JTA
JTA provides transaction coordination across resources. Container-managed transactions define boundaries around managed component invocations; declarative @Transactional can define transactional behaviour in supported environments. Transaction attributes control how an invocation participates in an existing transaction, including required, requires-new and support-like semantics depending on the API/component model.

A transaction should be short and contain the operations that must commit or roll back together. Do not hold database transactions open while awaiting user input or unrelated remote services. Understand rollback rules for checked and unchecked exceptions in the chosen transaction annotation/container.

## 6. Enterprise Beans (EJB)
Enterprise Beans provide container-managed business components and services. Stateless session beans are pooled/reused for concurrent invocations and must not store request-specific mutable state. Stateful session beans preserve conversational state for a client and require passivation/lifecycle awareness. Message-driven beans consume messages asynchronously through the container integration.

EJB includes lifecycle, transaction, security, concurrency and messaging-related container services. CDI beans are often sufficient for simpler components; EJB remains relevant where its specific contracts are needed and in existing enterprise systems.

## 7. Jakarta Validation
Jakarta Validation defines constraints such as @NotNull, @NotBlank, @Size, @Email, @Min and custom constraints. @Valid triggers cascaded validation. Validation helps enforce boundary rules but does not replace database constraints or authorization. Validate at request/application boundaries and translate violations to useful error responses without exposing internals.

## 8. Persistence configuration and deployment
A persistence unit is configured through persistence.xml or supported container configuration. In a Jakarta EE application, a JTA data source is commonly supplied by the server and referenced by the persistence unit. Environment-specific JDBC credentials belong in deployment configuration or a secret manager, not source control.

Packaging differs by component model: WAR for web applications, JAR for library/enterprise modules as supported, and EAR for aggregate enterprise application packaging in runtimes that support it. Exact packaging support varies by Jakarta EE server profile and version.

## 9. API versioning discipline
Jakarta EE 11 is a compatible platform generation for Java SE 17+, and therefore the Java 21 baseline. Always align API dependency version, server release, namespace, persistence provider and database driver. Do not compile against one platform generation and deploy to a server implementing an older incompatible generation.
