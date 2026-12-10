# Web Services — Protocol Diagrams

## REST processing path
```mermaid
flowchart TD
 A[HTTP request] --> B[URI and method matching]
 B --> C[Request filters]
 C --> D[MessageBodyReader]
 D --> E[Resource method]
 E --> F[Application service]
 F --> G[Response or exception]
 G --> H[Exception mapper / response filters]
 H --> I[MessageBodyWriter]
 I --> J[HTTP response]
```

## Retry ambiguity
```mermaid
sequenceDiagram
 participant C as Client
 participant S as Service
 participant DB as Database
 C->>S: POST create payment with idempotency key
 S->>DB: persist command and result
 DB-->>S: commit
 S--xC: response lost
 C->>S: retry same key
 S->>DB: find prior command result
 DB-->>S: prior result
 S-->>C: same logical result
```

## SOAP message
```mermaid
flowchart TD
 A[SOAP XML Envelope] --> B[Optional Header]
 A --> C[Body]
 C --> D[Operation request]
 D --> E[Service operation]
 E --> F[Operation response or SOAP Fault]
```
