# Advanced Core Java — Concept Maps

## Generic type safety
Source code with parameterized types
  -> compiler checks type arguments
  -> compiler erases generic signatures and inserts casts
  -> bytecode uses ordinary JVM types
  -> runtime objects are still ordinary object references

## Exception propagation
Method throws exception
  -> check current frame for matching handler
  -> if found, transfer control to handler
  -> otherwise unwind frame
  -> check caller frame
  -> continue until handled or uncaught handler is reached

## Try-with-resources
Acquire resources left-to-right
  -> execute body
  -> close resources right-to-left
  -> preserve body exception as primary
  -> attach close failures as suppressed exceptions when needed

## Record value flow
Input components
  -> canonical constructor validation/normalization
  -> record instance
  -> generated accessors and value equality/hash code

These maps describe language/API behaviour, not a mandatory HotSpot object layout.
