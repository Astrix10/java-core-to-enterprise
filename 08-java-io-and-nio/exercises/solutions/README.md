# Java I/O and NIO — Solution Guidance

1. Use Files.readString/writeString with StandardCharsets.UTF_8 and decide newline normalization explicitly.
2. Use buffered streams for byte-preserving copy; wrap resources in try-with-resources.
3. Record capacity, position and limit after each operation. Remember clear does not erase.
4. Use try (Stream<Path> paths = Files.list(directory)) and consume within the resource scope.
5. Loop until transfer completes or no progress can be made; handle provider limitations and partial writes.
6. Validate the protocol length, reject values above a configured cap, then read exactly that many bytes.
7. Accept clients in a controlled loop, configure timeouts, parse framing and close sockets.
8. Resolve and normalize against a trusted root. Where attackers can mutate directories, account for symlinks and TOCTOU risk.
9. Configure malformed/unmappable input actions (REPORT, REPLACE or IGNORE) based on an explicit data-quality policy.
10. Maintain per-connection input/output buffers and parser state; register OP_WRITE only while output remains.
11. Apply a maximum queued-byte budget and pause reads or reject work when downstream cannot keep up.
12. Use identical files, storage and cache conditions with a benchmark methodology; avoid one-off timings.
13. Frame messages explicitly and treat EOF before frame completion as truncation.
14. Document which layer owns each stream/socket/channel and which layer is responsible for close.
