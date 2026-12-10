# Web Services — Answers and Explanations

1. A network-accessible interface exposing application capabilities through a documented protocol and contract.
2. Representational State Transfer; constraints include client-server, statelessness, cacheability, uniform interface and layered system.
3. A URI identifies a resource.
4. GET retrieves and is safe/idempotent; POST submits/processes and is not generally idempotent.
5. Repeating the same request has the same intended server effect.
6. Client and server select a representation using media-type headers and supported formats.
7. A Java component whose annotated methods map to HTTP resource operations.
8. The XML root message construct containing Header (optional) and Body.
9. Web Services Description Language describes operations, messages, bindings and endpoints.
10. A schema language that defines XML structure, types and constraints.
11. PUT replaces/creates the target representation idempotently; PATCH applies a partial modification whose idempotency depends on its semantics.
12. 401 means authentication is required/failed; 403 means the caller is authenticated or identified but is not allowed to perform the action.
13. 201 means a resource was created; Location can identify its URI.
14. @Path maps URI path; @GET maps the HTTP GET method; @Produces declares response media types.
15. It maps a Java exception to an HTTP response in Jakarta REST.
16. Content-Type describes the sent body; Accept describes response media types the client accepts.
17. Pagination bounds result size; cursor pagination uses a continuation position/token and deterministic ordering.
18. ETag is a representation validator; If-None-Match enables conditional requests and 304 responses.
19. The server may finish after the response is lost, so retry can repeat a completed command.
20. A SOAP fault carries protocol/application failure information in the SOAP message body.
21. Same key and same logical payload should return the stored logical outcome; key/payload mismatch should be rejected; retention and scope must be documented.
22. DTOs keep persistence internals/lazy relations separate from a stable public contract.
23. REST includes architectural constraints beyond HTTP and JSON usage.
24. Runtime selects providers by supported type, media type, annotations and provider rules.
25. A binding maps WSDL operations/messages to a protocol/transport and endpoint.
26. WSDL describes service operations and bindings; XSD describes XML data types and structure.
27. It can overload database, memory, network and clients, and make latency unpredictable.
28. Prefer additive changes, preserve meanings, deprecate deliberately and test consumers.
29. XXE abuses external entity resolution. Disable external entities/DTDs when not needed and constrain document size.
30. Unbounded retries and long transactions amplify load and can duplicate effects; use deadlines, idempotency and bounded backoff.
31. Yes, by HTTP method semantics.
32. No. Network delivery and application execution are not exactly-once by default.
33. No. Accept describes response media types; Content-Type describes the request body.
34. No. 304 indicates the cached representation remains valid and normally has no response body.
35. No. Server execution may have completed before the client timed out.
36. Store an idempotency key with the durable payment outcome and return the prior result on retry.
37. Map to explicit DTOs inside a controlled persistence boundary; fetch only required fields.
38. 415 Unsupported Media Type.
39. Disable external entities/DTD resolution, validate schemas and enforce size/depth/time limits.
40. Require bounded page size, stable ordering, filter/sort allowlists and an opaque next cursor.
