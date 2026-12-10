# Java Web Security — Exercises

## Beginner
1. Generate unpredictable URL-safe tokens using SecureRandom.
2. Use MessageDigest.isEqual to compare token values and explain its limits.
3. Review a servlet endpoint and identify authentication and authorization checks.
4. Replace SQL string concatenation with PreparedStatement binding.

## Intermediate
5. Design a session rotation/logout policy and cookie attributes for HTTPS.
6. Add a CSRF token to a state-changing servlet form flow.
7. Review view rendering for HTML, attribute and JavaScript output contexts.
8. Implement a safe file-upload naming and storage policy.
9. Design a password-hash migration plan using a maintained adaptive hashing library.

## Advanced
10. Threat-model a multi-tenant order API for BOLA/IDOR.
11. Design SSRF defence for a URL-preview endpoint including redirects and DNS changes.
12. Configure safe XML parser features and test an XXE payload in an isolated lab.
13. Create a secrets/logging review checklist for a CI/CD pipeline.
14. Review dependencies and explain the response process for a vulnerable transitive library.

## Acceptance criteria
- No custom cryptography.
- Enforce object-level authorization.
- Treat all client-controlled fields as untrusted.
- Avoid logging credentials or bearer tokens.
- Document trust boundaries and mitigation evidence.
