# Lab 3 — Packages and the Classpath

## Purpose

Understand why a class's package name affects its fully qualified name, and why the classpath points to the root of the package tree rather than directly to the `.class` file.

## Source layout

```text
src/
└── com/
    └── example/
        ├── app/
        │   └── Application.java
        └── service/
            └── GreetingService.java
```

See the two Java source files in this lab's `src` directory.

## Compile

Run from this lab folder:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/com/example/service/GreetingService.java src/com/example/app/Application.java
```

The `-d out` option writes class files to the output directory and creates package subdirectories.

## Run

```powershell
java -cp out com.example.app.Application
```

Expected output:

```text
Application starting...
Hello from GreetingService.
Application finished.
```

## What does the classpath mean?

The fully qualified class name is `com.example.app.Application`. The classpath entry is `out`, which is the root above `com/`.

Do not use `-cp out/com/example/app` for this launch: the JVM resolves package directories relative to the classpath root.

## Experiments

1. Run `java -cp out Application`. Explain why the simple name is not enough.
2. Run the application with `-cp out/com/example`. Explain why the classpath root is wrong.
3. Delete `out` and compile again.
4. Change the package declaration in one source file without changing its directory. Compile and observe the compiler's behaviour.
5. Explain the difference between a simple class name and a fully qualified class name.
