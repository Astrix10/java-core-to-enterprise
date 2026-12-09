# Answers and Explanations — Java Platform

## Beginner

1. **What is Java?** A statically typed, class-based programming language and platform ecosystem. Java source is commonly compiled into class-file bytecode executed by a JVM.
2. **What is the JDK?** The Java Development Kit. It provides development tools such as `javac`, `java`, `jshell`, and libraries/runtime components.
3. **What is the JVM?** The Java Virtual Machine, an abstract machine specified to load, link, and execute class files.
4. **What is bytecode?** Instructions stored in a Java class file for execution by a JVM implementation.
5. **What does `javac` do?** Compiles Java source files into class files.
6. **What does `java` do?** Launches the Java runtime to execute a class or supported application form.
7. **What is the purpose of `main`?** The conventional entry-point method used to start a Java application.
8. **What is a class file?** A binary file containing the class-file structure, metadata, constant-pool entries, and method bytecode where applicable.
9. **Why is Java portable?** Compatible class files can be executed by compatible JVM implementations on different platforms, subject to runtime and application dependencies.
10. **Are JDK and JVM the same?** No. The JDK is a development kit; the JVM is the abstract execution machine implemented by a runtime.

## Intermediate

1. **Walk through source-to-execution.** The compiler checks and compiles source to class files. The JVM loads, links, initializes, and executes the classes.
2. **What is stored in a class file?** Class-file header/version, constant pool, class metadata, field/method descriptions, and attributes such as method code.
3. **What does a class loader do?** It locates class definitions and makes them available to the JVM.
4. **What are loading, linking, and initialization?** Loading obtains the class definition; linking includes verification, preparation, and resolution; initialization runs static initialization logic.
5. **What is verification?** Checking that a class file and its bytecode satisfy structural and type-safety constraints of the JVM.
6. **Why is a compatible JVM required?** The runtime must understand the class-file version and provide the required runtime APIs and platform support.
7. **Compilation vs interpretation?** Compilation translates source into class-file bytecode. Interpretation is one way a JVM executes bytecode; JVMs may also JIT-compile hot code.
8. **What is JIT?** Just-in-time compilation translates selected bytecode paths into native machine code during execution, often using runtime profiling.
9. **Why can different JVMs run the same class file?** They implement the same specified class-file and execution semantics.
10. **How do tools differ?** `javac` compiles; `java` launches; `jshell` provides an interactive REPL; `javap` inspects class files.

## Advanced — answer outlines

1. Explain loading, linking (verification, preparation, resolution), and initialization separately. Mention that some resolution can be lazy.
2. The JVM specification defines required behaviour; a JVM implementation supplies the runtime machinery.
3. Verification rejects malformed class files and invalid bytecode that violates JVM constraints.
4. The bootstrap class loader loads core runtime classes; implementation details vary.
5. A superclass is initialized before its subclass; class initialization follows the specified ordering rules.
6. Runtime profiling helps a JIT focus optimization on frequently executed code.
7. A JVM must support the class-file version and semantics emitted by the compiler.
8. `javac` normally emits class files, not a native OS executable. The JVM executes bytecode and may JIT-compile hot code.
9. `ClassNotFoundException` is a checked exception from explicit class lookup. `NoClassDefFoundError` is a linkage error, commonly encountered when a definition that was available earlier cannot be found during later use.
10. Investigate classpath/module path, launch directory, class names, packaging, runtime version, and class-loading diagnostics.

## Output-based and scenario-based guidance

- `javac Main.java` normally creates `Main.class`.
- Launch the class with `java Main`, not `java Main.class`.
- A public top-level class named `ExpenseTracker` belongs in `ExpenseTracker.java`.
- If `java` works but `javac` does not, the machine may have a runtime-only installation or a PATH/JDK configuration issue.
- An unsupported class-file version commonly means the runtime is older than the compiler target.
- `javap -c Main` disassembles bytecode.
- A JAR is a packaging format; compiling one source file does not automatically create a JAR.

For scenario answers, state the observation, likely cause, and a concrete diagnostic or correction.
