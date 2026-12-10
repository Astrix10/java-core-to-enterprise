# Java Web Security — Detailed Theory

## 1. Security objectives and threat modelling
Security protects confidentiality, integrity and availability. A threat model identifies assets, trust boundaries, entry points, actors, abuse cases and controls. Start with data and operations that matter: credentials, personal data, payment actions, admin functions, uploaded files, database records and service-to-service credentials.

Apply least privilege and defence in depth. Validation, authorization and output encoding solve different problems; none replaces the others.

## 2. Authentication and authorization
Authentication establishes who or what is making a request. Authorization determines whether that identity may perform the requested action on the target object. A successful login does not grant access to every resource ID.

Perform authorization at the point where protected data or actions are accessed. Enforce tenant ownership and object-level checks for IDs supplied by clients. Avoid insecure direct object reference (IDOR/BOLA) patterns where changing an ID exposes another user's record.

## 3. Password storage
Never store plaintext passwords or reversible encrypted passwords. Store salted, adaptive password hashes using an established password-hashing scheme such as Argon2id, scrypt, bcrypt or PBKDF2 with a current, reviewed work factor and appropriate parameters. Use a maintained library/provider; tune cost to the deployment hardware and upgrade policy. A fast general-purpose hash such as SHA-256 alone is not an appropriate password-storage scheme.

Use generic authentication failure messages to reduce account enumeration. Apply rate limits, monitoring and multi-factor authentication according to risk. Password reset tokens should be unpredictable, short-lived, single-use and stored in a form that does not expose the bearer secret.

## 4. Session management
A session identifier is a bearer credential. Use HTTPS and cookie attributes such as Secure, HttpOnly and an appropriate SameSite policy. Rotate the session ID after authentication and privilege changes; invalidate sessions on logout and expiry. Set idle and absolute lifetimes based on risk. Do not place secrets or excessive user data in client-readable cookies.

Stateless tokens also need expiry, audience/issuer validation, signature verification and revocation/rotation strategy. A JWT is not secure merely because it is encoded or signed.

## 5. CSRF
Cross-site request forgery abuses the browser's automatic credential submission to perform an unwanted state-changing action. Use synchronizer tokens or an appropriate double-submit design, validate Origin/Referer where suitable, use SameSite cookies as defence-in-depth, and require re-authentication for high-risk operations. CORS does not replace CSRF protection.

GET must remain safe; do not mutate application state through GET endpoints.

## 6. Injection and parameterization
SQL injection occurs when untrusted input becomes SQL syntax. Use PreparedStatement with bound values. For SQL structure that cannot be bound (for example column name or sort direction), map user choices to an allowlist of application-owned constants. Do not attempt to build a general escaping function.

Other interpreters have analogous injection risks: command execution, LDAP, expression languages and template engines. Prefer APIs that separate code from data and avoid constructing executable strings from untrusted input.

## 7. XSS and output encoding
Cross-site scripting occurs when untrusted data is interpreted as executable content in a browser context. Encode output for the exact context: HTML text, HTML attribute, URL, JavaScript or CSS. Use safe templating defaults, avoid unsafe HTML insertion, apply Content Security Policy as defence-in-depth and validate rich HTML with a maintained allowlist sanitizer when rich text is required.

Input validation helps domain correctness but does not replace output encoding.

## 8. Access control and API security
Apply authorization to every object and action, including nested/related resources, export/download operations and administrative routes. Enforce tenant boundaries in persistence/query logic. Avoid mass assignment: bind request data into dedicated DTOs and explicitly map allowed fields rather than copying arbitrary JSON into privileged domain entities.

Rate-limit sensitive operations, cap request sizes, validate content types and use bounded pagination. Do not disclose whether a protected object exists when policy requires a non-disclosing response.

## 9. Path traversal and file uploads
Generate server-side filenames, store uploads outside executable web roots, cap file size and count, inspect content rather than trusting extensions/MIME headers, and restrict download access. Resolve paths against a trusted root, normalize and verify containment; account for symlinks and time-of-check/time-of-use races if untrusted actors can alter directories.

## 10. SSRF and outbound requests
Server-side request forgery can make a server access internal network resources using attacker-controlled URLs. Prefer allowlisted destinations, restrict schemes/ports, validate resolved IP addresses, block loopback/link-local/private/metadata addresses as appropriate, disable redirects or revalidate every redirect target, and enforce egress network controls. DNS rebinding and alternate IP encodings complicate naive string checks.

## 11. XML, deserialization and parser security
Disable external entities and external DTD access when parsing untrusted XML. Bound document size, nesting and processing time. Do not deserialize untrusted native Java object streams. Validate schema-based payloads and treat even internal queue/API payloads as potentially compromised.

## 12. TLS, headers and secrets
Use modern TLS configuration through the platform/runtime and keep certificate verification enabled. Never disable hostname verification to make an integration work. Apply appropriate headers such as Content-Security-Policy, Strict-Transport-Security (for HTTPS deployments), X-Content-Type-Options and frame-embedding policy. Set cache policy for sensitive responses.

Store secrets in a secret manager or protected deployment configuration. Rotate credentials, restrict access, avoid command-line leakage and redact secrets/tokens/passwords from logs and traces.

## 13. Logging and incident response
Log security-relevant events with identity, action, target, outcome and correlation context. Do not log passwords, session IDs, bearer tokens, encryption keys or full sensitive payloads. Synchronize timestamps, protect log integrity/access, alert on suspicious patterns and define credential/session revocation procedures.

## 14. Dependencies and software supply chain
Pin and review dependencies, scan for known vulnerabilities, update promptly, verify artifact provenance where available, protect CI credentials and restrict workflow permissions. A transitive library is still part of the application's attack surface.

## 15. Security review checklist
- What is the asset and trust boundary?
- Who is authenticated, and where is object-level authorization enforced?
- Can user data become SQL, HTML, command, XML or URL syntax?
- Are session/token lifetimes and rotation defined?
- Are request sizes, rates and outbound destinations bounded?
- Are secrets and sensitive data excluded from logs?
- Are dependencies and deployment configuration reviewed?
