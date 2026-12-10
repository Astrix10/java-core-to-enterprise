# Jakarta Servlets — Detailed Theory

## 1. HTTP and the web container
HTTP is a request/response protocol. A request includes a method, target, headers and optional body. A response includes a status, headers and optional body. Methods describe intent; GET is safe and idempotent by definition, while POST is not generally idempotent. Status codes communicate outcome categories. The servlet container manages the network endpoint, URL mapping, servlet lifecycle, request dispatching and resource integration.

A Servlet is a server-side component that handles requests through the container's API. The modern namespace is jakarta.servlet; older Java EE applications used javax.servlet. Do not mix the two namespaces in one application.

## 2. Servlet lifecycle
A container loads the servlet class, creates an instance and calls init once for that servlet instance. For each mapped request it calls service, which dispatches to doGet, doPost and other HTTP method handlers in HttpServlet. Before removing the servlet, it calls destroy. Instance count and lifecycle details are controlled by the container/deployment contract.

A servlet instance can serve many requests concurrently. Do not store request-specific mutable data in servlet instance fields. Keep request data in local variables, request attributes or explicitly managed thread-safe services.

## 3. Request and response
HttpServletRequest exposes method, path, headers, parameters, body, cookies, session and request attributes. Parameters commonly represent query/form data and are strings; do not confuse them with attributes, which are server-side values attached to a request during processing.

HttpServletResponse controls status, headers, cookies, content type, character encoding, redirects and output. Set content type and encoding before obtaining the writer or committing the response. Do not write both a character writer and output stream for the same response.

## 4. Dispatching
RequestDispatcher.forward transfers processing to another server-side resource using the same request and response; the response must not already be committed. include inserts another resource's output into the current response. Redirect sends a response to the client, causing a new request and a new request scope. Redirect-after-POST can avoid accidental form resubmission.

## 5. Scope and state
- Request scope lasts for one request, including forward/include dispatches.
- Session scope spans multiple requests from a client session.
- Application/context scope is shared across the web application.
- Cookies are client-held values sent back by the browser according to cookie rules.

Session data must not be treated as trusted input. Use secure cookie attributes (Secure, HttpOnly, SameSite as appropriate), rotate session identifiers after authentication/privilege changes, set idle timeouts and invalidate sessions at logout.

## 6. Filters
A Filter can inspect or wrap request/response processing before and after a target resource. Filters suit cross-cutting concerns such as correlation IDs, authentication gates, request logging and encoding policy. Filter order matters and must be explicit in configuration/annotations where multiple filters apply. Always call the chain according to the intended control flow.

## 7. Listeners
Servlet listeners observe lifecycle events for the application context, sessions and requests. Use them for controlled initialization/cleanup and lifecycle observation, not as an unbounded service locator. Listener methods execute on container-managed threads.

## 8. Multipart and file uploads
Multipart requests require explicit multipart configuration. Validate file size, content type and filename; the MIME type supplied by a client is untrusted. Store uploads outside the executable web root, generate server-side names, enforce quotas and scan where appropriate. Never concatenate a raw filename into a storage path.

## 9. Error handling and async
Map application errors to appropriate HTTP status codes without exposing stack traces or sensitive data. Async servlet processing can release the request-handling thread while work completes, but still requires timeout, cancellation, error handling and response completion discipline. Async context lifecycle must be completed exactly once.

## 10. Security and deployment
Use HTTPS at the deployment boundary, validate all input, encode output, protect state-changing requests against CSRF, and avoid leaking session identifiers. A servlet container supplies the Servlet API; container-specific configuration and Jakarta EE platform capabilities differ. Document exact Servlet, JSP and container versions for every WAR.
