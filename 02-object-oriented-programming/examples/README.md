# OOP Practical Lab

Open [OopDesignDemo.java](src/com/astrix/oop/OopDesignDemo.java).

## Compile and run (PowerShell)

    javac --release 21 -d out src/com/astrix/oop/OopDesignDemo.java
    java -cp out com.astrix.oop.OopDesignDemo

## What to inspect
1. Account balance is private and changed only through validated operations.
2. A payment contract allows the service to use different implementations.
3. A record is used for an immutable receipt value.
4. The service depends on an abstraction rather than a concrete implementation.
5. Invalid state transitions fail at the boundary.

Try adding a payment implementation, then decide whether the permitted hierarchy should remain closed or become an open interface.
