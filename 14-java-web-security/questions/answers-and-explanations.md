# Java Web Security — Answers and Explanations

1. Authentication establishes identity; authorization decides whether that identity may perform an action.
2. Give each identity only the minimum permissions required.
3. A bearer identifier linking a client to server-side session state.
4. Plaintext storage makes a database leak immediately expose credentials.
5. Untrusted input becomes part of SQL syntax and changes query meaning.
6. Untrusted content is interpreted as executable browser content.
7. A browser is tricked into sending an authenticated state-changing request the user did not intend.
8. Secure restricts cookie transmission to secure transport such as HTTPS.
9. TLS protects confidentiality/integrity in transit and authenticates the peer when configured and verified correctly.
10. An unpredictable value used to prove possession or bind a request to a prior server-issued context.
11. Authorization checks permission for the specific target object, not only a general route.
12. An attacker causes a victim to authenticate using a session identifier the attacker already knows.
13. Rotation prevents an attacker from continuing with a pre-authentication session identifier.
14. The SQL structure and bound values are represented separately; parameter values are data rather than SQL syntax.
15. A placeholder denotes a value. Table/column names and keywords are SQL structure and must be allowlisted.
16. Encoding must match the parser context: HTML text, attribute, URL, JavaScript or CSS.
17. CORS controls cross-origin script access; it does not prevent browsers from sending every cross-site credentialed request.
18. A policy header that restricts allowed content sources and helps reduce script injection impact.
19. Resolve against a trusted root, normalize, verify containment and consider symbolic links/TOCTOU.
20. An attacker causes the server to make requests to unintended destinations, often internal services.
21. A unique salt, adaptive cost/memory hardness as appropriate, a maintained implementation and upgradeable parameters.
22. A salt prevents identical passwords from having identical stored hashes and defeats precomputed tables; cost makes guessing more expensive.
23. SHA-256 is deliberately fast, so attackers can test guesses at very high rates.
24. A signature proves integrity/origin under a key; claims, issuer, audience, expiry, algorithm and authorization still need validation.
25. SameSite reduces some cross-site cookie sending but does not replace CSRF tokens, origin policy or safe method semantics.
26. DNS may resolve to an allowed address during validation and a prohibited address at connection time; validate resolved targets and constrain egress.
27. XML External Entity processing can access external resources through crafted XML.
28. The client controls them and can lie about file type.
29. Log identity/action/outcome and correlation context, but redact passwords, session IDs, bearer tokens and sensitive payloads.
30. Pin/review dependencies, scan vulnerabilities, verify provenance, protect CI permissions and rotate credentials.
31. No. Each protected object/action needs an authorization check.
32. No. JavaScript context needs appropriate encoding or untrusted data should be excluded from executable script.
33. No. CSRF binds request intent to a session; authentication identifies the actor.
34. No. Private addresses can include metadata/internal services and redirects/DNS can change targets.
35. No. Tokens are bearer credentials; log a safe correlation/reference value instead.
36. Object-level/tenant authorization failed.
37. Unique salts and adaptive password-hashing algorithms make offline guessing more expensive; also rotate credentials and assess reuse.
38. Map client options to a strict allowlist of fixed column names and directions.
39. Allowlist destinations, restrict schemes/ports, validate DNS/IP at connection, revalidate redirects and enforce egress filtering.
40. Generate a server-side random name, constrain size/content and store outside the executable web root.
