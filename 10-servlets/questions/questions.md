# Jakarta Servlets — Question Bank

## Beginner
1. What problem does a servlet solve?
2. What is the servlet container responsible for?
3. What are init, service and destroy?
4. What is the difference between GET and POST?
5. What is HttpServletRequest?
6. What is HttpServletResponse?
7. Distinguish request parameter and request attribute.
8. What is a RequestDispatcher?
9. What is a session?
10. What is a filter?

## Intermediate
11. Can a servlet handle concurrent requests?
12. Why should request data not be stored in servlet instance fields?
13. Compare forward and redirect.
14. Distinguish request, session and application scope.
15. Explain cookies versus server-side session state.
16. What does a filter chain do?
17. What are servlet listeners?
18. Why must response encoding be set before getWriter?
19. Explain multipart configuration and upload validation.
20. What is asynchronous servlet processing?

## Advanced
21. Explain servlet lifecycle and who invokes each callback.
22. Why is synchronizing doGet generally a poor fix for shared mutable fields?
23. What does response commitment mean?
24. What happens to request attributes after a redirect?
25. How should session fixation be mitigated?
26. Why is client-provided upload MIME type untrusted?
27. What is the difference between a Servlet container and a full Jakarta EE server?
28. Explain javax.servlet to jakarta.servlet migration.
29. How should async timeout and completion be coordinated?
30. What is the risk of starting unmanaged threads in init?

## Output and reasoning
31. Does a redirect keep the same request object?
32. Can a filter stop the chain from reaching a servlet?
33. Are servlet instance fields shared between requests handled by the same instance?
34. Is GET inherently safe and idempotent by HTTP semantics?
35. Does Tomcat provide the entire Jakarta EE platform?

## Scenario-based
36. Two users see each other's request-specific data. What servlet design issue may exist?
37. A response is redirected after its writer has flushed. What is the concern?
38. A file upload can overwrite server files. What validation and storage rules are missing?
39. A session identifier remains the same after login. What security control should be applied?
40. A filter fails to call chain.doFilter. What behaviour does that create?
