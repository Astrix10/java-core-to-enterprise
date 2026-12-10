# Maven and JUnit — Practical Lab

The sample is a small Java 21 Maven project with a pure domain class and JUnit Jupiter tests.

## Commands
- mvn clean test — compile and run unit tests.
- mvn clean verify — run the default lifecycle through verification.
- mvn package — create the JAR.
- mvn dependency:tree — inspect direct/transitive dependency paths.

## Lab source
- src/main/java/com/astrix/testing/PriceCalculator.java
- src/test/java/com/astrix/testing/PriceCalculatorTest.java
- pom.xml

## Experiments
1. Add boundary cases for zero, negative amount and invalid rate.
2. Add a parameterized test for multiple tax rates.
3. Make an assertion fail intentionally and inspect the Surefire report.
4. Add an integration test in a separate Failsafe-configured phase.
5. Inspect the packaged JAR and explain which dependencies are included.

The tests are deterministic and do not require a database or network service.
