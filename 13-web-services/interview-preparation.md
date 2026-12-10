# Web Services — Interview Preparation

## 60-second overview
I design a service contract around resource or operation semantics, not internal tables. For REST I use HTTP methods, status codes, representations and headers consistently, validate request boundaries and return stable errors. I consider pagination, caching, idempotency and backwards-compatible evolution. SOAP adds a formal XML envelope and WSDL/XSD contract. For both, I plan authentication, authorization, timeouts, retries, observability and safe XML handling.

## High-value distinctions
- REST constraints vs JSON over HTTP.
- GET/POST/PUT/PATCH semantics.
- Safe vs idempotent.
- 401 vs 403; 409 vs 412.
- Content-Type vs Accept.
- Offset vs cursor pagination.
- ETag vs Last-Modified.
- WSDL vs XSD.
- SOAP Fault vs HTTP status.
- Timeout vs server-side rollback.

## Answer pattern
Describe resource/operation → specify method and representation → state success/error contract → explain retry/cache behaviour → identify security and operational limits.
