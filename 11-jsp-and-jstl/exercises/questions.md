# Jakarta Pages and JSTL — Exercises

## Beginner
1. Render a request attribute with EL and c:out.
2. Iterate a list of topic names using c:forEach.
3. Use c:if and c:choose for conditional status messages.
4. Compare pageScope, requestScope and sessionScope with a small controller.

## Intermediate
5. Build a servlet controller that validates query/form data and forwards to a JSP under WEB-INF.
6. Add a reusable tag file for a simple message panel.
7. Render a collection of immutable records using EL/JSTL.
8. Add a generic error view with a correlation ID and no stack trace.
9. Demonstrate static include and dynamic include, then document when each is evaluated.

## Advanced
10. Refactor a JSP containing scriptlets, direct SQL and mutable declarations into controller/service/view layers.
11. Review output encoding for HTML text, attributes, URLs and JavaScript contexts.
12. Add a CSRF token to a state-changing form and verify it server-side.
13. Inspect generated servlet source and relate it to JSP directives and tags.
14. Deploy the WAR to a compatible container and record Pages/JSTL versions.

## Acceptance criteria
- No Java scriptlets for business logic.
- Controller prepares the model.
- Use EL and JSTL for presentation.
- Keep JSPs under WEB-INF.
- Encode output by context and protect state-changing requests.
