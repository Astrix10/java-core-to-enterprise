# Learning Progress

Mark a topic [~] while studying and [x] only after completing theory, examples, questions, exercises, and assessment.

## Core Java
- [ ] Java platform and program execution
- [ ] Program structure, packages and imports
- [ ] Variables and data types
- [ ] Operators and type conversion
- [ ] Conditional statements and loops
- [ ] Arrays and methods
- [ ] Console input and command-line arguments

## Object-Oriented Programming
- [ ] Classes, objects and constructors
- [ ] Encapsulation
- [ ] Inheritance and polymorphism
- [ ] Abstraction and interfaces
- [ ] Object relationships
- [ ] Object class, equality and SOLID

## Advanced Java and Collections
- [ ] Strings and wrapper types
- [ ] Exception handling
- [ ] Generics, annotations and reflection
- [ ] Collections Framework
- [ ] HashMap internals and hashing
- [ ] Comparable and Comparator

## Functional Java and Concurrency
- [ ] Lambdas and functional interfaces
- [ ] Stream API and Optional
- [ ] Multithreading fundamentals
- [ ] Synchronization, locks and atomics
- [ ] Executors and CompletableFuture
- [ ] Concurrent collections

## JVM, I/O and JDBC
- [ ] JVM and class loading
- [ ] Memory management and GC
- [ ] Java I/O and NIO
- [ ] Networking and sockets
- [ ] JDBC and transactions

## Java Web and Enterprise
- [ ] Servlet fundamentals and lifecycle
- [ ] Request/response and sessions
- [ ] Filters and listeners
- [ ] JSP, EL and JSTL
- [ ] Jakarta EE platform and containers
- [ ] CDI, JPA, JTA, EJB and Validation
- [ ] REST and SOAP
- [ ] Java web security
- [ ] Testing, Maven and deployment

## Projects
- [ ] Console Expense Tracker
- [ ] Student Management System
- [ ] Library Management System
- [ ] JDBC Employee Management
- [ ] Servlet/JSP CRUD Application
- [ ] Jakarta EE Enterprise Application


## Chapter content upgrade — December 2026

The curriculum is being expanded from the Chapter 1 reference standard using Java 21 LTS as its baseline.

The following chapters now have a structured learning path with detailed theory, internal-working notes, diagrams, practical examples or API labs, exercises, solution guidance, question banks with explanations, and interview preparation:

- Chapter 3 — Advanced Core Java
- Chapter 4 — Collections Framework
- Chapter 5 — Functional Java and Streams
- Chapter 6 — Multithreading and Concurrency
- Chapter 7 — JVM Memory Management and Garbage Collection
- Chapter 8 — Java I/O, NIO and Networking
- Chapter 9 — JDBC and Database Connectivity
- Chapter 10 — Jakarta Servlets
- Chapter 11 — Jakarta Pages (JSP) and JSTL
- Chapter 12 — Jakarta EE Enterprise APIs
- Chapter 13 — REST and SOAP Web Services
- Chapter 14 — Java Web Security
- Chapter 15 — Testing, Maven, Packaging and Deployment
- Chapter 16 — Java Interview Preparation

Chapter 2 retains its existing OOP learning package and is included in the compilation checks where its example is JDK-only.

### Build verification

- JDK-only examples are compiled with `javac --release 21` by `15-testing-and-deployment/scripts/verify-java-examples.sh`.
- GitHub Actions runs the Java example compilation and the Chapter 15 Maven/JUnit verification on pushes and pull requests to `main`.
- Servlet, JSP, Jakarta EE, REST and SOAP examples require their matching APIs and a compatible runtime for deployment; compile-only checks are separated from runtime/container validation.
- Database labs require a configured database and driver. Database-backed execution is not implied by a successful Java compilation.

### Scope guardrails

The repository remains focused on Java and Java enterprise APIs. It does not add Spring/Spring Boot, frontend technology curricula, a separate DSA curriculum or a separate system-design curriculum.
