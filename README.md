# Java Core to Enterprise

> **Published learning website:** [Open Java Core to Enterprise](https://astrix10.github.io/java-core-to-enterprise/)

A structured learning repository for **Core Java, Advanced Java, JDBC, Servlets, JSP, and J2EE / Jakarta EE**.

**Learning sequence:** Understand the theory → inspect internal workings → run complete examples → solve questions → complete exercises → build projects.

## Scope

### Included
- Core Java fundamentals and object-oriented programming
- Advanced Java language features
- Collections Framework, generics, and functional programming
- Multithreading and concurrency
- JVM architecture, memory management, and garbage collection
- Java I/O, NIO, and networking
- JDBC and database connectivity
- Servlets, JSP, and JSTL
- J2EE / Jakarta EE APIs and enterprise application concepts
- REST and SOAP web services
- Java web security
- Testing, Maven, packaging, and deployment
- Java interview preparation and practical projects

### Excluded
- Spring Framework and Spring Boot
- Frontend technologies (HTML, CSS, JavaScript, JSX, React)
- Separate DSA and system-design curricula

## Technology baseline
- **Java 21 LTS** for initial examples
- IntelliJ IDEA
- Maven
- JUnit 5
- Apache Tomcat for Servlet/JSP exercises, with version compatibility documented per chapter

The repository will explain the transition from legacy Java EE `javax.*` APIs to Jakarta EE `jakarta.*` APIs. Examples will identify the API and container versions they target.

## Curriculum

| Directory | Topics |
|---|---|
| [01-core-java-fundamentals](01-core-java-fundamentals/) | Java platform, syntax, types, operators, control flow, methods, arrays |
| [02-object-oriented-programming](02-object-oriented-programming/) | Classes, objects, constructors, inheritance, polymorphism, abstraction, SOLID |
| [03-advanced-core-java](03-advanced-core-java/) | Strings, exceptions, generics, annotations, reflection, serialization |
| [04-collections-framework](04-collections-framework/) | List, Set, Map, Queue, hashing, sorting, iteration |
| [05-functional-programming](05-functional-programming/) | Lambdas, functional interfaces, method references, Streams, Optional |
| [06-multithreading-concurrency](06-multithreading-concurrency/) | Threads, synchronization, locks, executors, concurrent utilities |
| [07-jvm-memory-management](07-jvm-memory-management/) | Class loading, runtime memory, GC, JIT |
| [08-java-io-and-nio](08-java-io-and-nio/) | Files, streams, buffers, channels, networking |
| [09-jdbc-and-database](09-jdbc-and-database/) | JDBC architecture, CRUD, statements, transactions, pooling |
| [10-servlets](10-servlets/) | Servlet lifecycle, HTTP, request/response, sessions, filters, listeners |
| [11-jsp-and-jstl](11-jsp-and-jstl/) | JSP lifecycle, directives, EL, JSTL, custom tags |
| [12-j2ee-jakarta-ee](12-j2ee-jakarta-ee/) | Enterprise architecture, containers, CDI, JPA, JTA, EJB, Validation |
| [13-web-services](13-web-services/) | HTTP, REST, SOAP, XML, JSON, API contracts |
| [14-java-web-security](14-java-web-security/) | Authentication, authorization, sessions, XSS, CSRF, injection |
| [15-testing-and-deployment](15-testing-and-deployment/) | JUnit, Mockito, Maven, JAR/WAR, Tomcat deployment |
| [16-interview-preparation](16-interview-preparation/) | Topic-wise conceptual, output, coding, and scenario questions |
| [projects](projects/) | Guided Java and Java web projects |
| [resources](resources/) | Official documentation, references, glossary |

See [ROADMAP.md](ROADMAP.md) for the ordered curriculum and [PROGRESS.md](PROGRESS.md) for tracking.

## Start here

Begin with [Chapter 1 — Java Platform and Program Execution](01-core-java-fundamentals/01-java-platform/README.md). It contains detailed theory, runnable Java labs, 50 questions, 50 interview-ready answers, exercise solutions, animated diagrams, and a [colourful interactive Java Platform Playground](01-core-java-fundamentals/01-java-platform/simulations/java-platform-playground.html).

## Standard chapter structure

```text
chapter-name/
├── README.md
├── theory.md
├── internal-working.md
├── examples/
├── diagrams/
├── questions/
│   ├── beginner.md
│   ├── intermediate.md
│   ├── advanced.md
│   ├── output-based.md
│   ├── scenario-based.md
│   └── answers-and-explanations.md
├── exercises/
│   ├── questions.md
│   └── solutions/
└── interview-preparation.md
```

## Documentation standards
1. Teach the concept before assigning exercises.
2. Include complete runnable Java programs with imports and `main()` where appropriate.
3. Use professional Javadoc for public classes and methods.
4. Explain execution flow, internal behaviour, edge cases, and common mistakes.
5. Separate questions from answers so questions can be attempted first.
6. Explain why an answer is correct; do not provide answer keys alone.
7. Include practical exercises with progressive difficulty.
8. Record relevant Java, Servlet/JSP, Jakarta EE, driver, and container versions.

## Question-bank target
Aim for 10 beginner, 10 intermediate, 10 advanced, 10 output-based, and 10 scenario-based questions per chapter where appropriate. Specialist chapters may use a smaller focused set rather than repetitive questions.

## Learning workflow
1. Study theory and diagrams.
2. Trace execution and understand internals.
3. Run and modify the examples.
4. Attempt questions before opening the answer file.
5. Review explanations and correct misconceptions.
6. Complete exercises and the chapter project.
7. Update [PROGRESS.md](PROGRESS.md).

## Official references
- [Java SE 21 Documentation](https://docs.oracle.com/en/java/javase/21/)
- [Java Language Specification, Java SE 21](https://docs.oracle.com/javase/specs/jls/se21/html/index.html)
- [JVM Specification, Java SE 21](https://docs.oracle.com/javase/specs/jvms/se21/html/index.html)
- [Maven Guides](https://maven.apache.org/guides/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Apache Tomcat Documentation](https://tomcat.apache.org/)

**Status:** Repository initialized. Chapters will be expanded as each topic is studied and practised.
