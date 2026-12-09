# Java Platform and Program Execution

## 1. What is Java?

Java is a statically typed, class-based programming language and a platform ecosystem. Java source code is normally compiled into the platform-neutral class-file format. A Java Virtual Machine (JVM) implementation on the target platform loads and executes those class files.

Java is often described as **write once, run anywhere**. This means compatible Java class files can run on different operating systems when a compatible JVM and required runtime libraries are available. It does not mean that every Java program is automatically portable: native libraries, file paths, environment assumptions, runtime versions, and external dependencies can affect portability.

## 2. JDK, JVM, and runtime libraries

### JDK — Java Development Kit
The JDK is the package used to develop and run Java applications. It includes tools such as:
- `javac`: compiles Java source code.
- `java`: launches Java applications.
- `jshell`: interactive Java REPL.
- `javadoc`: generates API documentation.
- `javap`: disassembles class files.

A JDK distribution also provides the runtime components and standard libraries needed by Java applications.

### JVM — Java Virtual Machine
The JVM is the abstract machine defined by the Java Virtual Machine Specification. A JVM implementation:
- Loads class definitions.
- Verifies and links class files.
- Creates runtime data areas.
- Executes bytecode.
- May interpret bytecode and/or compile frequently executed code to native machine code using a JIT compiler.
- Coordinates garbage collection and other runtime services.

The specification defines required behaviour; implementations may use different internal techniques.

### JRE — Java Runtime Environment
JRE is the traditional term for a runtime package containing the JVM and libraries needed to run Java applications. Modern Java distributions commonly provide runtime components as part of a JDK, and a separately packaged JRE is not always provided.

## 3. Compilation and execution

A typical compile-and-run workflow is:

```text
Main.java
   |
   | javac Main.java
   v
Main.class  (class-file format containing JVM bytecode)
   |
   | java Main
   v
JVM loads, links, initializes, and executes the class
   |
   v
Program behaviour on the host platform
```

The compiler normally produces a `.class` file, not a native Windows/Linux/macOS executable and not a JAR file. A JAR is a packaging format that can contain class files, resources, and metadata.

## 4. A first Java program

See [Main.java](examples/Main.java). The source file contains a public class named `Main`, so the filename is `Main.java`.

The conventional application entry point is:

```java
public static void main(String[] args)
```

- `public`: the launcher can access the method.
- `static`: the method belongs to the class and can be invoked without first creating an instance.
- `void`: it does not return a value.
- `main`: the conventional entry-point name.
- `String[] args`: command-line arguments supplied to the application.

## 5. Compile and run from PowerShell

From the directory containing `Main.java`:

```powershell
javac Main.java
java Main
```

The compiler creates `Main.class`. The launcher is given the class name `Main`, not the filename `Main.class`.

Verify the installed tools:

```powershell
java --version
javac --version
jshell --version
```

For this repository, use a Java 21 JDK as the project baseline. A newer JDK can still be installed side by side, but configure the project SDK and compiler release deliberately. The JDK used to run the compiler and the bytecode target version are related but distinct settings.

## 6. Useful development tools

| Tool | Purpose |
|---|---|
| `java` | Launches a Java application |
| `javac` | Compiles Java source |
| `jshell` | Runs snippets interactively |
| `javap` | Inspects class-file structure and bytecode |
| `javadoc` | Generates API documentation |

Inspect bytecode:

```powershell
javap -c Main
```

## 7. Common misconceptions

1. **“JDK and JVM are the same.”** The JDK is a development kit; the JVM is the virtual machine that executes class files.
2. **“The Java compiler produces a native executable.”** The usual output is a class file containing JVM bytecode.
3. **“A class file is a JAR.”** A class file represents a class/interface; a JAR packages multiple files and metadata.
4. **“Java is completely platform-independent.”** Bytecode portability depends on compatible runtimes and portable application assumptions.
5. **“Every JVM uses exactly the same internal architecture.”** The JVM specification defines behaviour, not one mandatory implementation design.

## Key takeaway

The central flow is **Java source → compiler → class files → JVM runtime execution**. Understanding this distinction is the foundation for later topics such as class loading, bytecode, JIT compilation, and JVM memory management.
