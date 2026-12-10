package com.astrix.advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Demonstrates selected Advanced Core Java features using Java 21 APIs.
 */
public final class AdvancedCoreDemo {

    private AdvancedCoreDemo() {
        // Utility class; prevent instantiation.
    }

    /**
     * A validated value object. Records provide value-oriented equality,
     * but their immutability is shallow when components are mutable.
     *
     * @param code external customer code
     */
    public record CustomerCode(String code) {
        public CustomerCode {
            if (code == null || code.isBlank()) {
                throw new IllegalArgumentException("code must not be blank");
            }
            code = code.strip().toUpperCase();
        }
    }

    /** A deliberately closed set of supported message types. */
    public sealed interface Message permits EmailMessage, SmsMessage {
        String destination();
        String body();
    }

    /** Email message value. */
    public record EmailMessage(String destination, String body) implements Message {
        public EmailMessage {
            requireText(destination, "destination");
            requireText(body, "body");
        }
    }

    /** SMS message value. */
    public record SmsMessage(String destination, String body) implements Message {
        public SmsMessage {
            requireText(destination, "destination");
            requireText(body, "body");
        }
    }

    /**
     * Returns a shallow, unmodifiable snapshot of supplied values.
     *
     * @param source values to copy
     * @param <T> element type
     * @return unmodifiable list containing the source elements
     */
    public static <T> List<T> snapshot(List<? extends T> source) {
        Objects.requireNonNull(source, "source");
        return List.copyOf(source);
    }

    /**
     * Adds values to a destination capable of consuming String.
     *
     * @param destination consumer list
     * @param values values to append
     */
    public static void appendNames(List<? super String> destination, String... values) {
        Objects.requireNonNull(destination, "destination");
        for (String value : values) {
            destination.add(Objects.requireNonNull(value, "value"));
        }
    }

    private static void requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
    }

    /**
     * Runs the demonstration.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        String first = new String("java");
        String second = new String("java");
        System.out.println("Content equality: " + first.equals(second));
        System.out.println("Same reference: " + (first == second));

        CustomerCode code = new CustomerCode("  c-102  ");
        System.out.println("Normalized record: " + code);

        List<String> names = new ArrayList<>();
        appendNames(names, "Ada", "Grace");
        List<CharSequence> copied = snapshot(names);
        System.out.println("Snapshot: " + copied);

        Message message = new EmailMessage("learner@example.test", "Chapter complete");
        String description = switch (message) {
            case EmailMessage email -> "Email to " + email.destination();
            case SmsMessage sms -> "SMS to " + sms.destination();
        };
        System.out.println(description);

        try (DemoResource resource = new DemoResource("lab-resource")) {
            resource.use();
        }
    }

    /** Simple resource used to demonstrate deterministic cleanup. */
    private static final class DemoResource implements AutoCloseable {
        private final String name;

        private DemoResource(String name) {
            this.name = name;
            System.out.println("open " + name);
        }

        private void use() {
            System.out.println("use " + name);
        }

        @Override
        public void close() {
            System.out.println("close " + name);
        }
    }
}
