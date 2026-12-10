# Java I/O and NIO — Interview Preparation

## 60-second overview
Java I/O has byte streams for binary data and character streams for text decoding. I use Path and Files for modern file operations, explicit charsets at text boundaries, buffering for throughput and try-with-resources for deterministic cleanup. NIO adds buffers, channels and selectors. A ByteBuffer's position and limit control read/write state. Non-blocking servers must handle partial reads and writes because TCP is a byte stream, not a message protocol.

## High-value distinctions
- InputStream/OutputStream vs Reader/Writer.
- File vs Path/Files.
- Buffer flip vs clear vs compact.
- Stream I/O vs channels.
- Blocking vs non-blocking I/O.
- TCP byte stream vs UDP datagrams.
- Readiness vs complete-message availability.
- Heap vs direct buffers.
- Normalized path vs symlink-safe path validation.

## Answer pattern
Identify the data boundary → choose byte/character abstraction → describe buffering and resource ownership → explain partial I/O/framing → state validation and backpressure requirements.
