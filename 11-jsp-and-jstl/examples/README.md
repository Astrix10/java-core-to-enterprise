# JSP and JSTL — Practical View Lab

The sample demonstrates a servlet controller forwarding a model to a JSP view that uses EL and JSTL. Target Jakarta Pages 4.0 / Servlet 6.1 on a compatible container such as Tomcat 11.0.x.

## Files
- src/main/java/com/astrix/web/GreetingPageServlet.java
- src/main/webapp/WEB-INF/views/greeting.jsp
- src/main/webapp/WEB-INF/views/error.jsp

## Build and deploy
Build a WAR using the Maven project in Chapter 10 as the starting point. Add a compatible Jakarta Standard Tag Library API and runtime implementation to the WAR; the container supplies JSP/Servlet engine APIs. Deploy and request /views/greeting.

Do not put business logic in JSP scriptlets. The controller prepares request attributes; the view uses EL and JSTL.
