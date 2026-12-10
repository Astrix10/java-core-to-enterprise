# Java Web Security — Question Bank

## Beginner
1. Distinguish authentication and authorization.
2. What is least privilege?
3. What is a session identifier?
4. Why should passwords not be stored in plaintext?
5. What is SQL injection?
6. What is XSS?
7. What is CSRF?
8. What is the Secure cookie attribute?
9. What is HTTPS/TLS protecting?
10. What is a security token?

## Intermediate
11. What is object-level authorization?
12. Explain session fixation.
13. Why rotate a session ID after login?
14. Why does PreparedStatement prevent value-based SQL injection?
15. Why are SQL identifiers not bindable values?
16. Explain context-specific output encoding.
17. Why does CORS not replace CSRF protection?
18. What is Content Security Policy?
19. Explain path traversal prevention.
20. What is SSRF?

## Advanced
21. What properties should a password-hashing scheme provide?
22. Explain salts and adaptive work factors.
23. Why is a fast SHA-256 digest insufficient for password storage?
24. Why can a signed JWT still be unsafe to trust?
25. Explain SameSite cookie limitations.
26. How can DNS rebinding affect SSRF controls?
27. What is XXE?
28. Why are file upload MIME headers untrusted?
29. How should security events be logged safely?
30. What controls reduce software supply-chain risk?

## Output and reasoning
31. Does a successful authentication imply authorization for every resource ID?
32. Is HTML escaping sufficient for untrusted text inserted into JavaScript?
33. Does a CSRF token replace authentication?
34. Does a private network address make an outbound URL safe?
35. Should logs contain bearer tokens for debugging?

## Scenario-based
36. A user changes an order ID in a URL and sees another tenant's order. What control failed?
37. A password database is leaked. Which password storage properties reduce offline cracking risk?
38. A JSON field is copied directly into a SQL order-by clause. How should it be handled?
39. A server fetches a user-supplied URL and can reach cloud metadata endpoints. What mitigations are needed?
40. An upload writes to a path using the user's filename. What is the safer design?
