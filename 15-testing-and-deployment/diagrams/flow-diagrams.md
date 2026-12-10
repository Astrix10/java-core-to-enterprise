# Testing and Deployment — Diagrams

## Maven default lifecycle
```mermaid
flowchart LR
 A[validate] --> B[compile]
 B --> C[test]
 C --> D[package]
 D --> E[verify]
 E --> F[install]
 F --> G[deploy]
```

Invoking a later phase runs earlier phases in order. clean is a separate lifecycle.

## CI quality gate
```mermaid
flowchart TD
 A[Checkout commit] --> B[Install JDK 21 and Maven]
 B --> C[Resolve dependencies]
 C --> D[Compile]
 D --> E[Unit and integration tests]
 E --> F[Static/quality checks]
 F --> G[Package artifact]
 G --> H{All required checks passed?}
 H -- No --> I[Fail pipeline]
 H -- Yes --> J[Publish immutable artifact]
```

## Blue-green deployment
```mermaid
flowchart TD
 A[Build tested release] --> B[Deploy green environment]
 B --> C[Health and smoke checks]
 C --> D{Healthy?}
 D -- No --> E[Keep blue serving traffic]
 D -- Yes --> F[Switch traffic to green]
 F --> G[Observe metrics]
 G --> H{Rollback condition?}
 H -- Yes --> I[Switch back to blue]
 H -- No --> J[Retire blue after confidence window]
```

## Expand/contract database migration
```mermaid
flowchart LR
 A[Expand schema compatibly] --> B[Deploy code supporting old and new]
 B --> C[Backfill/migrate data]
 C --> D[Switch reads/writes]
 D --> E[Remove obsolete schema in later release]
```
