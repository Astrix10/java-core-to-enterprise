# Internal Working — Maven, Testing and Deployment

## Maven project resolution
Maven reads the effective POM after parent inheritance, properties, profiles and dependency management are applied. It resolves direct and transitive artifacts from configured repositories, builds a dependency graph and constructs classpaths according to scope. dependency:tree exposes the resolved relationship graph.

## Lifecycle execution
A lifecycle is an ordered list of phases. Invoking verify runs earlier default-lifecycle phases before verify. Plugin goals implement concrete work and are bound to phases by plugin configuration or packaging defaults. A successful compile does not imply tests or verification passed.

## Test execution
The compiler compiles main sources and then test sources with test dependencies on the test classpath. Surefire discovers and launches unit tests. Failsafe is typically configured for integration-test and verify so cleanup can occur after integration execution. Parallel test execution changes scheduling and can expose shared-state defects; tests must remain isolated.

## Dependency scopes
Compile dependencies are available to compile/test/runtime. Provided dependencies are available for compile/test but expected from the runtime container. Runtime dependencies are needed at execution but not main-source compilation. Test dependencies are restricted to test compilation/execution. Exact classpath behaviour is defined by Maven's scope model.

## Packaging and runtime
The JAR/WAR/EAR archive is a deployment artifact, not a server. A WAR deployed to a servlet container receives Servlet/JSP services supported by that container. CDI/JPA/JTA/EJB require a runtime implementing those Jakarta EE specifications. Container APIs should normally be marked provided to avoid packaging conflicting copies.

## CI workflow
A CI runner creates a clean workspace, checks out a commit, installs a defined JDK/Maven toolchain, resolves dependencies and executes the declared verification pipeline. Cache dependencies, not untrusted build outputs. Publish the exact tested artifact and record its commit/version metadata.

## Runtime rollout
A deployment controller routes traffic to healthy instances. Readiness gates traffic; liveness detects a process that cannot recover. Graceful shutdown stops new work and drains in-flight requests. Database migration sequencing must support overlap between old/new application instances during rolling or blue-green releases.
