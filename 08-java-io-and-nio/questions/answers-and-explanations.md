# Java I/O and NIO — Answers and Explanations

1. InputStream handles bytes; Reader handles characters decoded through a charset.
2. Use byte streams for binary data and protocols that define raw bytes.
3. Default charset may vary across environments; an explicit charset makes the external data contract deterministic.
4. Buffering batches smaller operations and reduces calls to the underlying source or sink.
5. Path represents a filesystem path interpreted by a filesystem provider.
6. Files provides modern operations for reading, writing, copying, walking and querying paths.
7. It deterministically closes resources on normal and exceptional exits.
8. A Buffer is typed storage with capacity, position, limit and mark state.
9. flip sets limit to current position and resets position to zero, switching from write to read mode.
10. A Socket provides a TCP connection endpoint with input and output streams.
11. File is a legacy abstract pathname API; Path/Files is the modern provider-based API with richer operations.
12. Capacity is fixed storage size; position is the next read/write index; limit bounds the current operation.
13. clear resets position/limit for writing without erasing bytes; compact preserves unread data and moves it to the beginning.
14. A Channel represents an I/O connection and often transfers data using buffers.
15. A Selector multiplexes readiness events for registered selectable channels.
16. Blocking operations may wait; non-blocking operations return promptly when no progress is currently possible.
17. The operating system/provider may transfer only part of the requested data; callers must loop and preserve state.
18. TCP is a byte stream and does not preserve write boundaries or application messages.
19. TCP provides reliable ordered stream semantics; UDP sends datagrams without those TCP guarantees.
20. They may hold directory handles or other resources and return streams that must be closed.
21. A decoder maintains state across byte chunks so multibyte characters split between reads are decoded correctly.
22. The server must retain unsent bytes and buffer position until subsequent writable readiness events.
23. Readiness means some progress may be possible, not that the whole frame/message has arrived.
24. Path traversal occurs when input such as ../ escapes a permitted root directory.
25. A normalized path may still resolve through a symbolic link outside the intended root; threat model and directory ownership matter.
26. Unbounded lengths can trigger memory exhaustion or disproportionate resource consumption.
27. Backpressure slows or rejects upstream production when downstream capacity is constrained.
28. Heap buffers are GC-managed; direct buffers may use native memory and reduce copying in some paths but have allocation/cleanup costs.
29. It waits for readiness across channels and processes selected keys in one event loop, avoiding one blocked thread per connection.
30. Deserialization can create unexpected object graphs and gadget execution paths. Use schema-based formats and validation.
31. position becomes zero and limit becomes three.
32. No. It resets metadata only.
33. Yes. TCP is a stream; reads can return partial data.
34. No. A channel write may be partial; loop while bytes remain and progress is made.
35. No. UTF-8 uses one to four bytes per Unicode code point.
36. Stream through buffered streams or use FileChannel transfer operations and bounded buffers.
37. Reject it before allocation if it exceeds a configured maximum; validate integer overflow and resource budgets too.
38. A default charset mismatch may exist; standardize UTF-8 at the boundary.
39. Readable means some data may be available. Maintain parser state and read incrementally until no progress or a complete frame is assembled.
40. Resolve against an allowed root, normalize, verify containment and consider symlink races; avoid check-then-use when untrusted parties can alter the directory.
