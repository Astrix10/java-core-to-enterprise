# Internal Working — Java I/O and NIO

## Stream decoding
InputStream reads bytes; a Reader decodes bytes into characters using a Charset and decoder. Character encoding may be stateful and a multibyte character can span multiple byte reads, so decode using a proper reader/decoder rather than casting each byte to char.

## Buffer state
Buffer operations update position and limit. flip switches from writing accumulated data to reading it. compact retains remaining unread bytes and prepares space after them. clear resets metadata but does not zero memory.

## FileChannel
FileChannel reads/writes through buffers and may expose file position, size, truncate, force and transfer operations. Actual performance and direct-I/O behaviour depend on the provider and operating system. A channel may perform a partial read or write; callers must loop until the desired amount is transferred or no progress is possible.

## Selector
A Selector collects readiness notifications for registered selectable channels. Readiness means an operation may make progress without blocking; it does not guarantee that an entire message can be consumed or produced. Non-blocking servers need explicit state for partial request parsing and partial response writes.

## TCP byte-stream semantics
TCP transports ordered bytes, not application messages. Packet boundaries and write-call boundaries are not preserved as a message contract. Application protocols must frame messages and handle incomplete reads, disconnects and timeouts.

## Resource lifecycle
Streams, channels and sockets represent operating-system resources. Deterministic close via try-with-resources prevents descriptor leaks. Stream wrappers may close their underlying stream; document ownership so a resource is not accidentally closed while another component still uses it.
