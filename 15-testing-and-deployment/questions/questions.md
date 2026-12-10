# Testing and Deployment — Question Bank

## Beginner
1. What is the purpose of a unit test?
2. Distinguish unit and integration tests.
3. What is JUnit Jupiter?
4. What does @BeforeEach do?
5. What is a parameterized test?
6. What does assertThrows verify?
7. What is a test double?
8. What is Maven?
9. What is a POM?
10. What is a JAR versus a WAR?

## Intermediate
11. Explain the Maven default lifecycle.
12. How does a plugin goal relate to a lifecycle phase?
13. Compare compile, provided, runtime and test dependency scopes.
14. What does mvn verify execute?
15. Compare Surefire and Failsafe.
16. What is dependency:tree used for?
17. What should maven.compiler.release configure?
18. Why should tests avoid shared mutable fixtures?
19. When should you use a fake instead of a mock?
20. What is an immutable build artifact?

## Advanced
21. Why can tests that assert private method call order be brittle?
22. How should asynchronous tests avoid Thread.sleep?
23. How do property-based tests complement example-based tests?
24. Explain reproducible builds and dependency pinning.
25. What is the difference between build-time provided dependencies and packaged runtime dependencies?
26. Why should CI workflows use least-privilege permissions?
27. Compare rolling, blue-green and canary deployment.
28. Explain expand/contract database migration.
29. Distinguish readiness and liveness probes.
30. Why should the same artifact be promoted between environments?

## Output and reasoning
31. Does mvn package necessarily run the verify phase?
32. Does mvn verify run earlier default lifecycle phases?
33. Does test scope put JUnit on production runtime classpath?
34. Does compiling with source=21 alone guarantee the same platform API surface as --release 21?
35. Can a successful unit test suite prove production integration is correct?

## Scenario-based
36. Tests pass locally but fail in parallel CI. What shared-state issues would you inspect?
37. A WAR bundles its own copy of a container Servlet API. What can go wrong?
38. A deployment has new code but old database schema during a rolling release. How should migrations be designed?
39. A service process is running but cannot serve traffic. Which health probe should fail?
40. A build downloads an unpinned transitive version. What reproducibility and supply-chain risks arise?
