# Jakarta Server Pages (JSP) and JSTL

**Baseline:** Java 21 LTS. **API target:** Jakarta Pages 4.0 / Jakarta EE 11, with Jakarta Standard Tag Library 3.x.

JSP is a server-side view technology. This chapter focuses on how JSP is translated into servlet code and how Expression Language and JSTL keep presentation separate from Java application logic.

## Learning outcomes
- Explain JSP translation, compilation and execution lifecycle.
- Distinguish directives, declarations, scriptlets and expressions.
- Use Expression Language (EL) to access scoped values safely.
- Use JSTL core and formatting tags for view logic.
- Explain implicit objects and page/request/session/application scope.
- Build views without embedding business logic in JSP scriptlets.

## Study sequence
1. Read [theory](theory.md) and [translation internals](internal-working.md).
2. Review [JSP lifecycle diagrams](diagrams/flow-diagrams.md).
3. Inspect the [JSP view lab](examples/README.md).
4. Attempt [questions](questions/questions.md), then review [answers](questions/answers-and-explanations.md).
5. Complete [exercises](exercises/questions.md) and [solution guidance](exercises/solutions/README.md).
6. Practise [interview explanations](interview-preparation.md).

## Version note
Jakarta Pages 4.0 belongs to the Jakarta EE 11 generation. JSTL's Jakarta tag namespace uses URIs such as jakarta.tags.core. Older Java EE JSP/JSTL tutorials commonly use javax.* packages and legacy tag-library URIs; do not mix examples without a deliberate migration.

## Completion checklist
- [ ] Explain how JSP becomes a servlet.
- [ ] Use EL instead of scriptlets for view expressions.
- [ ] Use JSTL for conditional and repeated rendering.
- [ ] Understand scope and implicit objects.
- [ ] Keep business logic in Java components, not JSP pages.
