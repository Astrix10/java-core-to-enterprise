# Jakarta Pages and JSTL — Question Bank

## Beginner
1. What is JSP and what problem does it solve?
2. What happens to JSP source before it executes?
3. What is a JSP directive?
4. What is Expression Language?
5. Name common JSP scopes.
6. What is JSTL?
7. What does c:forEach do?
8. Why should scriptlets be avoided?
9. What is a JSP implicit object?
10. What is the difference between a JSP and a servlet?

## Intermediate
11. Explain translation, compilation and execution lifecycle.
12. Compare static include and dynamic include.
13. What is the difference between requestScope and sessionScope?
14. How does EL resolve an unqualified variable?
15. What is c:out used for?
16. What role does the controller play in MVC?
17. Why are JSP views placed under WEB-INF?
18. How can a JSP render a collection?
19. What is the Jakarta JSTL tag URI?
20. How does JSP relate to servlet lifecycle?

## Advanced
21. Why are JSP declarations dangerous for request-specific state?
22. Why does HTML escaping not solve every output-encoding problem?
23. What happens when a JSP is modified after it has been compiled?
24. How should errors be rendered without exposing stack traces?
25. What is the difference between request-time include and forward?
26. Why should a JSP not query a database?
27. How do legacy javax JSP applications differ from Jakarta Pages?
28. How would you avoid a session-scope memory growth problem?
29. How should CSRF tokens be rendered and verified?
30. What does the container manage for a JSP page?

## Output and reasoning
31. Does an EL value have to come from a JavaBean?
32. Do request attributes automatically survive an HTTP redirect?
33. Does a translation-time include execute another servlet?
34. Can a client directly access a JSP under WEB-INF?
35. Does JSTL replace the need for controller-side validation?

## Scenario-based
36. A JSP contains scriptlets that query the database. How would you refactor it?
37. A page shows stale data from another request. Which scope misuse could cause it?
38. An untrusted comment is rendered in a script tag. What output encoding is required?
39. A JSP fails because a tag library URI is unknown. Which compatibility items should be checked?
40. A response needs a shared header/footer. Compare static include, dynamic include and tag files.
