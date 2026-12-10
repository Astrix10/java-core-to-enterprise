# Jakarta Servlet — Practical Lab

This Maven WAR project demonstrates a servlet and a filter. Target: Java 21, Jakarta Servlet 6.1 API, deployable to Tomcat 11.0.x.

## Files
- src/main/java/com/astrix/web/GreetingServlet.java
- src/main/java/com/astrix/web/RequestIdFilter.java
- pom.xml

## Build
Run mvn clean package. The result is target/servlets-lab.war. Deploy it to a Servlet 6.1-compatible container and open /servlets-lab/greeting.

## What to inspect
- The servlet does not store request-specific state in instance fields.
- The filter adds a request correlation identifier.
- Response encoding is set before the writer is obtained.
- Container-managed dependencies and lifecycle are not recreated manually.

Tomcat 11 supplies the Servlet/JSP container APIs. It is not a full Jakarta EE server and does not provide all enterprise services covered in Chapter 12.
