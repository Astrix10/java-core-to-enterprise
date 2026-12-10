# Jakarta Servlets — Interview Preparation

## 60-second overview
A servlet is a container-managed Java component for HTTP request handling. The container creates and initializes the servlet, calls service for incoming requests and eventually destroys the instance. Because requests can be processed concurrently by the same instance, I keep request data local rather than in mutable servlet fields. I use filters for cross-cutting concerns, request/session/context scopes deliberately, and manage response encoding, session security and uploads carefully.

## High-value distinctions
- Servlet vs servlet container.
- init/service/destroy lifecycle.
- Request parameters vs attributes.
- Forward vs redirect.
- Request vs session vs application scope.
- Filter vs listener.
- Servlet instance concurrency.
- Servlet container vs full Jakarta EE server.
- javax.servlet vs jakarta.servlet.

## Answer pattern
Explain the HTTP/container boundary → name the lifecycle callback → describe request state ownership → add security and concurrency caveats → state deployment compatibility.
