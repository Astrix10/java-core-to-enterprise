# Jakarta Pages — Lifecycle and MVC Diagrams

## JSP lifecycle
```mermaid
flowchart TD
 A[JSP source] --> B[Translation to servlet source]
 B --> C[Compilation]
 C --> D[Load generated servlet]
 D --> E[Servlet lifecycle]
 E --> F[Render request]
```

## MVC rendering path
```mermaid
flowchart LR
 A[HTTP request] --> B[Controller servlet]
 B --> C[Validate and invoke service]
 C --> D[Build view model/request attributes]
 D --> E[Forward to WEB-INF JSP]
 E --> F[EL and JSTL render output]
 F --> G[HTTP response]
```

## Scope lifetime
```mermaid
flowchart TD
 A[Page scope] --> B[One JSP evaluation]
 C[Request scope] --> D[One request dispatch chain]
 E[Session scope] --> F[Multiple requests in a session]
 G[Application scope] --> H[Web application lifetime]
```
