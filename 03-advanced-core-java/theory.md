# Advanced Core Java — Detailed Theory

## 1. Strings and immutability
String is an immutable sequence of UTF-16 code units. An operation that appears to modify a String creates another value; it does not mutate the original object. Immutability supports safe sharing, stable hashing and pooling.

Use equals for content equality. The == operator compares reference identity. String literals and compile-time constant string expressions are interned, but code must never depend on two equal strings having the same reference.

StringBuilder is mutable and intended for efficient repeated construction in one thread. StringBuffer synchronizes its methods, but that does not make a multi-call business operation atomic. Prefer a builder for local composition.

A Java String is not necessarily one Unicode code point per char. Supplementary characters use surrogate pairs. Use code-point-aware APIs when iterating user-visible Unicode characters.

## 2. Wrappers, boxing and numeric correctness
Wrapper classes such as Integer and Long represent primitive values as objects. Autoboxing and unboxing are compiler conveniences; unboxing a null wrapper throws NullPointerException.

Do not compare wrappers with == to test numeric value. Wrapper caching may make some references identical and others distinct. Use value comparison methods or unbox deliberately. For money, use BigDecimal with an explicit scale and rounding policy rather than binary floating point.

## 3. Enums, nested classes and records
An enum is a type-safe fixed set of instances. It can contain fields, constructors and methods. Enum constructors are not public; constants are initialized during enum class initialization. Prefer enums over string constants for a closed set of states.

A static nested class has no implicit enclosing-instance reference. A non-static inner class is associated with an enclosing instance and can access its members. Local and anonymous classes serve limited scoped implementations; lambdas are often clearer for functional behaviour.

A record is a concise nominal data carrier. Its components are private final fields with generated accessors, canonical construction, equals, hashCode and toString. A record is only shallowly immutable: a mutable object stored as a component can still change. Make defensive copies when the value contract requires it.

Sealed classes and interfaces restrict direct permitted subtypes. They suit domains with a deliberately closed set of alternatives; use ordinary interfaces when independent implementations should be addable.

## 4. Exception design
An exception communicates an abnormal condition through the call stack. Checked exceptions are part of a method's declared contract. Unchecked exceptions (RuntimeException subclasses) commonly represent programming errors, invalid arguments or failures callers cannot reasonably recover from locally. Error represents serious JVM or environment problems and should not be routinely caught.

Catch an exception where you can add context, recover, translate an abstraction or perform required cleanup. Do not catch Exception merely to print and continue. Preserve the cause when translating an exception. Avoid using exceptions for ordinary branching.

Try-with-resources closes AutoCloseable resources in reverse declaration order, including when the body exits exceptionally. If both the body and close fail, the body failure is primary and close failures are suppressed. Inspect getSuppressed() when diagnosing this case.

## 5. Generics and type safety
Generics move type checks to compile time and reduce casts. A parameterized type such as List<String> is not a subtype of List<Object>; generic types are invariant. Otherwise a caller could insert an Integer into a List<String> through a wider reference.

Use an upper-bounded wildcard (? extends T) when a structure produces T, and a lower-bounded wildcard (? super T) when it consumes T. PECS means Producer Extends, Consumer Super. A wildcarded producer can safely be read as T, but generally cannot accept a non-null T because its exact element subtype is unknown.

Generic methods declare type parameters before the return type. Bounds constrain valid arguments, for example <T extends Comparable<? super T>>. Multiple bounds use &, with a class bound first if present.

## 6. Type erasure, raw types and heap pollution
Java implements generics using type erasure for ordinary class and method bytecode. Type variables are replaced by their bounds (or Object), and compiler-inserted casts preserve the source-level contract. This is why new T(), generic array creation and overloads that differ only by erased signatures are restricted.

Raw types bypass generic checks and should be avoided outside isolated legacy boundaries. Heap pollution occurs when a variable of a parameterized type refers to an object that violates that type's promise, commonly through raw types, unchecked casts or unsafe varargs. Treat unchecked warnings as defects to investigate.

## 7. Annotations and reflection
Annotations attach metadata to declarations. Retention may be SOURCE, CLASS or RUNTIME. Reflection can inspect runtime-retained annotations and class members, but reflective access is subject to visibility and the module system. Prefer ordinary typed APIs when the class is known at compile time.

## 8. Serialization and data boundaries
Serializable is a marker interface for Java's native object serialization mechanism. serialVersionUID participates in compatibility checks; it is not a schema-evolution strategy by itself. Deserialization of untrusted bytes can instantiate unexpected object graphs and invoke gadget behaviour. Do not deserialize untrusted native Java streams. Prefer explicit schema-based formats and validate data at boundaries.

## 9. Modern Java features in Java 21
Java 21 includes records, sealed types, pattern matching for instanceof, switch expressions and pattern matching for switch as a final feature. Text blocks and local variable type inference arrived in earlier releases. Preview features are not part of the stable baseline unless explicitly enabled; examples in this repository avoid preview syntax.

## 10. Design checklist
- Is the value immutable or defensively copied?
- Is the exception contract meaningful to callers?
- Are generic types safe without raw casts?
- Is the hierarchy intentionally open or closed?
- Is reflection actually required?
- Are serialized or parsed inputs treated as untrusted?
