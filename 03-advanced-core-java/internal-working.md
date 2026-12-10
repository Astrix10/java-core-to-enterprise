# Internal Working — Advanced Core Java

## String storage and the intern pool
The JVM specification defines String behaviour, not the physical location of every String object. HotSpot maintains an intern table so canonical strings can be shared. Interning is a canonicalization facility, not an equality mechanism. Literal interning is specified; explicit intern() requests canonicalization.

## Concatenation
The compiler may translate concatenation into StringBuilder-like operations or invokedynamic-based strategies, depending on source and runtime. Do not rely on a specific bytecode sequence. For loops that build a result, an explicit builder communicates mutable accumulation clearly.

## Exceptions and stack unwinding
Throwing an exception transfers control to a matching handler up the call stack. Frames are unwound until a compatible catch clause is found. finally and try-with-resources cleanup run as control leaves protected regions. An exception that remains uncaught reaches the thread's uncaught-exception handler and terminates that thread.

## Generic erasure
The compiler checks generic constraints before generating bytecode. It erases type variables to their bounds and inserts casts where required. Bridge methods may preserve overriding relationships after erasure. Parameterized type arguments are not generally recoverable from ordinary object instances at runtime.

## Reflection and modules
Reflection operates on runtime Class metadata. Access checks still apply. Strong encapsulation means deep reflection into non-open packages may fail even when code can see the class. A library should not assume setAccessible(true) always succeeds.

## Records and sealed hierarchies
The compiler generates record members from the component list, while canonical constructors enforce invariants. Sealed type metadata records permitted direct subtypes. Exhaustive switch analysis can use a sealed hierarchy, but adding a new permitted subtype can require callers to update exhaustive logic.

## Serialization
Native serialization traverses an object graph and encodes class and field metadata according to the serialization protocol. Compatibility depends on class evolution rules and serialVersionUID. Deserialization filters can constrain classes and graph characteristics, but filtering does not make untrusted native serialization a preferred data interchange design.

## Portability note
The Java Language Specification and Java API define observable behaviour. HotSpot object headers, String-table internals, specific bytecode translations and reflection implementation details are not universal JVM guarantees.
