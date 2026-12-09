# Chapter 1 — Java Platform and Program Execution

**Stage:** Core Java fundamentals  
**Prerequisites:** None  
**Learning baseline:** Java 21 LTS

## Learning objectives

By the end of this chapter, you should be able to:
- Distinguish the JDK, JVM, compiler, launcher, and runtime libraries.
- Explain how Java source code becomes JVM class-file bytecode.
- Describe class loading, linking, verification, preparation, resolution, initialization, and execution.
- Explain interpretation and JIT compilation at a high level.
- Compile, launch, and inspect a Java program using JDK tools.
- Explain Java portability and runtime/class-file compatibility.
- Answer common Java platform questions clearly in an interview.

## Visual playground

Start with the [Java Platform Playground](simulations/java-platform-playground.html). It includes four colourful, interactive simulations with step controls and four colour palettes: Nebula, Aurora, Sunset, and Light:

1. **Compile and run:** source file → compiler → class file → JVM.
2. **Class lifecycle:** loading → linking → initialization, with a static-field value inspector.
3. **JVM execution:** repeated invocations, interpreter path, and an illustrative JIT hot-code threshold.
4. **Command-line arguments:** edit a launch command and inspect the resulting String array passed to main.

These are explanatory models, not live JVM instrumentation. For best results, open the HTML file locally in a modern browser. See [how to open the playground](simulations/README.md).

## Study order

1. Read [theory](theory.md) from beginning to end.
2. Read [internal working](internal-working.md) and trace the class lifecycle.
3. Explore the [Java Platform Playground](simulations/java-platform-playground.html).
4. Open the [six animated flow diagrams](diagrams/animated-flow-diagrams.html) and review the [static Mermaid diagrams](diagrams/flow-diagrams.md).
5. Work through the [seven practical coding labs](examples/README.md) in order.
6. Attempt all [50 questions](questions/README.md) before viewing answers.
7. Practise the [50 interview-ready answers](questions/interview-ready-answers.md) aloud.
8. Complete the [eight chapter exercises](exercises/questions.md) and compare with the [reference solutions](exercises/solutions/README.md).

## Chapter materials

| Material | Purpose |
|---|---|
| [Theory](theory.md) | Concepts, definitions, compilation workflow and commands |
| [Internal working](internal-working.md) | Class loading, linking, initialization and execution details |
| [Interactive playground](simulations/java-platform-playground.html) | Four simulations with controls and four colour palettes |
| [Playground guide](simulations/README.md) | How to open and use the simulations |
| [Animated diagrams](diagrams/animated-flow-diagrams.html) | Six browser-based step animations |
| [Static diagrams](diagrams/flow-diagrams.md) | GitHub-rendered Mermaid diagrams and explanations |
| [Runnable labs](examples/README.md) | Seven practical Java labs with source and run instructions |
| [Question index](questions/README.md) | All five question levels and answer resources |
| [Answer explanations](questions/answers-and-explanations.md) | Technical answers with reasoning |
| [Interview-ready answers](questions/interview-ready-answers.md) | 50 speak-aloud interview answers |
| [Exercises](exercises/questions.md) | Eight practical tasks |
| [Exercise solutions](exercises/solutions/README.md) | Reference solutions and command walkthroughs |
| [Interview preparation](interview-preparation.md) | Revision strategy and common follow-ups |

## Question bank

The chapter contains **50 questions**:
- 10 beginner
- 10 intermediate
- 10 advanced
- 10 output-based
- 10 scenario-based

Each question has a corresponding answer in the answer resources. Questions and answers are intentionally separate so you can practise recall first.

## Completion checklist

- [ ] Explain JDK, JVM, and JRE/runtime terminology without notes.
- [ ] Draw the source-to-execution lifecycle from memory.
- [ ] Explain loading, linking, and initialization accurately.
- [ ] Explain interpreter and JIT roles without claiming every JVM works identically.
- [ ] Compile and run all seven practical labs.
- [ ] Inspect bytecode using javap -c and class metadata using javap -verbose.
- [ ] Compile a sample program with the Java 21 release target.
- [ ] Attempt all 50 questions.
- [ ] Practise all 50 interview answers aloud.
- [ ] Complete all eight exercises.
- [ ] Pass the chapter assessment in the learning session.

**Do not move to Chapter 2 until this checklist and the assessment are complete.**
