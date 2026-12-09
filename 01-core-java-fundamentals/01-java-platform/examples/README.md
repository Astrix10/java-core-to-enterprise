# Chapter 1 — Practical Java Example Lab

These seven practical labs make the Java platform visible through programs you can compile, run, inspect, and explain.

## Environment

- Java 21 is the repository's compile-target baseline.
- Your JDK may be newer, provided it supports the Java 21 release target.
- IntelliJ IDEA may be used, but all labs can also be run from PowerShell.
- No Maven, database, framework, or external dependency is required.

Check the selected tools:

    java --version
    javac --version
    jshell --version
    javap --version

## Interactive visual companion

Explore the [Java Platform Playground](../simulations/java-platform-playground.html). It includes simulations for compilation, class lifecycle, interpreter/JIT execution, and command-line arguments. They are explanatory models, not live JVM instrumentation.

## Lab sequence

| # | Lab | What it teaches |
|---:|---|---|
| 1 | [Hello World](01-hello-world/README.md) | Source file, public class, main, compiler, launcher, output directory |
| 2 | [Command-line arguments](02-command-line-arguments/README.md) | How the launcher passes arguments as a String array |
| 3 | [Packages and classpath](03-packages-and-classpath/README.md) | Multiple source files, package names, classpath roots, fully qualified names |
| 4 | [Class initialization](04-class-initialization/README.md) | Static initialization, superclass-before-subclass order, instance initialization, constructors |
| 5 | [Bytecode inspection](05-bytecode-inspection/README.md) | Class files, javap, bytecode instructions and class metadata |
| 6 | [Runtime failure](06-runtime-failure/README.md) | Difference between successful compilation and a failure during execution |
| 7 | [Java release compatibility](07-java-release-compatibility/README.md) | Compiler JDK, release target, class-file major version and runtime compatibility |
| 7 | [Java release compatibility](07-java-release-compatibility/README.md) | Compiler JDK, release target, class-file major version and runtime compatibility |
| 7 | [Java release compatibility](07-java-release-compatibility/README.md) | Compiler JDK, release target, class-file major version and runtime compatibility |

## Verify all labs at once

From PowerShell, run the included verifier:

```powershell
.\\verify-all-examples.ps1
```

It compiles each lab into a temporary output directory with the Java 21 release target, checks expected output (including the deliberate runtime exception), inspects bytecode for Lab 5, and removes temporary files when finished. It requires a JDK whose javac supports `--release 21`.

## Recommended workflow

1. Read the lab's purpose and expected output.
2. Type the code yourself at least once instead of only copying it.
3. Compile using the exact command shown.
4. Run it and compare the output.
5. Change one thing in the code and predict the result before running again.
6. Inspect class files with javap when the lab asks you to.
7. Explain what happened in your own words.

## PowerShell conventions

Most labs follow this pattern:

    New-Item -ItemType Directory -Force out | Out-Null
    javac --release 21 -d out <source-file.java>
    java -cp out <fully.qualified.MainClass>

- --release 21 selects the Java 21 language/API/class-file target.
- -d out tells the compiler where to place generated class files.
- -cp out tells the launcher where to find compiled classes.
- Use the fully qualified class name when the class declares a package.
- Do not append .class to the class name.

## Legacy quick-start files

The older Main.java and CommandLineArguments.java files in this folder are kept as tiny un-packaged examples. For the structured learning path, prefer Labs 1 and 2 above, which use explicit packages and separate output folders.

## Completion record

For each lab, record:
- The exact compile and launch commands.
- The important output.
- Which class files were created.
- What you changed and what happened.
- A two- or three-sentence interview explanation.

These are Chapter 1 platform labs. They do not replace the later detailed lessons on variables, OOP, exceptions, collections, or JVM memory management.
