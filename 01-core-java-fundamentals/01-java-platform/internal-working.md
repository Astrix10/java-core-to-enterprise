# Internal Working — Java Program Execution

## 1. Compilation phase

The Java compiler reads source code, performs parsing and semantic checks such as type checking, and emits class files. Compilation errors are reported before the class is launched.

## 2. Class-file structure

A class file is a binary format defined by the JVM specification. It includes, among other elements:
- Magic number and class-file version.
- Constant pool.
- Access flags and class/interface metadata.
- Field and method descriptions.
- Attributes, including method code where applicable.

The `Code` attribute stores a method's bytecode instructions, along with related metadata such as maximum stack/local-variable requirements and exception handlers.

## 3. Class loading

A class loader locates a class definition and makes it available to the JVM. Java has a delegation model involving built-in loaders and may also use custom class loaders. Class-loader behaviour is important in application servers, plugin systems, and modular applications.

## 4. Linking

Linking is commonly described in three stages:

1. **Verification:** checks that the class-file structure and bytecode satisfy JVM constraints.
2. **Preparation:** creates static fields and assigns their default values; explicit static initializers are executed during initialization, not preparation.
3. **Resolution:** converts symbolic references into direct references as required. Resolution may be performed lazily.

## 5. Initialization

Class initialization executes class variable initializers and static initializer blocks in the order required by the Java Language Specification. Superclass initialization occurs before subclass initialization.

## 6. Execution and JIT

The JVM executes bytecode. Implementations may interpret instructions, compile selected methods or code paths to native machine code, or combine techniques. Just-in-time (JIT) compilation uses runtime information to optimize frequently executed code.

## 7. Runtime memory and garbage collection

The JVM specification defines runtime data areas, including stacks, heap, method area, and per-thread program counters. Heap objects may be reclaimed by garbage collection when they are no longer reachable. Detailed memory areas and GC algorithms are covered in the dedicated JVM module.

## Investigation commands

```powershell
javac Main.java
java Main
javap -c Main
javap -verbose Main
```

## Important distinction

The JVM specification describes the class-file format and abstract runtime behaviour. It does not require all JVM implementations to use one specific garbage collector, JIT compiler, or internal class-loader implementation.
