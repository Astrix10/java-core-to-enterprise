# Jakarta Pages and JSTL — Interview Preparation

## 60-second overview
JSP is a server-side view technology that the container translates into a servlet, compiles and executes. I keep business logic in controllers and services, pass a view model through request attributes, then render with EL and JSTL. I avoid scriptlets and declarations, put protected JSPs under WEB-INF, and treat rendering as a security boundary requiring context-appropriate encoding. Session scope is used only for data that genuinely spans requests.

## High-value distinctions
- JSP source vs generated servlet.
- Translation vs compilation vs execution.
- Directive vs action/tag.
- EL vs scriptlets.
- Static include vs dynamic include.
- Request vs session vs application scope.
- Jakarta tag URIs vs legacy JSTL URIs.
- HTML escaping vs context-specific output encoding.

## Answer pattern
Explain JSP's servlet relationship → describe the controller/view contract → name the scope → mention output encoding and version compatibility.
