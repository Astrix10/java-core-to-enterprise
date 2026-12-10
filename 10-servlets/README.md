# Jakarta Servlets

**Baseline:** Java 21 LTS. **API target:** Jakarta Servlet 6.1 (Jakarta EE 11). **Container lab:** Tomcat 11.0.x or another Servlet 6.1-compatible container.

## Learning outcomes
- Explain HTTP request/response semantics and the servlet container's role.
- Trace the servlet lifecycle: init, service and destroy.
- Use request parameters, attributes, dispatching and response APIs.
- Manage cookies, sessions, filters, listeners and multipart uploads.
- Design thread-safe servlet code and avoid request state in instance fields.
- Package and deploy a WAR to a compatible container.

## Study sequence
1. Read [theory](theory.md) and [container internals](internal-working.md).
2. Review [lifecycle and request diagrams](diagrams/flow-diagrams.md).
3. Build the [Servlet lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then review [answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Version boundary
Servlet 6.1 uses the jakarta.servlet namespace and requires Java 17 or newer, so it runs on the Java 21 baseline. Tomcat is a Servlet/JSP container, not a complete Jakarta EE platform server; it does not supply every CDI, JPA, JTA and EJB service.

## Completion checklist
- [ ] Explain servlet lifecycle and concurrent request handling.
- [ ] Distinguish request parameters, attributes and session attributes.
- [ ] Implement a filter and explain filter-chain order.
- [ ] Manage session and cookie security.
- [ ] Deploy a WAR to a compatible servlet container.
