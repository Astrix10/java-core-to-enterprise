# Servlets — Lifecycle and Request Diagrams

## Servlet lifecycle
```mermaid
flowchart TD
 A[Container loads class] --> B[Create servlet instance]
 B --> C[init once]
 C --> D[service per request]
 D --> E[doGet / doPost / other handler]
 E --> D
 C --> F[destroy before removal]
```

## Request pipeline
```mermaid
flowchart TD
 A[HTTP request] --> B[Container URL mapping]
 B --> C[Filter 1]
 C --> D[Filter 2]
 D --> E[Servlet]
 E --> F[Response]
 F --> G[Container commits HTTP response]
```

## Scope lifetime
```mermaid
flowchart LR
 A[Request attributes] --> B[One request and forwards]
 C[Session attributes] --> D[Multiple requests in a session]
 E[Context attributes] --> F[Application lifetime]
```

A servlet instance is commonly shared across concurrent requests. Request-specific mutable values do not belong in servlet instance fields.
