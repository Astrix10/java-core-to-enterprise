# Web Services — Solution Guidance

1. Model resources as nouns with predictable nesting; avoid leaking database table names into the API.
2. GET reads; POST creates/submits; PUT replaces; PATCH changes selected fields; DELETE removes or deactivates according to contract.
3. Keep the resource stateless, validate boundary input and return an explicit response status.
4. Envelope wraps optional Header and required Body; operation payload belongs in Body.
5. Map domain errors to stable status/code/message and log detailed causes with correlation ID.
6. Validate fields and reject oversized bodies before expensive processing.
7. Offset pagination may drift while rows change; cursor pagination requires stable ordered keys.
8. Generate a validator for the representation and handle If-None-Match before writing the body.
9. Persist key, payload fingerprint, state and outcome transactionally with the side effect.
10. Read the WSDL service, port, binding, operation and imported XSD definitions.
11. Disable external DTD/entities, limit input bytes/depth and avoid unsafe parser defaults.
12. Add optional fields first; do not change existing field meaning or requiredness without version/migration planning.
13. Validate contract shape and semantics without coupling tests to internal implementation.
14. Propagate one deadline, retry only transient failures, use bounded exponential backoff/jitter and emit trace/correlation context.
