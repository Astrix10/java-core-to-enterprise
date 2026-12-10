# Java I/O and NIO — Exercises

## Beginner
1. Read a UTF-8 text file with Files.readString and write a normalized copy.
2. Copy a binary file using buffered streams and try-with-resources.
3. Trace ByteBuffer position and limit after put, flip, get and compact.
4. List a directory with Files.list and close the returned stream.

## Intermediate
5. Copy a large file with FileChannel, handling partial transfer and reporting byte counts.
6. Build a length-prefixed message encoder/decoder with a maximum payload size.
7. Write a TCP echo server using ServerSocket with explicit socket timeout and resource closure.
8. Validate a user-controlled path against a storage root and document symlink assumptions.
9. Convert bytes to text with a CharsetDecoder and define malformed-input behaviour.

## Advanced
10. Implement a selector-based echo server with non-blocking SocketChannel, partial read/write state and bounded buffers.
11. Add backpressure when outbound buffers exceed a configured limit.
12. Compare buffered streams and channel-based copying on large files with repeatable measurements.
13. Design a network protocol handling disconnects, incomplete frames and invalid lengths.
14. Write an I/O resource ownership map for a multi-layer application.

## Acceptance criteria
- Use explicit charset for text.
- Bound buffers and externally supplied lengths.
- Handle partial reads/writes.
- Close all resources deterministically.
- Explain readiness versus message completeness.
