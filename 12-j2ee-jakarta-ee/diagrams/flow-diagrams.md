# Jakarta EE — Platform and Persistence Diagrams

## Container architecture
Application components -> CDI container / web container / persistence provider / transaction manager -> JDBC driver / database and messaging resources.

## CDI injection lifecycle
```mermaid
flowchart TD
 A[Discover bean] --> B[Resolve injection by type and qualifier]
 B --> C[Create contextual instance]
 C --> D[Inject dependencies]
 D --> E[Invoke lifecycle callback]
 E --> F[Business method invocation]
 F --> G[Destroy at context end]
```

## JPA entity lifecycle
```mermaid
stateDiagram-v2
 [*] --> New
 New --> Managed: persist
 Managed --> Detached: detach / clear / close
 Detached --> Managed: merge returns managed copy
 Managed --> Removed: remove
 Removed --> [*]: transaction commit
```

## Transaction boundary
```mermaid
flowchart TD
 A[Container begins or joins transaction] --> B[Component executes]
 B --> C[Persistence context flushes]
 C --> D{Rollback-only or failure?}
 D -- No --> E[Commit resources]
 D -- Yes --> F[Rollback resources]
 E --> G[Return result]
 F --> H[Propagate failure]
```
