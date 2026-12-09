# Java Learning Resources

Use primary sources whenever possible. Record the exact Java/API/container version relevant to each example.

## Java SE
- [Java SE 21 Documentation](https://docs.oracle.com/en/java/javase/21/)
- [Java Language Specification, Java SE 21](https://docs.oracle.com/javase/specs/jls/se21/html/index.html)
- [Java Virtual Machine Specification, Java SE 21](https://docs.oracle.com/javase/specs/jvms/se21/html/index.html)
- [Java Platform API Specification](https://docs.oracle.com/en/java/javase/21/docs/api/)

## Build and testing
- [Maven Guides](https://maven.apache.org/guides/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)

## Java web technologies
- [Jakarta EE Specifications](https://jakarta.ee/specifications/)
- [Apache Tomcat Documentation](https://tomcat.apache.org/)
- [Jakarta Servlet Specification](https://jakarta.ee/specifications/servlet/)

## Version discipline
For every Servlet/JSP/Jakarta EE project, document:
- Java release and JDK distribution.
- Servlet and JSP/Jakarta API version.
- Servlet container and version.
- JDBC driver and database version, where applicable.
- Whether imports use legacy `javax.*` or Jakarta `jakarta.*`.

Do not assume that a `javax.*` application can be deployed unchanged on a Jakarta runtime. Check the exact specification and container compatibility first.
