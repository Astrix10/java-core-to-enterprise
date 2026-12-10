# Web Services — Question Bank

## Beginner
1. What is a web service?
2. What does REST stand for and what are its key constraints?
3. What is a resource URI?
4. What is the difference between GET and POST?
5. What does idempotent mean?
6. What is content negotiation?
7. What is a Jakarta REST resource?
8. What is a SOAP envelope?
9. What is WSDL?
10. What is XML Schema?

## Intermediate
11. Compare PUT and PATCH.
12. What is the difference between 401 and 403?
13. Explain 201 Created and the Location header.
14. What do @Path, @GET and @Produces do?
15. What is an ExceptionMapper?
16. Compare Content-Type and Accept.
17. Explain pagination and cursor pagination.
18. What are ETag and If-None-Match?
19. Why can a timeout create retry ambiguity?
20. What is a SOAP Fault?

## Advanced
21. How should an idempotency-key contract behave?
22. Why should APIs return DTOs rather than persistence entities?
23. Why is a JSON-over-HTTP endpoint not necessarily RESTful?
24. Explain provider selection in Jakarta REST.
25. How does SOAP bind messages to operations?
26. What is the difference between WSDL and XSD?
27. Why is unbounded pagination a reliability issue?
28. Explain backward-compatible API evolution.
29. What is XXE and how can it be prevented?
30. Why must service timeouts and retries be coordinated with transaction semantics?

## Output and reasoning
31. Is PUT idempotent by HTTP semantics?
32. Does TCP/HTTP guarantee a POST is processed exactly once?
33. Does Accept describe the request body's format?
34. Is 304 a response that normally contains a full representation body?
35. Does a client timeout prove the server operation was rolled back?

## Scenario-based
36. A payment POST times out and the client retries. How do you prevent duplicate payment?
37. A REST API exposes an entity directly and a lazy collection fails during serialization. How would you redesign it?
38. A request uses an unsupported content type. What status should be considered?
39. A SOAP endpoint accepts untrusted XML. What parser and size controls are necessary?
40. A list endpoint returns millions of records. Design a bounded pagination contract.
