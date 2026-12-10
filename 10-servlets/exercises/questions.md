# Jakarta Servlets — Exercises

## Beginner
1. Implement a GET servlet that reads an optional query parameter and returns UTF-8 plain text.
2. Add a request attribute and forward to another server-side resource.
3. Add a filter that assigns a correlation ID and response header.
4. Implement a logout endpoint that invalidates the session.

## Intermediate
5. Add a POST endpoint with server-side validation and appropriate status codes.
6. Implement a listener that records context initialization and destruction.
7. Configure multipart upload with size limits and random server-generated file names.
8. Add secure cookie attributes and explain deployment requirements for Secure.
9. Demonstrate redirect-after-POST and compare request attribute behaviour.

## Advanced
10. Implement an asynchronous servlet with timeout, error and completion handling.
11. Review a servlet with shared mutable fields and redesign its state boundaries.
12. Design filter ordering for correlation ID, authentication, authorization and logging.
13. Add a safe download endpoint that prevents path traversal.
14. Produce a WAR and deploy to the target container, recording exact API/container versions.

## Acceptance criteria
- Request state is not stored in servlet instance fields.
- Validate all client input.
- Set content type and charset before writing.
- Secure sessions and uploaded content.
- Handle exceptional/async lifecycle paths.
