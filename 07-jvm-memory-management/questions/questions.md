# JVM — Question Bank

## Beginner
1. What is the JVM?
2. Distinguish JDK, JVM and runtime environment.
3. What are loading, linking and initialization?
4. What is the heap?
5. What is a stack frame?
6. What is the PC register used for?
7. What are GC roots?
8. What does object reachability mean?
9. What is JIT compilation?
10. Why is System.gc not deterministic?

## Intermediate
11. What are verification, preparation and resolution?
12. Why is class identity tied to a class loader?
13. Compare heap and thread stack.
14. What is Metaspace in HotSpot?
15. Explain strong, soft, weak and phantom references.
16. What is a garbage collector's throughput/pause trade-off?
17. What is the generational hypothesis?
18. What is deoptimization?
19. Why can a process use more memory than -Xmx?
20. How do jcmd and jstack help diagnose a JVM?

## Advanced
21. Explain active uses that trigger class initialization.
22. Why does reading a compile-time constant not necessarily initialize its class?
23. Explain TLABs and why they are an implementation detail.
24. What are remembered sets/card tables used for?
25. How can class-loader leaks occur?
26. Distinguish memory leak from high allocation rate.
27. What is a dominator in heap analysis?
28. Why can finalization cause reliability problems?
29. What does escape analysis enable?
30. Compare goals of G1 and low-latency collectors.

## Output and reasoning
31. Can a method's local primitive value live in the heap?
32. Does an unreachable object have to be collected immediately?
33. Does a larger -Xmx cap native memory and all thread stacks?
34. Can same-name classes from different defining loaders be distinct types?
35. Does JIT compilation mean bytecode is never interpreted?

## Scenario-based
36. Heap usage grows after each full GC. What evidence would you collect?
37. Container RSS rises while Java heap remains stable. What areas would you investigate?
38. Metaspace grows with repeated redeployments. What class-loader pattern might explain it?
39. A service has long GC pauses but low allocation. What data would you inspect before tuning?
40. A developer calls System.gc after every request. Why is this poor strategy?
