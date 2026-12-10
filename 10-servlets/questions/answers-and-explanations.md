# Jakarta Servlets — Answers and Explanations

1. A servlet handles HTTP requests inside a managed web container.
2. The container manages HTTP integration, mapping, lifecycle, dispatching and APIs/resources it implements.
3. init initializes a servlet instance; service handles each request; destroy performs cleanup before removal.
4. GET retrieves a representation and is defined as safe/idempotent; POST submits data and is not generally idempotent.
5. It exposes method, URI, headers, parameters, body, cookies, session and request attributes.
6. It controls status, headers, cookies and the response body.
7. Parameters come from the client request; attributes are server-side objects attached to the request.
8. It forwards internally or includes another resource's output.
9. Server-side state associated with a client across requests, usually via a session identifier.
10. A component that intercepts requests/responses around a resource.
11. Yes. The container typically invokes one servlet instance concurrently on multiple threads.
12. Those fields are shared; per-request state can race or leak between users.
13. Forward stays server-side in the same request; redirect instructs the client to issue a new request.
14. Request is one request; session spans requests in a session; application scope spans the web application.
15. Cookies are client-held values; session data is server-side and associated with a session identifier.
16. Filters wrap processing in configured order, and may continue or terminate the chain.
17. They observe request, session and context lifecycle events.
18. The writer uses the response's character encoding; changing encoding after obtaining/committing output may be too late.
19. Configure multipart handling, enforce size limits, generate server names, inspect content and store outside the web root.
20. The container detaches request completion from the initial thread and later dispatches completion/error/timeout callbacks.
21. The container creates an instance, calls init once, service for requests and destroy before disposal.
22. It serializes all requests unnecessarily and does not fix poorly scoped state or multi-resource races.
23. Once headers/body are committed, status and headers generally cannot be changed.
24. A redirect creates a new request, so request attributes are not carried automatically.
25. Rotate/change the session identifier after authentication or privilege changes; invalidate old sessions as appropriate.
26. The client controls the header and can lie. Inspect content defensively and enforce storage policy.
27. Tomcat implements web specifications such as Servlet/Pages; a full Jakarta EE server supplies broader platform services such as CDI/JPA/JTA/EJB.
28. The namespace changes to jakarta.servlet; source/binary compatibility requires matching dependency and container versions.
29. Ensure only one completion path writes/completes the response and handle timeout/error races explicitly.
30. Threads can outlive the application and leak class loaders/resources; use managed concurrency facilities where available.
31. No. The client creates a separate HTTP request.
32. Yes. It can return without invoking the next chain element.
33. Yes, state in an instance field is shared by concurrent requests to that instance.
34. Yes according to HTTP method semantics; applications should not implement state-changing GET behaviour.
35. No. Tomcat is a Servlet/Pages web container subset.
36. Mutable request-specific data was probably stored in shared servlet fields or shared objects without isolation.
37. The response may already be committed, so a redirect/status change may fail or be ignored.
38. Raw filename/path use, missing size/type validation and storage under the web root are common defects.
39. Rotate the session ID on authentication/privilege changes to mitigate fixation.
40. The request never reaches the downstream filter/resource; the chain is intentionally short-circuited.
