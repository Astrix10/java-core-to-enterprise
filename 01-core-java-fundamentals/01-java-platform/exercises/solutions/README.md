# Chapter 1 — Exercise Solutions

These are reference solutions. Attempt the exercises in [questions.md](../questions.md) first, then compare your work. Small variations are acceptable when they satisfy the requirements.

## Exercise 1 — First application

See [Main.java](../../examples/Main.java). It includes a class-level Javadoc comment, a documented `main` method, and a startup banner.

## Exercise 2 — Compile and launch manually

From the folder containing `Main.java`:

```powershell
javac Main.java
java Main
```

Expected result: compilation creates `Main.class`; the launcher executes class `Main`. The class-name form does not include the `.class` extension.

## Exercise 3 — Inspect bytecode

```powershell
javap -c Main
```

The output shows instructions for loading string constants, retrieving `System.out`, invoking print methods, and returning from `main`. Instruction offsets and exact bytecode may differ with source changes and compiler versions.

## Exercise 4 — Command-line arguments

See [CommandLineArguments.java](../../examples/CommandLineArguments.java).

Compile and run:

```powershell
javac CommandLineArguments.java
java CommandLineArguments
java CommandLineArguments alpha
java CommandLineArguments alpha 21
```

The program prints the number of arguments and each argument with its index. All supplied values are strings, including `21`.

## Exercise 5 — Environment report

Run:

```powershell
java --version
javac --version
jshell --version
```

Record the complete output and the JDK installation selected by the terminal. A team should agree on a Java release so that source/API usage and generated class-file versions are predictable.

## Exercise 6 — Class name and filename

Create `ExpenseTracker.java` containing:

```java
/**
 * Demonstrates the public top-level class and source filename rule.
 */
public class ExpenseTracker {

    /**
     * Application entry point.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        System.out.println("Expense Tracker");
    }
}
```

Compile with `javac ExpenseTracker.java`. The public class name and filename match.

## Exercise 7 — Compiler versus launcher

1. Introduce a deliberate syntax error such as removing a semicolon.
2. Run `javac Main.java` and read the compiler diagnostic.
3. Fix the syntax error and compile again.
4. Run `java Main`.

A compilation error prevents valid class-file generation. A runtime exception occurs after the application has started executing and an exceptional condition is encountered.

## Exercise 8 — Version compatibility investigation

Compile a class and inspect its class-file version:

```powershell
javac Main.java
javap -verbose Main
```

Find the `major version` entry. Compare it with the class-file version table in the Java Virtual Machine Specification. Record your JDK version, class-file major version, and the runtime baseline that supports it. Use the official [JVM Specification](https://docs.oracle.com/javase/specs/jvms/se21/html/index.html) for the Java 21 class-file specification.
