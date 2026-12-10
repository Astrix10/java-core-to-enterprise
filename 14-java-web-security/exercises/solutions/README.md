# Java Web Security — Solution Guidance

1. Generate at least 32 bytes from SecureRandom and encode with Base64 URL-safe without padding.
2. Compare byte sequences using a JDK/library constant-time comparison primitive. This alone does not implement expiry, binding or replay protection.
3. Authentication identifies the user; authorization checks operation and object ownership at the service/data boundary.
4. Use placeholders for values and allowlists for SQL structure.
5. Rotate session IDs on login/privilege change, expire idle/absolute sessions and invalidate on logout. Use Secure, HttpOnly and suitable SameSite.
6. Bind a high-entropy token to the session/request and verify on every state-changing operation.
7. Use context-specific output encoding; avoid inserting untrusted values into script/style contexts.
8. Generate server filenames, limit size/type, inspect content and store outside web root.
9. Use a maintained Argon2id/scrypt/bcrypt/PBKDF2 implementation; version parameters and rehash on successful login when policy upgrades.
10. Enumerate tenant/object/action boundaries and verify each data access uses caller authorization.
11. Apply destination allowlists, scheme/port constraints, DNS/IP verification, redirect revalidation and network egress policy.
12. Disable external entities/DTD, set secure processing/limits and assert the parser rejects external expansion.
13. Restrict workflow permissions, protect secrets, mask/redact logs and rotate leaked credentials.
14. Identify affected versions and paths, assess exploitability, upgrade/mitigate, test regressions and document deployment.
