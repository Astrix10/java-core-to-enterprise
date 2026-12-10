# Jakarta Pages (JSP) and JSTL — Detailed Theory

## 1. Why JSP exists
Jakarta Server Pages is a server-side view technology built on top of the servlet model. A JSP page describes a response template with static content and dynamic expressions/tags. The container translates the page into a servlet implementation, compiles it and executes that servlet to render a response.

JSP is suitable for server-rendered views in legacy and traditional Java web applications. It is not a separate business-logic layer and should not be used for database access, domain rules or complex orchestration.

## 2. JSP lifecycle
On first access or deployment/precompilation, the container translates JSP source into servlet source, compiles it, loads the generated class and invokes its lifecycle. The resulting JSP servlet handles requests. Containers may recompile a modified JSP. Exact precompilation and reload behaviour depends on container configuration.

## 3. JSP elements
- Directives configure translation, such as page, include and taglib.
- Expressions insert a value into output, historically using JSP expression syntax.
- Declarations introduce members into the generated servlet and should be avoided for application state.
- Scriptlets embed Java statements in the page. They are legacy style and should not be used in new learning examples.
- Action elements and custom tags encapsulate presentation operations.

Modern JSP views should use EL and tag libraries rather than scriptlets and declarations.

## 4. Expression Language
EL reads values from page, request, session and application scopes. It supports property access, collection/map access, operators, functions and implicit objects. The EL expression requestScope.displayName reads a request attribute.

EL is not a substitute for validation or authorization. A value being present in a view does not establish that the user is allowed to access it. Escape untrusted content for the relevant output context; HTML escaping alone is not sufficient for JavaScript, CSS or URL contexts.

## 5. Implicit objects and scopes
Common EL implicit objects include pageScope, requestScope, sessionScope, applicationScope, param, paramValues, header, cookie and initParam. Use explicit scope when ambiguity matters. Request attributes are usually preferred for a single rendered view; session scope should contain only state that must span requests.

## 6. JSTL
JSTL provides standard tags for conditional output, iteration, URL handling, internationalization and formatting. The Jakarta tag URIs include jakarta.tags.core and jakarta.tags.fmt. Use c:if, c:choose, c:forEach, c:out and formatting tags rather than Java scriptlets.

The c:out tag can escape XML/HTML-sensitive characters by default in supported usage. Still consider output context and avoid marking untrusted content as unescaped.

## 7. MVC separation
A servlet/controller validates request input, calls application/domain services and places display-ready values into request attributes. It forwards to a JSP under WEB-INF so clients cannot request the view directly. The JSP renders the model with EL and JSTL. The view does not query databases or perform business transactions.

## 8. Includes and tag files
A static include directive is processed during translation. A dynamic include action/request dispatch executes another resource at request time. Tag files and custom tags can package reusable presentation logic. Prefer simple composable views to deeply nested tag structures.

## 9. Error handling and security
Do not print exception stack traces or database details into a page. Render a safe error view with a correlation identifier and log diagnostic details server-side. Escape untrusted values, validate inputs in the controller/service layer, and use CSRF protection for state-changing forms. Do not rely on hidden fields as authorization.

## 10. Compatibility
Jakarta Pages 4.0 uses the Jakarta namespace and is part of the EE 11 platform generation. Older Java EE JSP APIs use javax.*. Container support must match the API level; Tomcat 11 implements Pages 4.0 and Servlet 6.1.
