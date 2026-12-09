# Exercises — Java Platform and Program Execution

Complete the theory and visual simulations first. Use a JDK terminal and IntelliJ IDEA. The practical labs are in [examples/README.md](../examples/README.md).

## Exercise 1 — First application
Run [Lab 1 — Hello World](../examples/01-hello-world/README.md). Modify its startup banner, add one more output line, then compile and execute it. Include Javadoc for the class and entry point.

## Exercise 2 — Compile and launch manually
Compile the Lab 1 source with the Java 21 release target and an output directory, then launch it with its fully qualified class name. Explain the purpose of the release target, output directory, and classpath.

## Exercise 3 — Inspect bytecode
Run [Lab 5 — Bytecode Inspection](../examples/05-bytecode-inspection/README.md). Use both javap -c and javap -verbose. Identify the method descriptor, a few bytecode instructions, and the class-file major version.

## Exercise 4 — Command-line arguments
Run [Lab 2 — Command-Line Arguments](../examples/02-command-line-arguments/README.md). Test zero, one, and several arguments, including a quoted argument containing a space. Explain why every argument is a string.

## Exercise 5 — Environment report
Record java --version, javac --version, jshell --version, and javap --version. Explain which JDK your terminal is selecting and why the repository declares Java 21 as its baseline.

## Exercise 6 — Packages and classpath
Run [Lab 3 — Packages and Classpath](../examples/03-packages-and-classpath/README.md). Draw the source tree and compiled output tree. Explain why the classpath must point to the root above the package directories.

## Exercise 7 — Class initialization and runtime failure
Run [Lab 4 — Class Initialization](../examples/04-class-initialization/README.md) and [Lab 6 — Runtime Failure](../examples/06-runtime-failure/README.md). Explain the order of static and instance initialization, then distinguish a compile-time diagnostic from an exception thrown during execution.

## Exercise 8 — Version compatibility investigation
Run [Lab 7 — Java Release Compatibility](../examples/07-java-release-compatibility/README.md). Compile with the Java 21 release target, inspect the class-file major version, and explain why a Java 26 JDK can compile for Java 21 without turning the runtime itself into Java 21.

## Reflection

Without looking at notes, draw this sequence and explain each transition:

    .java source
       → javac
       → .class file
       → loading
       → linking
       → initialization
       → JVM execution
       → interpretation and/or JIT compilation

## Submission checklist

- [ ] Attach terminal output for compile and run commands.
- [ ] Include javap output or the relevant extracted lines.
- [ ] Include a drawing or explanation of the class lifecycle.
- [ ] Answer the eight exercises in your own words.
