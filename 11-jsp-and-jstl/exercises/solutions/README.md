# Jakarta Pages and JSTL — Solution Guidance

1. Set request attributes in the controller and reference them with explicit EL scope.
2. Use c:forEach with a collection prepared before the forward.
3. Use c:if for a single condition and c:choose for mutually exclusive branches.
4. Use request scope for one render; session only for cross-request state.
5. Validate in controller/service; forward with an error model or redirect after successful POST.
6. Tag files should accept explicit attributes and avoid hidden global state.
7. Expose records or view models with simple accessors; do not pass persistence entities indiscriminately.
8. Log exception details server-side and render only safe correlation information.
9. Static include is resolved during translation; dynamic include dispatches at request time.
10. Move SQL/domain logic to Java services and persistence repositories; keep JSP focused on output.
11. Use context-specific encoding; avoid untrusted data inside script/style contexts.
12. Generate an unpredictable token bound to session, render it in the form and compare securely on POST.
13. Generated servlet code reveals how static template content, EL and tags become output statements/handler calls.
14. Match namespace and implementation versions to the exact container generation.
