# Lab 5 — Inspecting Java Bytecode with Javap

## Purpose

Connect the source code you write with the class-file instructions produced by the compiler. You do not need to memorize bytecode; the goal is to recognize that the compiler generates a structured representation that the JVM executes.

## Source

See [BytecodeDemo.java](src/com/example/bytecode/BytecodeDemo.java).

## Compile

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/com/example/bytecode/BytecodeDemo.java
```

## Run

```powershell
java -cp out com.example.bytecode.BytecodeDemo
```

Expected output:

```text
Result: 42
```

## Inspect instructions

```powershell
javap -classpath out -c com.example.bytecode.BytecodeDemo
```

The `-c` option displays bytecode instructions. Depending on compiler version, offsets and some instruction choices may differ.

## Inspect class-file details

```powershell
javap -classpath out -verbose com.example.bytecode.BytecodeDemo
```

Look for:
- Major and minor class-file version.
- Constant pool.
- Method descriptors.
- The `Code` attribute.
- Bytecode instructions and source-line metadata when present.

## Observe a class-file version

The verbose output includes a `major version` value. The major version identifies the class-file version, not the JDK's marketing version written as a decimal.

For this repository's Java 21 baseline, Java 21 class files use major version 65. Your current JDK may be newer; when compiling for Java 21 with a newer JDK, use `--release 21`.

## Experiments

1. Add another arithmetic operation and inspect the bytecode again.
2. Add a second method and compare the method sections.
3. Compile using `javac --release 21 -d out ...` if your installed JDK supports that release.
4. Explain why `javap` is useful when learning JVM execution.
