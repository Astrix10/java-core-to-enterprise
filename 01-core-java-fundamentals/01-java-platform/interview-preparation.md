# Interview Preparation — Java Platform

## 30-second explanation
Java source code is compiled by `javac` into class files containing JVM bytecode. A JVM loads, verifies, links, initializes, and executes those classes. JVM implementations exist for different platforms, which is why compatible class files can run across operating systems.

## Points to emphasize
- JDK is for development; JVM executes class files.
- `javac` emits `.class` files; `java` launches an application.
- Bytecode is not the same as a native executable.
- JVM specification and JVM implementation are different concepts.
- Runtime version and class-file compatibility matter.
- A JAR is a packaging format, not the direct output of a normal `javac` invocation.

## Common follow-ups

**Does the JVM always interpret bytecode?**  
No. JVM implementations may interpret bytecode and use JIT compilation to compile frequently executed code to native machine code.

**Is Java platform-independent?**  
The bytecode model supports portability, but the target still needs a compatible JVM and runtime APIs. Native dependencies and platform assumptions can reduce portability.

**Does JDK 26 mean the application can only run on Java 26?**  
Not necessarily. The JDK compiler can target an earlier Java release when configured appropriately, provided the source code and APIs are compatible with that target. The project should set and test its intended release.

## A strong answer pattern
Define the term → explain its role in the lifecycle → contrast it with the nearest related term → give one concrete command or example.
