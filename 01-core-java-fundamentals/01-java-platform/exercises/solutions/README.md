# Chapter 1 — Exercise Solutions and Guidance

Attempt [the exercises](../questions.md) and the [seven practical labs](../../examples/README.md) before reading this page. These are reference explanations; your own code may differ while still being correct.

## Exercise 1 — First application

Use [Lab 1 — Hello World](../../examples/01-hello-world/README.md). Its source is [Main.java](../../examples/01-hello-world/src/com/example/helloworld/Main.java). It demonstrates a package declaration, public class, Javadoc, and conventional entry point.

## Exercise 2 — Compile and launch manually

From the Lab 1 directory:

    New-Item -ItemType Directory -Force out | Out-Null
    javac --release 21 -d out src/com/example/helloworld/Main.java
    java -cp out com.example.helloworld.Main

Expected result: compilation creates out/com/example/helloworld/Main.class; the launcher resolves the fully qualified class name from the out classpath root.

- The Java 21 release target selects the language/API/class-file compatibility level.
- The output directory tells javac where to place generated class files.
- The classpath tells the launcher where to find the package-root directory.

## Exercise 3 — Inspect bytecode

Use [Lab 5 — Bytecode Inspection](../../examples/05-bytecode-inspection/README.md).

    javap -classpath out -c com.example.bytecode.BytecodeDemo
    javap -classpath out -verbose com.example.bytecode.BytecodeDemo

The -c option disassembles method bytecode. The -verbose option shows details such as the class-file version, constant pool, method descriptors and attributes. Exact offsets and instruction choices can vary with compiler versions and source changes.

## Exercise 4 — Command-line arguments

Use [Lab 2 — Command-Line Arguments](../../examples/02-command-line-arguments/README.md).

    java -cp out com.example.arguments.CommandLineArguments
    java -cp out com.example.arguments.CommandLineArguments alpha
    java -cp out com.example.arguments.CommandLineArguments alpha 21 Java

With three supplied tokens, the array has length three and the values appear at indexes 0, 1 and 2. The text 21 is still a String. A quoted multiword token is passed as one argument by the shell.

## Exercise 5 — Environment report

Run java --version, javac --version, jshell --version, and javap --version. Record the actual versions and executable paths. Your machine currently reports Java 26. The repository baseline is Java 21, so use a compiler that supports the Java 21 release target and test deployment compatibility on a Java 21 runtime where possible.

## Exercise 6 — Packages and classpath

Use [Lab 3 — Packages and Classpath](../../examples/03-packages-and-classpath/README.md). The source package com.example.app compiles into out/com/example/app. The classpath must point at out, the root above the package tree. The launch name is com.example.app.Application, not just Application.

## Exercise 7 — Initialization and runtime failure

Use [Lab 4 — Class Initialization](../../examples/04-class-initialization/README.md) and [Lab 6 — Runtime Failure](../../examples/06-runtime-failure/README.md). Class initialization runs static initializers once for the class definition. Object creation runs instance initializers and constructors for each object. A valid expression that divides by a zero runtime value can compile successfully and then throw ArithmeticException when executed.

## Exercise 8 — Java release compatibility

Use [Lab 7 — Java Release Compatibility](../../examples/07-java-release-compatibility/README.md). Compile with the Java 21 release target, then use javap -verbose to inspect the class-file version. Java 21 uses major version 65. The compiler JDK, compile release target, and runtime JDK are separate settings.

## Recommended final explanation

A Java source file is compiled into class-file bytecode. The JVM loads the class, links it through verification, preparation and resolution, initializes it when required, and executes its methods. A JVM may interpret bytecode and JIT-compile frequently executed code. The target runtime must support the class-file version and APIs used by the application.
