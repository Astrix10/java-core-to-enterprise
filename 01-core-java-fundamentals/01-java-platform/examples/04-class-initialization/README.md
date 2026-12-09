# Lab 4 — Class Initialization and Object Construction Order

## Purpose

Observe the difference between:
- Class initialization: static field initializers and static blocks.
- Object construction: instance field initializers, instance blocks, and constructors.

This example also demonstrates that a superclass is initialized before its subclass and that each class's static initialization runs once per class loader.

## Compile

From this folder:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -d out src/com/example/initialization/InitializationOrderDemo.java
```

## Run

```powershell
java -cp out com.example.initialization.InitializationOrderDemo
```

Expected output:

```text
0. Main static block
1. main method started
2. Parent static block
3. Child static block
4. Parent instance initializer
5. Parent constructor
6. Child instance initializer
7. Child constructor
8. First Child object created
4. Parent instance initializer
5. Parent constructor
6. Child instance initializer
7. Child constructor
9. Second Child object created
```

## Understand the output

1. The main class is initialized before its `main` method begins.
2. Creating the first `Child` object triggers class initialization for `Parent` first, then `Child`.
3. Parent instance initialization runs before the parent constructor body.
4. The parent constructor completes before child instance initialization and the child constructor body.
5. The second object does not repeat the static blocks. It repeats instance initialization and constructors.

## Important distinction

Static initialization prepares the class for active use. Instance initialization is part of creating each object. They are not the same lifecycle event.

## Experiments

1. Create only one `Child` object. Compare the output.
2. Remove the second object creation. Which lines disappear?
3. Add a static initializer to another class and trigger it by creating an object. Predict the order.
4. Explain why static blocks do not print again for the second object.
