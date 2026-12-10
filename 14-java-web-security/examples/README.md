# Java Web Security — JDK Primitives Lab

Source: [SecurityTokenDemo.java](src/com/astrix/security/SecurityTokenDemo.java)

Compile and run with Java 21:

    javac --release 21 -d out src/com/astrix/security/SecurityTokenDemo.java
    java -cp out com.astrix.security.SecurityTokenDemo

The demo uses SecureRandom to create an unpredictable token and MessageDigest.isEqual for comparison. It is a teaching example for token mechanics, not a complete authentication or CSRF framework.

## Experiments
1. Generate multiple tokens and confirm they differ.
2. Test correct, incorrect and truncated token values.
3. Review why a token must be bound to the intended session/request.
4. Add expiry and single-use state in a server-side store.
5. Explain why CORS is not a CSRF defence and why SameSite is only defence-in-depth.

For password storage, use a maintained implementation of Argon2id, scrypt, bcrypt or PBKDF2 with current reviewed parameters. Do not implement a password-hashing primitive yourself.
