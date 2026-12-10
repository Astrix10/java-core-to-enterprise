# Jakarta EE — Question Bank

## Beginner
1. What is Jakarta EE?
2. How did J2EE evolve into Jakarta EE?
3. Why did the namespace change from javax to jakarta?
4. What is a Jakarta EE container?
5. What is CDI?
6. What does @Inject do?
7. What is JPA?
8. What does EntityManager represent?
9. What is JTA?
10. What is Jakarta Validation?

## Intermediate
11. Compare @RequestScoped and @ApplicationScoped.
12. What is a CDI qualifier?
13. Explain JPA entity lifecycle states.
14. Compare persist and merge.
15. What is a persistence context?
16. What does @Transactional provide?
17. Explain @Version optimistic locking.
18. What does @PersistenceContext inject?
19. Compare stateless and stateful session beans.
20. What is a message-driven bean?

## Advanced
21. Why is a contextual proxy used by CDI normal scopes?
22. Why should application-scoped beans not retain request state?
23. Distinguish flush and commit.
24. Why can merge return a different managed instance?
25. Explain transaction propagation at a high level.
26. How can lazy-loading fail outside a persistence context?
27. Why should entities generally not be exposed as API response models?
28. Does @Valid replace database constraints?
29. Why is Tomcat not a full Jakarta EE platform server?
30. What compatibility boundary did Jakarta EE 9 introduce?

## Output and reasoning
31. What happens when a managed entity changes before transaction completion?
32. What does @Version detect?
33. Does a JTA transaction automatically make an external HTTP call part of the transaction?
34. What is the typical lifetime of an @ApplicationScoped bean?
35. Does an entity become managed because it was constructed with new?

## Scenario-based
36. A CDI application-scoped service stores the current user ID in a field. What is wrong?
37. A detached entity is passed to merge. Which object should the caller continue using?
38. A transaction updates an entity and then fails validation. What should happen?
39. A web application uses CDI and JPA but runs on plain Tomcat. What capability may be missing?
40. Two concurrent requests update the same account. How can the design prevent lost updates?
