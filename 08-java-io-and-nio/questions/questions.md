# Java I/O and NIO — Question Bank

## Beginner
1. Distinguish InputStream and Reader.
2. When should byte streams be used?
3. Why should a charset be explicit?
4. What does buffering improve?
5. What is Path?
6. What does Files provide?
7. Why use try-with-resources?
8. What is a ByteBuffer?
9. What is the purpose of flip?
10. What is a TCP socket?

## Intermediate
11. Compare File and Path/Files.
12. Explain Buffer capacity, position and limit.
13. What do clear and compact do?
14. What is a Channel?
15. What is a Selector?
16. Compare blocking and non-blocking I/O.
17. Why can FileChannel reads/writes be partial?
18. Why does TCP require application-level message framing?
19. Compare TCP and UDP.
20. Why must Files.lines and Files.walk be closed?

## Advanced
21. Explain a charset decoder's handling of multibyte characters.
22. What state must a non-blocking server retain for partial writes?
23. Why is a readiness notification not a complete-message guarantee?
24. What is a path traversal vulnerability?
25. How can symbolic links complicate path validation?
26. Why should network message lengths be bounded?
27. What is backpressure?
28. Compare direct and heap ByteBuffers conceptually.
29. How does a selector-based event loop scale to many sockets?
30. Why is native Java deserialization unsafe for untrusted data?

## Output and reasoning
31. What are position and limit immediately after flip on a buffer that had three bytes written?
32. Does clear erase the contents of a ByteBuffer?
33. Can one TCP read return fewer bytes than a complete application message?
34. Does write necessarily transfer the entire ByteBuffer?
35. Does UTF-8 encode every Unicode character as one byte?

## Scenario-based
36. A 500 MB file must be copied without loading it all into memory. Which APIs are suitable?
37. A server receives a 4-byte length prefix declaring a multi-gigabyte message. What should it do?
38. A client sees malformed text only on one machine. What environment-dependent issue might exist?
39. A selector loop assumes the entire request is available after one readable event. What is wrong?
40. A user supplies a filename that escapes the intended storage directory. What validation strategy is needed?
