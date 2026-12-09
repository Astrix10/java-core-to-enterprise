# Lab 6 — Compilation Success vs Runtime Failure

## Purpose
A program can be valid Java source and compile successfully, yet fail while it is executing. This lab makes that distinction observable.

## Compile for Java 21
From this folder:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac --release 21 -d out src/com/example/failure/RuntimeFailureDemo.java
```

Compilation should succeed because the source is valid Java.

## Run

```powershell
java -cp out com.example.failure.RuntimeFailureDemo
```

The process exits with a non-zero status and displays output similar to:

```text
Application started.
About to perform integer division.
Exception in thread "main" java.lang.ArithmeticException: / by zero
```

The stack-trace line number and formatting can vary by compiler/runtime.

## Why compilation succeeds
The expression `10 / divisor` is legal Java. The compiler checks syntax and types; it does not generally execute every possible runtime path. At runtime, the divisor's value is zero, so integer division throws `ArithmeticException`.

| Compile-time failure | Runtime failure |
|---|---|
| Detected while compiling source | Occurs while the program executes |
| Compiler reports a diagnostic | Runtime reports an exception or error |
| Invalid source prevents successful class-file generation | Valid class files can exist before the failing operation |
| Example: missing semicolon | Example: integer division by zero |

## Experiments
1. Change `divisor` from `0` to `2`. Predict and verify the result.
2. Remove a semicolon and compile again. Compare the compiler diagnostic with the runtime stack trace.
3. Explain why the compiler does not generally execute every possible runtime path.
4. Identify the exception type and the statement that causes it.
