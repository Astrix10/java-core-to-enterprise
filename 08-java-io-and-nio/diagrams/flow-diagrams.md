# I/O and NIO — Data-Flow Diagrams

## Text file boundary
Bytes on storage -> InputStream or channel -> Charset decoder / Reader -> characters in application -> text processing.

## ByteBuffer state
Write mode --flip()--> Read mode --clear()--> Write mode.
Read mode --compact()--> Write mode with remaining unread bytes moved to the beginning.

## Selector-driven server
Register non-blocking channels -> Selector.select -> inspect selected keys -> read available bytes and update framing state -> write pending bytes and preserve unwritten remainder -> update interest operations -> select again.

## TCP framing
Application message -> length prefix or delimiter -> TCP byte stream -> read bytes incrementally -> reassemble complete message.

TCP does not preserve write boundaries.
