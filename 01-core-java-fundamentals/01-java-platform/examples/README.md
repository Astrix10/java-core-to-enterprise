# Chapter 1 — Practical Java Example Lab

These examples turn the Chapter 1 theory into things you can compile, run, inspect, and explain. They are intentionally small, but each demonstrates a specific part of the Java platform and execution model.

## Environment

- JDK 21 is the chapter's target baseline.
- IntelliJ IDEA may be used, but every example can also be run from PowerShell.
- No Maven, database, framework, or external dependency is required.

Check the tools:

```powershell
java --version
javac --version
jshell --version
javap --version
```

## Interactive visual companion

Before or after the code labs, explore the [Java Platform Playground](../simulations/java-platform-playground.html). Its four simulations model compilation, class lifecycle, interpreter/JIT execution, and command-line argument handling. They are conceptual aids rather than JVM instrumentation.

## Example sequence

| # | Lab | What it teaches |
|---:|---|---|
| 1 | [Hello World](01-hello-world/README.md) | Source file, public class, `main`, compiler, launcher, output directory |
| 2 | [Command-line arguments](02-command-line-arguments/README.md) | How the launcher passes arguments as `String[]` |
| 3 | [Packages and classpath](03-packages-and-classpath/README.md) | Multiple source files, package names, classpath roots, fully qualified class names |
| 4 | [Class initialization](04-class-initialization/README.md) | Static initialization, superclass-before-subclass order, instance initialization, constructors |
| 5 | [Bytecode inspection](05-bytecode-inspection/README.md) | Class files, `javap`, bytecode instructions, constant-pool/class-file metadata |
| 6 | [Runtime failure lab](06-runtime-failure/README.md) | Difference between successful compilation and a failure during execution |

## Recommended workflow for every lab

1. Read the lab's purpose and expected output.
2. Type the code yourself at least once instead of only copying it.
3. Compile it using the exact command shown.
4. Run it and compare the output.
5. Change one thing in the code and predict the result before running again.
6. Inspect class files with `javap` when the lab asks you to.
7. Explain what happened in your own words.

## PowerShell conventions

Most labs use this pattern:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out <source-file.java>
java -cp out <fully.qualified.MainClass>
```

- `-d out` tells the compiler where to place generated class files.
- `-cp out` tells the launcher where to find the compiled classes.
- The launch command uses the fully qualified class name when the class declares a package.
- Do not append `.class` to the class name.

## Completion record

For each lab, record:
- The exact compile and launch commands.
- The important output.
- Which `.class` files were created.
- What you changed and what happened.
- A two- or three-sentence interview explanation.

**Important:** These are Chapter 1 platform labs. They do not replace the later detailed lessons on variables, OOP, exceptions, collections, or JVM memory management.
