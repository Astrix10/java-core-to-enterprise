package com.astrix.io;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Demonstrates safe text file operations and ByteBuffer state transitions.
 */
public final class IoNioDemo {

    private IoNioDemo() {
    }

    /**
     * Runs file and buffer demonstrations.
     *
     * @param args unused command-line arguments
     * @throws IOException if filesystem operations fail
     */
    public static void main(String[] args) throws IOException {
        Path directory = Files.createTempDirectory("java-io-lab-");
        Path source = directory.resolve("message.txt");
        Path copy = directory.resolve("message-copy.txt");

        try {
            String message = "Java NIO — buffers, channels and paths";
            Files.writeString(source, message, StandardCharsets.UTF_8);
            String loaded = Files.readString(source, StandardCharsets.UTF_8);
            System.out.println("Read text: " + loaded);

            try (FileChannel input = FileChannel.open(source, StandardOpenOption.READ);
                 FileChannel output = FileChannel.open(copy,
                         StandardOpenOption.CREATE, StandardOpenOption.WRITE,
                         StandardOpenOption.TRUNCATE_EXISTING)) {
                long transferred = input.transferTo(0, input.size(), output);
                System.out.println("Bytes transferred: " + transferred);
            }

            System.out.println("Copied text: " + Files.readString(copy, StandardCharsets.UTF_8));
            demonstrateBuffer();
        } finally {
            Files.deleteIfExists(copy);
            Files.deleteIfExists(source);
            Files.deleteIfExists(directory);
        }
    }

    private static void demonstrateBuffer() {
        ByteBuffer buffer = ByteBuffer.allocate(16);
        buffer.put((byte) 'J');
        buffer.put((byte) 'V');
        buffer.put((byte) 'M');

        System.out.println("Before flip: position=" + buffer.position()
                + ", limit=" + buffer.limit());

        buffer.flip();
        System.out.println("After flip: position=" + buffer.position()
                + ", limit=" + buffer.limit());

        while (buffer.hasRemaining()) {
            System.out.print((char) buffer.get());
        }
        System.out.println();
        buffer.clear();
        System.out.println("After clear: position=" + buffer.position()
                + ", limit=" + buffer.limit());
    }
}
