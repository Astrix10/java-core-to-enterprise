# Lab 7 — Compiling with a Java Release Target

## Why this lab matters

Your installed JDK may be newer than the Java version a project supports. This repository uses **Java 21** as its baseline. Your machine currently reports Java 26, so this lab shows how to compile against Java 21's language/API/class-file level.

## Three version settings to distinguish

- **Compiler JDK:** the JDK installation that runs `javac`.
- **Release target:** the language, API, and class-file level selected for compilation.
- **Runtime JDK:** the JVM that launches the generated class file.

These are related, but not interchangeable.

## Compile against Java 21

From this lab folder, using a JDK that supports the Java 21 release target:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac --release 21 -d out src/com/example/release/ReleaseTargetDemo.java
```

The `--release 21` option makes the compiler use the Java 21 language/API target and emit a Java 21-compatible class file.

## Inspect the class-file version

```powershell
javap -classpath out -verbose com.example.release.ReleaseTargetDemo
```

Java 21 class files use **major version 65**. Look for the `major version` line.

## Run

```powershell
java -cp out com.example.release.ReleaseTargetDemo
```

Expected output on your current runtime:

```text
Compiled for the Java 21 release target.
Runtime feature version: 26
```

The second line reports the runtime actually launching the class. It may show 26 on your machine. Running Java 21-targeted bytecode on a newer JVM is expected to work. To prove deployment compatibility, also test on an actual Java 21 runtime.

## What `--release` does not do

It does not install Java 21, change PATH, or turn a Java 26 runtime into Java 21. It configures the compiler's release target. Your machine will still run the program using whichever Java launcher is selected.

## Experiments

1. Compile using `--release 21` and inspect the class-file major version.
2. Compile without `--release 21` and compare the major version emitted by your installed JDK.
3. Run the Java 21-targeted class with your current runtime.
4. If a Java 21 runtime is installed, run the same class with it.
5. Explain why a team should pin its toolchain and release target.
