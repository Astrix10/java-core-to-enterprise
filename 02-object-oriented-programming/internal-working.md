# Internal Working — Object-Oriented Java

## 1. References and object identity
A reference variable contains a reference value or null. Assignment copies the reference, not the object. The JVM specification does not require a particular object-header size, pointer representation or vtable layout. HotSpot-specific details such as compressed references are implementation and configuration concerns.

## 2. Construction sequence
Storage is allocated and fields receive default values before Java-level initialization. Constructor processing follows superclass-first rules. At each class level, instance field initializers and instance initializer blocks execute in textual order before that class's constructor body.

An overridden method can be selected while the superclass constructor is running. The receiver is already the subclass object, but subclass initializers have not completed. This explains why constructor-time virtual calls can observe default or incomplete state.

## 3. Dynamic method dispatch
At compile time, the compiler checks that an invocation is valid for the declared type and resolves an applicable signature. At runtime, an eligible overridable instance call dispatches to the implementation for the receiver's runtime class.

The specifications define observable behaviour, not one mandatory vtable layout. HotSpot may use method tables, inline caches and speculative optimization, then deoptimize when assumptions change.

## 4. Dispatch exceptions
- Static methods are selected using the qualifying compile-time type and can be hidden.
- Fields are selected using the reference's declared type.
- Private methods are not inherited as overridable methods.
- Final methods cannot be overridden.
- Constructors are invoked through constructor chaining, not virtual dispatch.

## 5. Equality and hashing
Hash collections use hash information to locate candidate storage and equality to distinguish keys. If equality-relevant key state changes after insertion, a later lookup can search a different bucket. Prefer immutable key state.

## 6. Reflection
Class objects expose runtime type metadata. Reflection can inspect members and invoke methods subject to access and module constraints. Use it for genuine runtime metadata requirements, not as a substitute for ordinary method calls.

## Investigation
1. Call an overridable method from a superclass constructor and inspect subclass fields.
2. Hide a static method and a field in a child class; compare parent-typed and child-typed references.
3. Mutate an object used as a HashMap key and explain the lookup behaviour.

Object headers, compressed-reference settings, vtable layout and JIT inlining are not portable Java guarantees.
