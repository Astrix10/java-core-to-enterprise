# Java I/O, NIO and Networking

**Baseline:** Java 21 LTS. **Prerequisites:** Core Java, exceptions, collections and concurrency basics.

## Learning outcomes
- Choose byte streams or character readers/writers correctly.
- Use Path and Files for modern file operations.
- Handle charset and buffering deliberately.
- Explain channels, buffers, selectors and non-blocking I/O.
- Understand TCP sockets, client/server lifecycle and resource cleanup.
- Avoid unsafe deserialization and unbounded resource use.

## Study sequence
1. Read [theory](theory.md) and [I/O internals](internal-working.md).
2. Review [data-flow diagrams](diagrams/flow-diagrams.md).
3. Run the [I/O and NIO lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then inspect [explained answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Completion checklist
- [ ] Distinguish byte and character streams.
- [ ] Choose an explicit charset for text boundaries.
- [ ] Use try-with-resources for closeable resources.
- [ ] Explain ByteBuffer position, limit and flip.
- [ ] Compare blocking I/O and non-blocking selector models.
- [ ] Explain basic TCP client/server resource lifecycle.

## Interactive lab

[Interactive ByteBuffer Playground](simulations/bytebuffer-playground.html) — use this browser-based simulation alongside the theory and practical Java examples.
