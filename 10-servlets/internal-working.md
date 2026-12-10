# Internal Working — Servlet Container

## Request dispatch pipeline
The container accepts a network request, parses HTTP, selects a web application context and maps the request path to filters and a servlet. It constructs request/response abstractions, invokes the filter chain, then calls the target servlet. Response wrappers may buffer output; the container commits headers/body when flushed, buffer overflow occurs or processing completes.

## Servlet instance and concurrency
A servlet is commonly instantiated once per declared servlet definition and can be called concurrently by multiple container threads. Synchronizing every servlet method is usually a throughput mistake. Request-specific state belongs in local variables. Shared collaborators must define their own concurrency guarantees.

## Lifecycle
init establishes instance-level resources; service dispatches each incoming request; destroy allows cleanup before the instance is discarded. The container controls when lifecycle callbacks occur. Do not start unmanaged background threads in init unless lifecycle and shutdown are explicitly integrated.

## Sessions
A container associates a client with a session identifier, commonly via a cookie. Session state is server-side, while the identifier is presented by the client. Session replication, persistence and clustering are container-specific. Treat session values and identifiers as security-sensitive.

## Async request processing
An asynchronous request detaches completion from the original request thread. The container still owns the asynchronous lifecycle. Completion, timeout and error callbacks must coordinate so the response is not written or completed multiple times.

## Compatibility
Servlet API namespace changed from javax.servlet to jakarta.servlet at the Jakarta EE 9 transition. Servlet 6.1 is the Jakarta EE 11 API. Tomcat 11 implements Servlet 6.1 and Pages 4.0; Tomcat remains a web-container subset rather than a complete Jakarta EE platform server.
