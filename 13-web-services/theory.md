# Java Web Services — Detailed Theory

## 1. Service and protocol boundaries
A web service exposes capabilities across a process/network boundary. A service contract must describe resource or operation semantics, representation formats, errors, authentication, authorization, versioning, timeout and retry expectations. Network failures are normal operational outcomes, not exceptional impossibilities.

## 2. REST constraints and resource modelling
REST is an architectural style based on constraints including client-server separation, stateless interactions, cacheability, a uniform interface and layered system. A resource is identified by a URI and manipulated through representations and standard methods. A JSON endpoint is not automatically RESTful merely because it uses HTTP.

Model nouns/resources and relationships in URIs. Avoid encoding every command as an action-shaped URI; use HTTP method semantics and resource state transitions. Keep representations distinct from persistence entities.

## 3. HTTP method semantics
- GET retrieves a representation and is safe and idempotent.
- HEAD is like GET without response content.
- POST submits a representation for processing; it is not generally idempotent.
- PUT creates/replaces the target representation and is idempotent by HTTP semantics.
- PATCH applies a partial modification; idempotency depends on patch semantics.
- DELETE requests removal and is idempotent by semantics, even if repeated responses differ.
- OPTIONS describes communication options.

Safe means the requested semantics are read-only; idempotent means repeating the same request has the same intended server effect. Do not implement state-changing behaviour behind GET.

## 4. Status codes and error design
Use status codes to communicate outcome, not merely to signal any error. Common examples include 200 OK, 201 Created, 202 Accepted, 204 No Content, 400 Bad Request, 401 Unauthorized (authentication required/failed), 403 Forbidden (not permitted), 404 Not Found, 409 Conflict, 412 Precondition Failed, 422 Unprocessable Content where adopted, 429 Too Many Requests and 5xx server errors.

Return a stable machine-readable error model with a safe code, message, correlation identifier and field violations where applicable. Do not expose stack traces, SQL, internal hostnames or secrets.

## 5. Jakarta RESTful Web Services
Jakarta REST maps annotated resource classes and methods to HTTP paths and verbs. Common annotations include @Path, @GET, @POST, @PUT, @DELETE, @PathParam, @QueryParam, @HeaderParam, @Consumes and @Produces. A resource method can return an entity or Response to control status, headers and representation metadata.

Providers handle cross-cutting transformations: MessageBodyReader/Writer map representations, ExceptionMapper translates exceptions, ContainerRequest/ResponseFilter hooks intercept the request/response pipeline. Use validation at the boundary and keep resource methods thin; delegate domain operations to application services.

## 6. Content negotiation and representations
Content-Type describes the request body representation. Accept describes response media types the client can consume. Use explicit JSON/XML media types and return 415 Unsupported Media Type or 406 Not Acceptable where applicable. JSON binding is not an authorization mechanism; validate data after binding.

## 7. Pagination, filtering and sorting
Large collections should be bounded. Offset pagination is simple but can become expensive and unstable while records change. Cursor/keyset pagination can be more stable for large ordered datasets but requires a deterministic ordering and opaque continuation token. Validate page size, filter syntax and sort fields against allowlists.

## 8. Caching and conditional requests
HTTP caching uses freshness metadata such as Cache-Control, Expires and validators such as ETag/Last-Modified. Clients can send If-None-Match or If-Modified-Since. Return 304 Not Modified when the representation is unchanged and the request semantics permit it. Never cache personalized or sensitive responses publicly without a deliberate cache policy.

## 9. Idempotency, retries and resilience
Clients may retry after a timeout even when the server completed the operation but the response was lost. For non-idempotent commands such as payment creation, use an idempotency key persisted with request identity and outcome. Define key retention and payload-mismatch behaviour. Apply timeouts, bounded retries with backoff/jitter, circuit breaking at appropriate layers and concurrency limits. Do not retry every 4xx or retry non-idempotent operations without a safe protocol.

## 10. SOAP model
SOAP is a messaging protocol with an XML envelope. The Envelope contains an optional Header and a Body; a Fault communicates protocol/application failure. WSDL describes service operations, messages, bindings and endpoints. XML Schema (XSD) defines data structure and constraints. SOAP bindings commonly use HTTP transport, but SOAP itself is not synonymous with HTTP.

SOAP contracts can provide strong formal interoperability and tooling, especially in established enterprise integrations. The payload and tooling are more verbose than many JSON APIs, and schema/version governance is important.

## 11. Jakarta XML Web Services
Jakarta XML Web Services supports SOAP endpoint/client development with annotations and generated artifacts from WSDL/schema where appropriate. Keep generated code aligned with the contract and toolchain. Runtime support is server/provider-specific; verify exact API and implementation compatibility before deployment.

## 12. XML and API security
Use secure XML parser settings and disable external entity resolution where untrusted XML is accepted. Validate schema and payload size. For all web services, enforce authentication, object-level authorization, TLS, rate limits, input validation, safe logs and dependency updates. A valid service token does not imply permission to access every resource identifier.

## 13. Contract evolution
Prefer additive, backward-compatible changes. Do not silently change field meaning, units, requiredness or enum semantics. Version only when a compatible evolution path is not viable. Use deprecation windows, consumer testing and explicit migration documentation. SOAP WSDL/XSD and REST JSON contracts both need governance.

## 14. Operational readiness
Measure latency percentiles, throughput, saturation, error rates and downstream dependency failures. Include correlation/trace identifiers. Bound request size, response size, timeouts, threads and queues. Document retry and idempotency semantics for consumers.
