package com.astrix.security;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Demonstrates secure random token generation and non-short-circuit
 * comparison for a security-sensitive token.
 *
 * <p>This is a primitive demonstration only. Production CSRF/session
 * handling also requires token binding, expiry, lifecycle and request policy.</p>
 */
public final class SecurityTokenDemo {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private SecurityTokenDemo() {
    }

    /**
     * Generates a URL-safe token with 256 bits of random input.
     *
     * @return unpadded Base64 URL-safe token
     */
    public static String newToken() {
        byte[] bytes = new byte[32];
        SECURE_RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    /**
     * Compares UTF-8 token bytes with a timing-resistant JDK primitive.
     *
     * @param expected expected token
     * @param supplied client-supplied token
     * @return true when the byte sequences match
     */
    public static boolean matches(String expected, String supplied) {
        if (expected == null || supplied == null) {
            return false;
        }
        return MessageDigest.isEqual(
                expected.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                supplied.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    /**
     * Runs the demonstration.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        String sessionBoundToken = newToken();
        System.out.println("Generated token: " + sessionBoundToken);
        System.out.println("Correct token matches: " + matches(sessionBoundToken, sessionBoundToken));
        System.out.println("Different token matches: " + matches(sessionBoundToken, newToken()));
    }
}
