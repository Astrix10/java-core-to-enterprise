# Jakarta Servlets — Solution Guidance

1. Read the parameter once, validate length/format and set response content type/encoding before obtaining the writer.
2. RequestDispatcher.forward preserves the current request/response and cannot be used after response commitment.
3. Store a request-local ID as an attribute; set a response header before chain invocation where possible.
4. Call getSession(false) and invalidate the returned session if present; redirect to a safe destination.
5. Validate body size, type and domain constraints. Return a client error for invalid input rather than a stack trace.
6. Keep listener actions bounded and lifecycle-safe; clean up only resources the application owns.
7. Enforce maximum sizes, generate identifiers, inspect content and store outside the web root.
8. HttpOnly limits script access; Secure requires HTTPS; SameSite mitigates some cross-site request contexts but does not replace CSRF design.
9. Redirect creates a fresh browser request; request attributes do not survive automatically.
10. Define a single owner for async completion; handle timeout/error and prevent double writes/completion.
11. Keep request data local or request-scoped and shared services immutable/thread-safe.
12. Make correlation context available early; authentication precedes authorization; logging should observe outcomes without exposing secrets.
13. Resolve against a trusted storage root, normalize and verify containment, and account for symlink/TOCTOU threats.
14. Build the WAR and test against a matching container; do not assume a different Servlet namespace is binary compatible.
