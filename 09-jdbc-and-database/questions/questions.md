# JDBC — Question Bank

## Beginner
1. What is JDBC?
2. What is the role of a JDBC driver?
3. What does Connection represent?
4. Compare Statement and PreparedStatement.
5. What is ResultSet?
6. Why should JDBC resources be closed?
7. What does auto-commit mean?
8. What is a DataSource?
9. What does executeUpdate return?
10. Why should SQL values be parameterized?

## Intermediate
11. Explain JDBC driver architecture.
12. What is the difference between DriverManager and DataSource?
13. How does try-with-resources help JDBC?
14. Explain commit and rollback.
15. What are the ACID properties?
16. Compare JDBC transaction isolation levels.
17. What is SELECT FOR UPDATE used for?
18. What is connection pooling?
19. What are batch updates?
20. How do you retrieve generated keys?

## Advanced
21. Why can connection pools become exhausted?
22. What is the difference between a logical pooled connection and a physical connection?
23. Explain a lost update and a way to prevent it.
24. Why is binding a value different from concatenating a dynamic identifier?
25. Why can ResultSet fetch size behave differently across drivers?
26. How should connection state be restored in a pooled environment?
27. What is optimistic locking?
28. Why should a transaction not remain open while making an unrelated HTTP call?
29. How should SQLState and vendor error codes be used?
30. What risks arise from sharing a Connection across concurrent requests?

## Output and reasoning
31. What does ResultSet.next return when no more rows exist?
32. Does PreparedStatement automatically parameterize table and column names?
33. What should happen if the second update in a transfer transaction fails?
34. What is the consequence of closing a logical pooled connection?
35. Can JDBC guarantee identical isolation semantics across different database products?

## Scenario-based
36. A method concatenates user input into a WHERE clause. How would you fix it?
37. A service slowly exhausts its connection pool. What evidence would you gather?
38. Two transfers lock accounts in opposite orders. How can deadlock risk be reduced?
39. A ResultSet contains SQL NULL but code reads it with getInt. How can null be detected?
40. A transaction updates two tables and the second operation fails. What must the service guarantee?
