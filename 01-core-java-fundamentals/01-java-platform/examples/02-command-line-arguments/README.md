# Lab 2 — Command-Line Arguments

## Purpose

Understand the boundary between the Java launcher and your application's `main` method. The launcher identifies the class to run; tokens after the class name are supplied to the application as strings.

## Compile

From this folder:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/com/example/arguments/CommandLineArguments.java
```

## Run with no arguments

```powershell
java -cp out com.example.arguments.CommandLineArguments
```

Expected output:

```text
Argument count: 0
No arguments were supplied.
```

## Run with arguments

```powershell
java -cp out com.example.arguments.CommandLineArguments Chaitanya 21 Java
```

Expected output:

```text
Argument count: 3
args[0] = Chaitanya
args[1] = 21
args[2] = Java
```

## Important observations

- `args` is an array of strings.
- The first argument is at index `0`, not index `1`.
- The class name is not part of the argument array.
- A value that looks numeric, such as `21`, is still a string.
- This chapter prints and inspects arguments. Numeric parsing and robust invalid-input handling will be studied alongside later language and exception topics.

## Experiments

1. Supply one argument, then five arguments. Predict `args.length`.
2. Supply an argument containing a space using quotes: `"Java platform"`.
3. What happens to the array when no command-line arguments are supplied?
4. Explain why `args[0]` is unsafe to access when no arguments are supplied.
