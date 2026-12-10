# Java Web Security — Threat and Control Diagrams

## Authentication and authorization
```mermaid
flowchart TD
 A[Incoming request] --> B[Authenticate identity]
 B --> C{Identity valid?}
 C -- No --> D[401 response]
 C -- Yes --> E[Authorize action on target object]
 E --> F{Allowed?}
 F -- No --> G[403 or policy-safe denial]
 F -- Yes --> H[Execute operation]
```

## CSRF protection
```mermaid
sequenceDiagram
 participant U as User browser
 participant S as Application
 U->>S: Request form
 S-->>U: Form with unpredictable CSRF token
 U->>S: POST with session cookie and CSRF token
 S->>S: Compare token and verify request context
 S-->>U: Accept or reject
```

## SQL injection prevention
```mermaid
flowchart LR
 A[SQL structure] --> C[PreparedStatement]
 B[Untrusted value] --> D[Bound parameter]
 C --> E[Database parses structure]
 D --> F[Database treats value as data]
 E --> G[Execute safely parameterized statement]
 F --> G
```

## File upload boundary
```mermaid
flowchart TD
 A[Client upload] --> B[Enforce request/file size]
 B --> C[Inspect actual content and allowlist]
 C --> D[Generate server-side filename]
 D --> E[Store outside executable web root]
 E --> F[Authorize downloads]
```
