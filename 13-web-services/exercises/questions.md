# Web Services — Exercises

## Beginner
1. Design a resource URI scheme for customers and orders.
2. Select HTTP methods and status codes for create, read, replace, partial update and delete.
3. Implement a Jakarta REST echo resource with JSON request/response records.
4. Write a SOAP Envelope for a greeting operation and identify Header/Body.

## Intermediate
5. Add an ExceptionMapper that returns a stable error structure and correlation ID.
6. Add validation and a maximum request size to a JSON endpoint.
7. Implement offset and cursor pagination and document their consistency trade-offs.
8. Add ETag/If-None-Match handling for a read-only resource.
9. Design a retry-safe create-payment command using idempotency keys.

## Advanced
10. Inspect a generated WSDL and identify operations, messages, bindings and endpoint.
11. Secure XML parsing against external entities and resource exhaustion.
12. Design backward-compatible changes to a public JSON contract.
13. Create a consumer contract test for an API response schema.
14. Add deadlines, bounded retries and correlation IDs to a service client.

## Acceptance criteria
- HTTP semantics match the intended business operation.
- Error responses are stable and do not disclose internals.
- Pagination and payload sizes are bounded.
- Retry rules account for idempotency.
- XML input is treated as untrusted.
