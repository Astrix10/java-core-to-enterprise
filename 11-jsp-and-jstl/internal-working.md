# Internal Working — JSP Translation and Rendering

## Translation and compilation
A JSP is not interpreted as an HTML template with direct Java execution on every line. The container translates JSP syntax, EL and tags into a generated servlet class. That class is compiled, loaded and invoked through the servlet lifecycle. Generated source/class files are container-managed implementation artifacts.

## Request rendering
The generated servlet writes static template segments and evaluates dynamic expressions/tags. EL resolvers locate values in the defined scopes and property model. JSTL tag handlers or equivalent container implementation code perform conditional/iteration operations and write output.

## Scope lookup
Unqualified EL names search scopes in the specified resolution order. Explicit requestScope/sessionScope/applicationScope access makes the intended lifetime visible and reduces accidental shadowing.

## Include behaviour
A translation-time include combines source fragments before servlet generation. A request-time include dispatches to another resource during request processing. Their lifecycle, variable visibility and error behaviour differ.

## Security boundary
Rendering is an output boundary. The JSP engine does not automatically know whether a value belongs in HTML text, an attribute, JavaScript, CSS or a URL. Apply context-appropriate encoding and do not trust data because it originated in a server-side model.
