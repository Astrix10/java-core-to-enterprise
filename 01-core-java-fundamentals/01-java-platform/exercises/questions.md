# Exercises — Java Platform and Program Execution

Complete the theory first. Use a JDK terminal and IntelliJ IDEA. Keep your source in the `examples` folder or copy it into a temporary practice directory.

## Exercise 1 — First application
Create a class named `Main` that prints an application banner and a startup message. Add class-level and method-level Javadoc.

## Exercise 2 — Compile and launch manually
Compile the program with `javac Main.java`, then launch it using `java Main`. Record generated files and explain what each command does.

## Exercise 3 — Inspect bytecode
Run `javap -c Main`. Identify bytecode instructions associated with your print statements. Explain what you observe without trying to memorize every instruction.

## Exercise 4 — Command-line arguments
Print the number of command-line arguments and then print each argument with its index. Test zero, one, and several arguments. Remember that values in `String[] args` are strings.

## Exercise 5 — Environment report
Record `java --version`, `javac --version`, and `jshell --version`. Explain why the project should declare a consistent JDK baseline.

## Exercise 6 — Class name and filename
Create a public class named `ExpenseTracker`. Compile it and observe what happens when the source filename does not match the public top-level class name. Correct the filename and explain the rule.

## Exercise 7 — Compiler versus launcher
Intentionally introduce a syntax error. Run the compiler and record its diagnostic. Fix the error, compile again, then run the class. Explain why a compile-time error is different from a runtime exception.

## Exercise 8 — Version compatibility investigation
Using JDK tools available on your machine, inspect the class-file version. Research which Java runtime can execute that class-file version. Document the result and source used.

## Reflection
Write a short explanation, without looking at the notes, of how Java source code becomes an executing application.
