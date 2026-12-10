# Java Web Security

**Baseline:** Java 21 LTS. **Prerequisites:** Core Java, Servlets, JDBC and web-service fundamentals.

This chapter applies security engineering to Java web applications and services. It uses established platform APIs and defensive patterns; it does not teach custom cryptography.

## Learning outcomes
- Distinguish authentication, authorization and session management.
- Protect credentials and sessions.
- Prevent injection, XSS, CSRF, path traversal and SSRF.
- Configure secure transport, headers, cookies and secret handling.
- Apply object-level authorization and least privilege.
- Understand XML/serialization risks and dependency/supply-chain controls.
- Build a threat model and a practical security review.

## Study sequence
1. Read [theory](theory.md) and [security internals](internal-working.md).
2. Review [attack and defence diagrams](diagrams/flow-diagrams.md).
3. Run the [JDK security-primitives lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then review [answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Security principle
Prefer platform/provider security mechanisms and audited libraries. Never invent password hashing, encryption, token signing or certificate-validation algorithms. Keep secrets out of source control and logs.

## Completion checklist
- [ ] Separate authentication from authorization.
- [ ] Apply object-level checks to every protected resource.
- [ ] Prevent SQL injection with parameter binding.
- [ ] Apply context-aware output encoding and CSRF protection.
- [ ] Secure cookies and rotate session IDs after login.
- [ ] Validate uploads, paths, URLs and XML input.
- [ ] Use TLS and a documented secret-management process.
