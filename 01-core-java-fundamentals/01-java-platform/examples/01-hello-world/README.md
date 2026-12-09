# Lab 1 — Hello World and the Java Toolchain

## Purpose

Observe the basic source-to-class-file-to-runtime flow with the smallest useful Java application.

## Source

See [Main.java](src/com/example/helloworld/Main.java).

## Compile

Run these commands from this folder in PowerShell:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/com/example/helloworld/Main.java
```

Expected generated file:

```text
out/
└── com/
    └── example/
        └── helloworld/
            └── Main.class
```

## Run

```powershell
java -cp out com.example.helloworld.Main
```

Expected output:

```text
=================================
       JAVA PLATFORM LAB
=================================
Hello, Java!
Source code has been compiled and launched.
```

## Inspect

```powershell
javap -classpath out -c com.example.helloworld.Main
```

This displays bytecode instructions for the methods in the compiled class.

## Understand

- The source file ends in `.java`.
- The public class name is `Main`, matching the filename.
- `javac` writes a class file under the output directory.
- The package name determines the class's fully qualified name.
- `java` starts the runtime and launches that class.

## Experiments

1. Change the printed message. Compile again and run.
2. Rename the public class but do not rename the source file. Observe the compiler diagnostic, then correct it.
3. Try running with `java -cp out Main`. Explain why the fully qualified name is required.
4. Delete the `out` folder and repeat the compile/run sequence.
