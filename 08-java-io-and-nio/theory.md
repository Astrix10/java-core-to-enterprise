# Java I/O, NIO and Networking — Detailed Theory

## 1. Byte streams and character streams
InputStream and OutputStream handle bytes. Reader and Writer handle characters. Use byte streams for binary formats such as images, compressed data and protocol frames. Use character streams for text and choose an explicit charset at the boundary.

A Charset maps between bytes and characters. UTF-8 is a common interoperable choice. The platform default charset can vary by environment; avoid silently depending on it when reading or writing external data.

## 2. Buffering
BufferedInputStream, BufferedOutputStream, BufferedReader and BufferedWriter reduce small underlying I/O operations by batching data in memory. Buffering improves efficiency but does not replace correct resource lifecycle or error handling. Flush when a protocol or durability boundary requires it; closing a writer flushes its buffer as part of close.

## 3. Path and Files
Path represents a filesystem path; it is not the file itself. Paths are interpreted by a FileSystem provider. Files supplies operations such as readString, writeString, copy, move, delete, walk and attributes.

Prefer Path/Files for modern code over legacy File. Use try-with-resources for streams returned from Files.lines, Files.list and Files.walk because they hold resources. Define behaviour for missing paths, permissions, symbolic links and atomic moves. An atomic move may not be supported across providers or filesystems.

## 4. Safe file handling
Validate file names and resolve user-controlled paths against an intended root. Normalize and verify the resulting path remains inside that root; also consider symbolic-link attacks when the directory can be modified by an untrusted actor. Avoid check-then-use patterns where a file can change between validation and opening. Handle partial writes and filesystem failure.

## 5. NIO buffers
A Buffer has capacity, position, limit and mark. In write mode, position advances as data is put. flip() sets the limit to the current position and resets position to zero for reading. clear() resets position and limit for another write cycle; it does not erase the underlying bytes. compact() preserves unread data and shifts it to the beginning for continued writing.

## 6. Channels
A Channel represents a connection to an entity capable of I/O. FileChannel supports file reads/writes, positioning and transfer operations. Channels can transfer data through ByteBuffers. Non-blocking selectable channels can be registered with a Selector.

## 7. Blocking and non-blocking I/O
In blocking I/O, an operation may wait for data or capacity. In non-blocking I/O, a channel can return immediately when it cannot currently make progress. A Selector multiplexes readiness events from registered selectable channels so a thread can manage multiple connections. Correct selector loops must handle selected keys, interest sets, partial reads/writes and channel lifecycle.

## 8. TCP and UDP
TCP provides a reliable, ordered byte stream. It does not preserve application message boundaries: one write may be read in multiple reads, and multiple writes may arrive together. Protocols need framing, such as length prefixes or delimiters.

UDP sends datagrams without TCP's connection-oriented reliability and ordering guarantees. It may suit latency-sensitive or discovery workloads when the application can handle loss, duplication or reordering.

## 9. Socket lifecycle
A ServerSocket binds/listens and accepts client connections. Socket provides input/output streams. Define connection timeouts, read timeouts, maximum concurrent clients, request framing, character encoding and shutdown behaviour. Always close sockets and streams. A server must not trust client-supplied lengths or allocate unbounded buffers.

## 10. Object serialization warning
ObjectInputStream and ObjectOutputStream are Java-native object serialization APIs. Do not deserialize untrusted input. Prefer explicit formats with schemas and validation; if legacy compatibility requires native serialization, apply strict filters and isolate the boundary.

## 11. Performance and observability
Measure throughput, latency, allocation, buffer sizing and system-call behaviour. Large buffers are not always better. Use streaming for large data, backpressure for producers/consumers and bounded queues for asynchronous pipelines.
