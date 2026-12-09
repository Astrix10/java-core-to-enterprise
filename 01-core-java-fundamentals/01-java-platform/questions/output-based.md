# Output-Based Questions — Java Platform

For each prompt, state the output or whether the command succeeds, then explain why.

1. After `javac Main.java`, which file is normally generated?
2. What does `java Main` ask the launcher to run?
3. Is `java Main.class` the correct traditional class-name invocation?
4. If `Main.java` declares `public class Demo`, what should the source filename be?
5. What is the return type of `public static void main(String[] args)`?
6. If `java --version` succeeds but `javac --version` is not recognized, what might that indicate?
7. Does compiling a single source file automatically create a JAR?
8. Does a class file contain the source code exactly as typed by the developer?
9. Which command can disassemble method bytecode for class `Main`?
10. Do command-line arguments arrive in `main` as integers when the user types digits?

## Practical command check

Run these commands in the folder containing `Main.java`:

```powershell
javac Main.java
java Main
java Main alpha 21
javap -c Main
```

Record the result of each command and explain it in your own words.
