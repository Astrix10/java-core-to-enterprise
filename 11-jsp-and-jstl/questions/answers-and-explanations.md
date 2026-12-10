# Jakarta Pages and JSTL — Answers and Explanations

1. JSP is a server-side template technology that generates dynamic responses on top of the servlet model.
2. It is translated into servlet source, compiled, loaded and invoked by the container.
3. A directive configures translation, such as page, include or taglib.
4. EL accesses scoped values and properties in a concise expression language.
5. Page, request, session and application.
6. Standard tag libraries provide reusable presentation tags for iteration, conditions, formatting and related tasks.
7. It iterates over a collection or range and evaluates the tag body.
8. Scriptlets mix Java application logic into a view and make separation, testing and maintenance harder.
9. A container-provided object such as request, response, session or application, exposed to JSP/EL.
10. A servlet is a Java request-handling component; JSP is a template translated into a servlet.
11. JSP source is translated to servlet source, compiled and executed under the servlet lifecycle.
12. Static include combines source during translation; dynamic include dispatches at request time.
13. Request scope lasts one request; session scope spans related requests.
14. EL searches scopes according to its resolution order; explicit scope avoids ambiguity.
15. c:out writes a value and escapes XML/HTML-sensitive characters by default in normal usage.
16. The controller validates input, invokes services and prepares data for a view.
17. WEB-INF prevents direct client URL access; the controller dispatches internally.
18. Use c:forEach over a collection prepared by the controller.
19. Jakarta Standard Tag Library uses URIs such as jakarta.tags.core.
20. The generated servlet class is managed by the servlet container.
21. Declarations become members of the generated servlet instance and may be shared across concurrent requests.
22. HTML text/attribute contexts differ from JavaScript, CSS and URL contexts; use context-specific encoding.
23. The container may detect the modification and translate/compile again; exact behaviour is container-specific.
24. Show a generic error message and correlation reference; log diagnostics server-side.
25. Forward transfers control internally; include inserts another resource's output into the current response.
26. It couples persistence to presentation, complicates tests and violates separation of concerns.
27. Jakarta Pages uses jakarta.* namespaces and modern tag URIs; older Java EE uses javax.* and older taglib names.
28. Store only necessary small state in session, expire it, remove obsolete attributes and avoid large object graphs.
29. Generate unpredictable tokens, bind to session/form context, render safely and verify on every state-changing request.
30. Translation, compilation, class loading, servlet lifecycle and request invocation.
31. No. EL can access maps, lists, arrays, scoped attributes and bean properties.
32. No. Redirect creates a new request.
33. No. A static include is processed at JSP translation time.
34. No. WEB-INF content is not directly served to clients by the web container.
35. No. Validation and authorization must happen in controller/service logic; the view is not a security boundary.
36. Move database access to a service/repository and pass a display model to JSP via request attributes.
37. Mutable session/application scope may be holding data that should be request-scoped.
38. Use context-specific JavaScript encoding or avoid placing untrusted values in executable script; HTML escaping is not enough.
39. Check Pages/JSTL versions, taglib URI, API namespace and container-provided/runtime library versions.
40. Static include is translation-time; dynamic include executes at request time; tag files package reusable tag behaviour.
