# Java I/O and NIO — Practical Lab

Source: [IoNioDemo.java](src/com/astrix/io/IoNioDemo.java)

Compile and run from PowerShell:

    javac --release 21 -d out src/com/astrix/io/IoNioDemo.java
    java -cp out com.astrix.io.IoNioDemo

The demo creates a temporary directory and removes its files afterwards.

## Experiments
1. Change the charset to UTF-16 and inspect the bytes written.
2. Replace readString with a buffered line-oriented reader.
3. Use ByteBuffer.compact after partially consuming a buffer.
4. Extend the lab to copy a large file with FileChannel and handle partial transfers.
5. Design a length-prefixed TCP message format. Explain why one read is not one message.

Never allocate a buffer directly from an untrusted network length without validation and a configured maximum.
