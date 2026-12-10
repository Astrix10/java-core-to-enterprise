# Java Web Security — Interview Preparation

## 60-second overview
I treat security as a set of trust-boundary controls. Authentication establishes identity; authorization must check the specific action and object. I use adaptive password hashing from maintained libraries, secure and rotated sessions, CSRF protection for state changes, parameterized SQL and context-aware output encoding. I validate uploads, paths, URLs and XML, constrain outbound network access, protect secrets and keep sensitive values out of logs. Security controls are enforced on the server, not delegated to the client.

## High-value distinctions
- Authentication vs authorization.
- Session cookie vs stateless token.
- CSRF vs CORS.
- SQL parameter vs SQL identifier.
- Input validation vs output encoding.
- XSS vs CSRF vs SSRF.
- Signed token vs authorized operation.
- Password hashing vs encryption.
- Path normalization vs symlink-safe access.
- Secure coding vs dependency/supply-chain security.

## Answer pattern
Identify asset and trust boundary → name the abuse case → place the server-side control → add monitoring/limits → describe tests and operational response.
