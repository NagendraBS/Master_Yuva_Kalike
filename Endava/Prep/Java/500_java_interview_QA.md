# 500 Java Interview Questions & Answers

### 1. [Intermediate] Collections — Concept
**Q:** ArrayList vs LinkedList — when would you choose one over the other?
**A:** ArrayList provides O(1) amortized random access and is cache-friendly, so it's best for read‑heavy lists and append operations.
LinkedList provides O(1) insertions/deletions in the middle if you already have the node reference, but random access is O(n) and it uses more memory.
In practice, prefer ArrayList unless you truly need frequent insertions/removals with iterators in very large lists.

### 2. [Intermediate] Collections — Concept
**Q:** HashMap vs Hashtable?
**A:** HashMap is unsynchronized and allows one null key/many null values; Hashtable is legacy, synchronized at method level, and disallows nulls. Prefer HashMap and wrap with Collections.synchronizedMap or use ConcurrentHashMap for concurrency.

### 3. [Intermediate] Objects — Concept
**Q:** Explain the equals/hashCode contract. Why does it matter in a HashMap?
**A:** If two objects are equal per equals(), they must have the same hashCode(). Hash-based collections use hashCode() to bucket and equals() to resolve collisions. Violating the contract breaks lookups and set semantics.

### 4. [Beginner] Strings — Concept
**Q:** What is the String pool? How does interning work?
**A:** The String pool is a JVM-managed cache of string literals. '"a"' literals are interned at class load time; calling intern() returns a canonical instance from the pool, enabling reference equality and memory reuse for identical strings.

### 5. [Beginner] Language — Concept
**Q:** What does the 'final' keyword do for variables, methods, and classes?
**A:** final variable: single assignment (for fields, the reference can't change but the object can if mutable); final method: cannot be overridden; final class: cannot be subclassed. final fields also have JMM publication guarantees after constructor completes.

### 6. [Intermediate] Design — Concept
**Q:** Benefits of immutability in Java?
**A:** Thread-safety without locking, simpler reasoning, cache-friendliness, safe sharing across threads, and suitability as map keys. Downsides: higher allocation/garbage if naively copied.

### 7. [Advanced] Concurrency — Concept
**Q:** What does 'happens-before' mean in the Java Memory Model?
**A:** It's a guarantee that memory writes by one action are visible to another action. Happens-before edges are established by synchronized blocks, volatile writes→reads, thread start/join, completion of constructors for final fields, etc.

### 8. [Intermediate] Concurrency — Concept
**Q:** volatile vs synchronized — what's the difference?
**A:** volatile gives visibility and ordering for a single variable; no atomicity for compound actions. synchronized gives mutual exclusion AND establishes happens-before on lock release/acquire. Use volatile for simple flags; synchronized/locks for compound state.

### 9. [Intermediate] Concurrency — Concept
**Q:** What is a deadlock and how would you prevent it?
**A:** Deadlock is a cycle of threads waiting for locks held by each other. Prevent by consistent lock ordering, timeouts/tryLock, minimizing lock scope, and using higher-level constructs (e.g., ConcurrentHashMap, actors).

### 10. [Intermediate] Concurrency — Concept
**Q:** ExecutorService vs ForkJoinPool? When to use which?
**A:** ExecutorService is general-purpose thread pooling for tasks; ForkJoinPool targets divide-and-conquer with work-stealing for fine-grained tasks. Use ExecutorService for request-per-task workloads; ForkJoin for recursive, CPU-bound tasks.

### 11. [Intermediate] Streams — Concept
**Q:** When should you use parallel streams?
**A:** Use for CPU-bound, stateless, associative operations on large datasets where splitting is efficient and thread-safety is ensured. Avoid for small streams, I/O-bound tasks, or when ordering/stateful ops dominate.

### 12. [Intermediate] Optional — Concept
**Q:** Optional best practices?
**A:** Use Optional as a return type to model absence; avoid using in fields/parameters/collections. Prefer orElseGet over orElse for expensive defaults; avoid Optional.get without isPresent/ifPresent, or use orElseThrow.

### 13. [Beginner] Exceptions — Concept
**Q:** Checked vs unchecked exceptions — when to use each?
**A:** Checked for recoverable conditions the caller is expected to handle (e.g., I/O). Unchecked for programming errors (IllegalArgumentException, NullPointerException). Don't overuse checked exceptions; consider wrapping to avoid clutter.

### 14. [Beginner] Exceptions — Concept
**Q:** How does try-with-resources work?
**A:** It auto-closes AutoCloseable resources in the reverse order of creation even when exceptions occur. Suppressed exceptions from close() are recorded on the primary exception.

### 15. [Advanced] JVM — Concept
**Q:** What are GC roots in the JVM?
**A:** References from thread stacks, static fields, JNI handles, and active monitors. Reachability from roots determines liveness for garbage collection.

### 16. [Advanced] JVM — Concept
**Q:** Contrast Serial, Parallel, CMS, and G1 GC.
**A:** Serial: single-threaded; Parallel: throughput-optimized stop-the-world; CMS: mostly concurrent old-gen (deprecated); G1: region-based, low-pause, concurrent marking, tunable pause targets; ZGC/Shenandoah: very low pause latencies.

### 17. [Advanced] JVM — Concept
**Q:** How does class loading delegation work?
**A:** The parent-first delegation model: bootstrap→platform→application loaders. A loader asks its parent first; only if not found does it try to load. Custom loaders can break or extend this model.

### 18. [Intermediate] Language — Concept
**Q:** Records vs regular classes?
**A:** Records are transparent carriers for immutable data: compiler generates final fields, constructor, accessors, equals/hashCode/toString. They can't extend other classes and are implicitly final; you can add methods/validation in a compact constructor.

### 19. [Intermediate] Language — Concept
**Q:** What are sealed classes and why use them?
**A:** sealed restricts which classes can extend/implement a type, improving exhaustiveness and control over hierarchies. Use permits to list subtypes; others use non-sealed or final to continue the chain.

### 20. [Beginner] Date/Time — Concept
**Q:** Why prefer java.time over java.util.Date/Calendar?
**A:** java.time is immutable, thread-safe, with clear types (Instant, LocalDate, ZonedDateTime), better APIs, and correct timezone handling via ZoneId. Prefer it for all new code.

### 21. [Intermediate] I/O — Concept
**Q:** NIO vs classic I/O?
**A:** NIO offers channels, buffers, non-blocking I/O, selectors; good for scalable servers. Classic I/O is stream/reader based and simpler for small file ops. NIO.2 adds async file APIs and Path/Files.

### 22. [Advanced] Serialization — Concept
**Q:** Java serialization pitfalls and alternatives?
**A:** Native serialization is brittle, insecure (gadget chains), and versioning-unfriendly. Prefer JSON/Protobuf/Avro or custom externalization; if you must, define serialVersionUID and validate input.

### 23. [Intermediate] Patterns — Concept
**Q:** Thread-safe Singleton implementations?
**A:** Use enum Singleton (best), or static holder (class initialization), or double-checked locking with volatile. Avoid naive lazy with unsynchronized getInstance().

### 24. [Beginner] HTTP/REST — Concept
**Q:** Which HTTP methods are idempotent and why does it matter?
**A:** GET, PUT, DELETE, HEAD, OPTIONS are idempotent; POST and PATCH are not strictly. Idempotency lets clients safely retry without side effects—critical for reliability in distributed systems.

### 25. [Beginner] HTTP/REST — Concept
**Q:** Common REST HTTP status codes you use?
**A:** 200 OK, 201 Created (Location header), 204 No Content, 400 Bad Request, 401 Unauthorized, 403 Forbidden, 404 Not Found, 409 Conflict, 422 Unprocessable, 429 Too Many Requests, 500/502/503/504.

### 26. [Intermediate] Spring — Concept
**Q:** How does Spring manage bean scopes and lifecycles?
**A:** Singleton (default), prototype, request/session/application/websocket in web apps. Lifecycle via @PostConstruct/@PreDestroy or InitializingBean/DisposableBean; proxied scopes for non-singletons.

### 27. [Intermediate] Spring — Concept
**Q:** Field vs constructor injection in Spring?
**A:** Prefer constructor injection for immutability and testability (enforces required deps). Field injection hides dependencies and complicates testing. Setter for optional deps.

### 28. [Advanced] Spring Boot — Concept
**Q:** What is Spring Boot auto-configuration?
**A:** It conditionally configures beans based on classpath, beans, and properties (@Conditional*). You can customize via properties or exclude/override specific auto-configs.

### 29. [Intermediate] JPA/Hibernate — Concept
**Q:** LazyInitializationException — why and fixes?
**A:** Occurs when accessing a lazy association outside an open persistence context (e.g., after session closed). Fix by fetching within transaction, using fetch joins/EntityGraph, DTO projections, or OpenSessionInView (with caution).

### 30. [Intermediate] JPA/Hibernate — Concept
**Q:** First-level vs second-level cache in JPA/Hibernate?
**A:** First-level (Session) is mandatory and per-session identity map; second-level is optional (e.g., EHCache/Redis) shared across sessions. Query cache is separate and stores result sets keyed by query+params.

### 31. [Intermediate] Transactions — Concept
**Q:** Explain transaction isolation levels.
**A:** Read Uncommitted, Read Committed, Repeatable Read, Serializable—tradeoffs across dirty/non-repeatable/phantom reads. Defaults vary (e.g., MySQL InnoDB: Repeatable Read).

### 32. [Advanced] Architecture — Concept
**Q:** When would you consider CQRS over CRUD?
**A:** When read/write workloads and models diverge, enabling independent scaling and specialized read models. Adds complexity; avoid unless there's clear benefit.

### 33. [Intermediate] HTTP/REST — Concept
**Q:** How do you implement idempotent POST in a payment API?
**A:** Use an Idempotency-Key header stored server-side with request hash and result; on retry, return the original result if inputs match. Scope keys per resource and expire after a window.

### 34. [Intermediate] Resilience — Concept
**Q:** What is a circuit breaker and where would you place it?
**A:** A guard that trips on consecutive failures/latency and short-circuits calls for a cooldown, then probes (half-open). Place at the client of a remote call using libraries like Resilience4j/Spring Cloud CircuitBreaker.

### 35. [Intermediate] Database — Concept
**Q:** Offset vs keyset pagination?
**A:** Offset LIMIT is simple but slow at high offsets and unstable; keyset (WHERE > last_seen_id) is faster and stable but requires natural ordering and can't jump to arbitrary pages.

### 36. [Intermediate] Security — Concept
**Q:** Best practices with JWT in microservices?
**A:** Short TTL, rotate signing keys, verify audience/issuer, keep payload minimal (no secrets), prefer reference tokens for revocation when needed, use HTTPS and cookie flags if in browsers.

### 37. [Intermediate] Objects — Concept
**Q:** How would you implement a good hashCode?
**A:** Combine significant fields using a stable algorithm (Objects.hash or 31-based). Ensure equal objects have equal hash codes and avoid using mutable fields that can change while in a hash structure.

### 38. [Beginner] Collections — Concept
**Q:** What is HashMap and when would you use it?
**A:** HashMap is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to HashMap.

### 39. [Intermediate] Collections — Concept
**Q:** Common pitfalls with HashMap?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for HashMap and write tests for edge cases.

### 40. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in HashMap?
**A:** Know creation, configuration, and core operations of HashMap. Practice with realistic code snippets and read the javadoc for nuances.

### 41. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses HashMap.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for HashMap.

### 42. [Beginner] Collections — Concept
**Q:** What is ConcurrentHashMap and when would you use it?
**A:** ConcurrentHashMap is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to ConcurrentHashMap.

### 43. [Intermediate] Collections — Concept
**Q:** Common pitfalls with ConcurrentHashMap?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for ConcurrentHashMap and write tests for edge cases.

### 44. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in ConcurrentHashMap?
**A:** Know creation, configuration, and core operations of ConcurrentHashMap. Practice with realistic code snippets and read the javadoc for nuances.

### 45. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses ConcurrentHashMap.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for ConcurrentHashMap.

### 46. [Beginner] Collections — Concept
**Q:** What is TreeMap and when would you use it?
**A:** TreeMap is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to TreeMap.

### 47. [Intermediate] Collections — Concept
**Q:** Common pitfalls with TreeMap?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for TreeMap and write tests for edge cases.

### 48. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in TreeMap?
**A:** Know creation, configuration, and core operations of TreeMap. Practice with realistic code snippets and read the javadoc for nuances.

### 49. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses TreeMap.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for TreeMap.

### 50. [Beginner] Collections — Concept
**Q:** What is HashSet and when would you use it?
**A:** HashSet is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to HashSet.

### 51. [Intermediate] Collections — Concept
**Q:** Common pitfalls with HashSet?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for HashSet and write tests for edge cases.

### 52. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in HashSet?
**A:** Know creation, configuration, and core operations of HashSet. Practice with realistic code snippets and read the javadoc for nuances.

### 53. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses HashSet.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for HashSet.

### 54. [Beginner] Collections — Concept
**Q:** What is ArrayList and when would you use it?
**A:** ArrayList is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to ArrayList.

### 55. [Intermediate] Collections — Concept
**Q:** Common pitfalls with ArrayList?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for ArrayList and write tests for edge cases.

### 56. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in ArrayList?
**A:** Know creation, configuration, and core operations of ArrayList. Practice with realistic code snippets and read the javadoc for nuances.

### 57. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses ArrayList.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for ArrayList.

### 58. [Beginner] Collections — Concept
**Q:** What is LinkedList and when would you use it?
**A:** LinkedList is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to LinkedList.

### 59. [Intermediate] Collections — Concept
**Q:** Common pitfalls with LinkedList?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for LinkedList and write tests for edge cases.

### 60. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in LinkedList?
**A:** Know creation, configuration, and core operations of LinkedList. Practice with realistic code snippets and read the javadoc for nuances.

### 61. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses LinkedList.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for LinkedList.

### 62. [Beginner] Collections — Concept
**Q:** What is CopyOnWriteArrayList and when would you use it?
**A:** CopyOnWriteArrayList is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to CopyOnWriteArrayList.

### 63. [Intermediate] Collections — Concept
**Q:** Common pitfalls with CopyOnWriteArrayList?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for CopyOnWriteArrayList and write tests for edge cases.

### 64. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in CopyOnWriteArrayList?
**A:** Know creation, configuration, and core operations of CopyOnWriteArrayList. Practice with realistic code snippets and read the javadoc for nuances.

### 65. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses CopyOnWriteArrayList.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for CopyOnWriteArrayList.

### 66. [Beginner] Collections — Concept
**Q:** What is PriorityQueue and when would you use it?
**A:** PriorityQueue is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to PriorityQueue.

### 67. [Intermediate] Collections — Concept
**Q:** Common pitfalls with PriorityQueue?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for PriorityQueue and write tests for edge cases.

### 68. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in PriorityQueue?
**A:** Know creation, configuration, and core operations of PriorityQueue. Practice with realistic code snippets and read the javadoc for nuances.

### 69. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses PriorityQueue.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for PriorityQueue.

### 70. [Beginner] Collections — Concept
**Q:** What is Deque and when would you use it?
**A:** Deque is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Deque.

### 71. [Intermediate] Collections — Concept
**Q:** Common pitfalls with Deque?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Deque and write tests for edge cases.

### 72. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in Deque?
**A:** Know creation, configuration, and core operations of Deque. Practice with realistic code snippets and read the javadoc for nuances.

### 73. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses Deque.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Deque.

### 74. [Beginner] Collections — Concept
**Q:** What is BlockingQueue and when would you use it?
**A:** BlockingQueue is a core concept in Collections. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to BlockingQueue.

### 75. [Intermediate] Collections — Concept
**Q:** Common pitfalls with BlockingQueue?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for BlockingQueue and write tests for edge cases.

### 76. [Intermediate] Collections — Concept
**Q:** Important APIs/methods in BlockingQueue?
**A:** Know creation, configuration, and core operations of BlockingQueue. Practice with realistic code snippets and read the javadoc for nuances.

### 77. [Intermediate] Collections — Code
**Q:** Code: Show a concise example that correctly uses BlockingQueue.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for BlockingQueue.

### 78. [Beginner] Concurrency — Concept
**Q:** What is Thread and when would you use it?
**A:** Thread is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Thread.

### 79. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with Thread?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Thread and write tests for edge cases.

### 80. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in Thread?
**A:** Know creation, configuration, and core operations of Thread. Practice with realistic code snippets and read the javadoc for nuances.

### 81. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses Thread.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Thread.

### 82. [Beginner] Concurrency — Concept
**Q:** What is Runnable and when would you use it?
**A:** Runnable is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Runnable.

### 83. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with Runnable?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Runnable and write tests for edge cases.

### 84. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in Runnable?
**A:** Know creation, configuration, and core operations of Runnable. Practice with realistic code snippets and read the javadoc for nuances.

### 85. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses Runnable.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Runnable.

### 86. [Beginner] Concurrency — Concept
**Q:** What is Callable and when would you use it?
**A:** Callable is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Callable.

### 87. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with Callable?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Callable and write tests for edge cases.

### 88. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in Callable?
**A:** Know creation, configuration, and core operations of Callable. Practice with realistic code snippets and read the javadoc for nuances.

### 89. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses Callable.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Callable.

### 90. [Beginner] Concurrency — Concept
**Q:** What is Future and when would you use it?
**A:** Future is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Future.

### 91. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with Future?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Future and write tests for edge cases.

### 92. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in Future?
**A:** Know creation, configuration, and core operations of Future. Practice with realistic code snippets and read the javadoc for nuances.

### 93. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses Future.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Future.

### 94. [Beginner] Concurrency — Concept
**Q:** What is CompletableFuture and when would you use it?
**A:** CompletableFuture is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to CompletableFuture.

### 95. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with CompletableFuture?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for CompletableFuture and write tests for edge cases.

### 96. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in CompletableFuture?
**A:** Know creation, configuration, and core operations of CompletableFuture. Practice with realistic code snippets and read the javadoc for nuances.

### 97. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses CompletableFuture.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for CompletableFuture.

### 98. [Beginner] Concurrency — Concept
**Q:** What is ReentrantLock and when would you use it?
**A:** ReentrantLock is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to ReentrantLock.

### 99. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with ReentrantLock?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for ReentrantLock and write tests for edge cases.

### 100. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in ReentrantLock?
**A:** Know creation, configuration, and core operations of ReentrantLock. Practice with realistic code snippets and read the javadoc for nuances.

### 101. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses ReentrantLock.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for ReentrantLock.

### 102. [Beginner] Concurrency — Concept
**Q:** What is ReadWriteLock and when would you use it?
**A:** ReadWriteLock is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to ReadWriteLock.

### 103. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with ReadWriteLock?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for ReadWriteLock and write tests for edge cases.

### 104. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in ReadWriteLock?
**A:** Know creation, configuration, and core operations of ReadWriteLock. Practice with realistic code snippets and read the javadoc for nuances.

### 105. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses ReadWriteLock.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for ReadWriteLock.

### 106. [Beginner] Concurrency — Concept
**Q:** What is Semaphore and when would you use it?
**A:** Semaphore is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Semaphore.

### 107. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with Semaphore?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Semaphore and write tests for edge cases.

### 108. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in Semaphore?
**A:** Know creation, configuration, and core operations of Semaphore. Practice with realistic code snippets and read the javadoc for nuances.

### 109. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses Semaphore.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Semaphore.

### 110. [Beginner] Concurrency — Concept
**Q:** What is CountDownLatch and when would you use it?
**A:** CountDownLatch is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to CountDownLatch.

### 111. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with CountDownLatch?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for CountDownLatch and write tests for edge cases.

### 112. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in CountDownLatch?
**A:** Know creation, configuration, and core operations of CountDownLatch. Practice with realistic code snippets and read the javadoc for nuances.

### 113. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses CountDownLatch.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for CountDownLatch.

### 114. [Beginner] Concurrency — Concept
**Q:** What is CyclicBarrier and when would you use it?
**A:** CyclicBarrier is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to CyclicBarrier.

### 115. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with CyclicBarrier?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for CyclicBarrier and write tests for edge cases.

### 116. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in CyclicBarrier?
**A:** Know creation, configuration, and core operations of CyclicBarrier. Practice with realistic code snippets and read the javadoc for nuances.

### 117. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses CyclicBarrier.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for CyclicBarrier.

### 118. [Beginner] Concurrency — Concept
**Q:** What is AtomicInteger and when would you use it?
**A:** AtomicInteger is a core concept in Concurrency. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to AtomicInteger.

### 119. [Intermediate] Concurrency — Concept
**Q:** Common pitfalls with AtomicInteger?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for AtomicInteger and write tests for edge cases.

### 120. [Intermediate] Concurrency — Concept
**Q:** Important APIs/methods in AtomicInteger?
**A:** Know creation, configuration, and core operations of AtomicInteger. Practice with realistic code snippets and read the javadoc for nuances.

### 121. [Intermediate] Concurrency — Code
**Q:** Code: Show a concise example that correctly uses AtomicInteger.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for AtomicInteger.

### 122. [Beginner] Streams/Functional — Concept
**Q:** What is Stream and when would you use it?
**A:** Stream is a core concept in Streams/Functional. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Stream.

### 123. [Intermediate] Streams/Functional — Concept
**Q:** Common pitfalls with Stream?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Stream and write tests for edge cases.

### 124. [Intermediate] Streams/Functional — Concept
**Q:** Important APIs/methods in Stream?
**A:** Know creation, configuration, and core operations of Stream. Practice with realistic code snippets and read the javadoc for nuances.

### 125. [Intermediate] Streams/Functional — Code
**Q:** Code: Show a concise example that correctly uses Stream.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Stream.

### 126. [Beginner] Streams/Functional — Concept
**Q:** What is Collectors and when would you use it?
**A:** Collectors is a core concept in Streams/Functional. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Collectors.

### 127. [Intermediate] Streams/Functional — Concept
**Q:** Common pitfalls with Collectors?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Collectors and write tests for edge cases.

### 128. [Intermediate] Streams/Functional — Concept
**Q:** Important APIs/methods in Collectors?
**A:** Know creation, configuration, and core operations of Collectors. Practice with realistic code snippets and read the javadoc for nuances.

### 129. [Intermediate] Streams/Functional — Code
**Q:** Code: Show a concise example that correctly uses Collectors.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Collectors.

### 130. [Beginner] Streams/Functional — Concept
**Q:** What is map vs flatMap and when would you use it?
**A:** map vs flatMap is a core concept in Streams/Functional. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to map vs flatMap.

### 131. [Intermediate] Streams/Functional — Concept
**Q:** Common pitfalls with map vs flatMap?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for map vs flatMap and write tests for edge cases.

### 132. [Intermediate] Streams/Functional — Concept
**Q:** Important APIs/methods in map vs flatMap?
**A:** Know creation, configuration, and core operations of map vs flatMap. Practice with realistic code snippets and read the javadoc for nuances.

### 133. [Intermediate] Streams/Functional — Code
**Q:** Code: Show a concise example that correctly uses map vs flatMap.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for map vs flatMap.

### 134. [Beginner] Streams/Functional — Concept
**Q:** What is intermediate vs terminal operations and when would you use it?
**A:** intermediate vs terminal operations is a core concept in Streams/Functional. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to intermediate vs terminal operations.

### 135. [Intermediate] Streams/Functional — Concept
**Q:** Common pitfalls with intermediate vs terminal operations?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for intermediate vs terminal operations and write tests for edge cases.

### 136. [Intermediate] Streams/Functional — Concept
**Q:** Important APIs/methods in intermediate vs terminal operations?
**A:** Know creation, configuration, and core operations of intermediate vs terminal operations. Practice with realistic code snippets and read the javadoc for nuances.

### 137. [Intermediate] Streams/Functional — Code
**Q:** Code: Show a concise example that correctly uses intermediate vs terminal operations.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for intermediate vs terminal operations.

### 138. [Beginner] Streams/Functional — Concept
**Q:** What is Optional and when would you use it?
**A:** Optional is a core concept in Streams/Functional. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Optional.

### 139. [Intermediate] Streams/Functional — Concept
**Q:** Common pitfalls with Optional?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Optional and write tests for edge cases.

### 140. [Intermediate] Streams/Functional — Concept
**Q:** Important APIs/methods in Optional?
**A:** Know creation, configuration, and core operations of Optional. Practice with realistic code snippets and read the javadoc for nuances.

### 141. [Intermediate] Streams/Functional — Code
**Q:** Code: Show a concise example that correctly uses Optional.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Optional.

### 142. [Beginner] Streams/Functional — Concept
**Q:** What is Predicate/Function/Supplier and when would you use it?
**A:** Predicate/Function/Supplier is a core concept in Streams/Functional. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Predicate/Function/Supplier.

### 143. [Intermediate] Streams/Functional — Concept
**Q:** Common pitfalls with Predicate/Function/Supplier?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Predicate/Function/Supplier and write tests for edge cases.

### 144. [Intermediate] Streams/Functional — Concept
**Q:** Important APIs/methods in Predicate/Function/Supplier?
**A:** Know creation, configuration, and core operations of Predicate/Function/Supplier. Practice with realistic code snippets and read the javadoc for nuances.

### 145. [Intermediate] Streams/Functional — Code
**Q:** Code: Show a concise example that correctly uses Predicate/Function/Supplier.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Predicate/Function/Supplier.

### 146. [Beginner] Language — Concept
**Q:** What is var (local type inference) and when would you use it?
**A:** var (local type inference) is a core concept in Language. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to var (local type inference).

### 147. [Intermediate] Language — Concept
**Q:** Common pitfalls with var (local type inference)?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for var (local type inference) and write tests for edge cases.

### 148. [Intermediate] Language — Concept
**Q:** Important APIs/methods in var (local type inference)?
**A:** Know creation, configuration, and core operations of var (local type inference). Practice with realistic code snippets and read the javadoc for nuances.

### 149. [Intermediate] Language — Code
**Q:** Code: Show a concise example that correctly uses var (local type inference).
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for var (local type inference).

### 150. [Beginner] Language — Concept
**Q:** What is Generics and when would you use it?
**A:** Generics is a core concept in Language. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Generics.

### 151. [Intermediate] Language — Concept
**Q:** Common pitfalls with Generics?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Generics and write tests for edge cases.

### 152. [Intermediate] Language — Concept
**Q:** Important APIs/methods in Generics?
**A:** Know creation, configuration, and core operations of Generics. Practice with realistic code snippets and read the javadoc for nuances.

### 153. [Intermediate] Language — Code
**Q:** Code: Show a concise example that correctly uses Generics.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Generics.

### 154. [Beginner] Language — Concept
**Q:** What is wildcards (? extends / ? super) and when would you use it?
**A:** wildcards (? extends / ? super) is a core concept in Language. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to wildcards (? extends / ? super).

### 155. [Intermediate] Language — Concept
**Q:** Common pitfalls with wildcards (? extends / ? super)?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for wildcards (? extends / ? super) and write tests for edge cases.

### 156. [Intermediate] Language — Concept
**Q:** Important APIs/methods in wildcards (? extends / ? super)?
**A:** Know creation, configuration, and core operations of wildcards (? extends / ? super). Practice with realistic code snippets and read the javadoc for nuances.

### 157. [Intermediate] Language — Code
**Q:** Code: Show a concise example that correctly uses wildcards (? extends / ? super).
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for wildcards (? extends / ? super).

### 158. [Beginner] Language — Concept
**Q:** What is enum and when would you use it?
**A:** enum is a core concept in Language. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to enum.

### 159. [Intermediate] Language — Concept
**Q:** Common pitfalls with enum?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for enum and write tests for edge cases.

### 160. [Intermediate] Language — Concept
**Q:** Important APIs/methods in enum?
**A:** Know creation, configuration, and core operations of enum. Practice with realistic code snippets and read the javadoc for nuances.

### 161. [Intermediate] Language — Code
**Q:** Code: Show a concise example that correctly uses enum.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for enum.

### 162. [Beginner] Language — Concept
**Q:** What is annotations and when would you use it?
**A:** annotations is a core concept in Language. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to annotations.

### 163. [Intermediate] Language — Concept
**Q:** Common pitfalls with annotations?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for annotations and write tests for edge cases.

### 164. [Intermediate] Language — Concept
**Q:** Important APIs/methods in annotations?
**A:** Know creation, configuration, and core operations of annotations. Practice with realistic code snippets and read the javadoc for nuances.

### 165. [Intermediate] Language — Code
**Q:** Code: Show a concise example that correctly uses annotations.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for annotations.

### 166. [Beginner] Language — Concept
**Q:** What is lambdas and when would you use it?
**A:** lambdas is a core concept in Language. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to lambdas.

### 167. [Intermediate] Language — Concept
**Q:** Common pitfalls with lambdas?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for lambdas and write tests for edge cases.

### 168. [Intermediate] Language — Concept
**Q:** Important APIs/methods in lambdas?
**A:** Know creation, configuration, and core operations of lambdas. Practice with realistic code snippets and read the javadoc for nuances.

### 169. [Intermediate] Language — Code
**Q:** Code: Show a concise example that correctly uses lambdas.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for lambdas.

### 170. [Beginner] Language — Concept
**Q:** What is method references and when would you use it?
**A:** method references is a core concept in Language. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to method references.

### 171. [Intermediate] Language — Concept
**Q:** Common pitfalls with method references?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for method references and write tests for edge cases.

### 172. [Intermediate] Language — Concept
**Q:** Important APIs/methods in method references?
**A:** Know creation, configuration, and core operations of method references. Practice with realistic code snippets and read the javadoc for nuances.

### 173. [Intermediate] Language — Code
**Q:** Code: Show a concise example that correctly uses method references.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for method references.

### 174. [Beginner] JVM/Memory — Concept
**Q:** What is heap vs stack and when would you use it?
**A:** heap vs stack is a core concept in JVM/Memory. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to heap vs stack.

### 175. [Intermediate] JVM/Memory — Concept
**Q:** Common pitfalls with heap vs stack?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for heap vs stack and write tests for edge cases.

### 176. [Intermediate] JVM/Memory — Concept
**Q:** Important APIs/methods in heap vs stack?
**A:** Know creation, configuration, and core operations of heap vs stack. Practice with realistic code snippets and read the javadoc for nuances.

### 177. [Intermediate] JVM/Memory — Code
**Q:** Code: Show a concise example that correctly uses heap vs stack.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for heap vs stack.

### 178. [Beginner] JVM/Memory — Concept
**Q:** What is classloader and when would you use it?
**A:** classloader is a core concept in JVM/Memory. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to classloader.

### 179. [Intermediate] JVM/Memory — Concept
**Q:** Common pitfalls with classloader?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for classloader and write tests for edge cases.

### 180. [Intermediate] JVM/Memory — Concept
**Q:** Important APIs/methods in classloader?
**A:** Know creation, configuration, and core operations of classloader. Practice with realistic code snippets and read the javadoc for nuances.

### 181. [Intermediate] JVM/Memory — Code
**Q:** Code: Show a concise example that correctly uses classloader.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for classloader.

### 182. [Beginner] JVM/Memory — Concept
**Q:** What is GC tuning and when would you use it?
**A:** GC tuning is a core concept in JVM/Memory. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to GC tuning.

### 183. [Intermediate] JVM/Memory — Concept
**Q:** Common pitfalls with GC tuning?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for GC tuning and write tests for edge cases.

### 184. [Intermediate] JVM/Memory — Concept
**Q:** Important APIs/methods in GC tuning?
**A:** Know creation, configuration, and core operations of GC tuning. Practice with realistic code snippets and read the javadoc for nuances.

### 185. [Intermediate] JVM/Memory — Code
**Q:** Code: Show a concise example that correctly uses GC tuning.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for GC tuning.

### 186. [Beginner] JVM/Memory — Concept
**Q:** What is Metaspace and when would you use it?
**A:** Metaspace is a core concept in JVM/Memory. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Metaspace.

### 187. [Intermediate] JVM/Memory — Concept
**Q:** Common pitfalls with Metaspace?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Metaspace and write tests for edge cases.

### 188. [Intermediate] JVM/Memory — Concept
**Q:** Important APIs/methods in Metaspace?
**A:** Know creation, configuration, and core operations of Metaspace. Practice with realistic code snippets and read the javadoc for nuances.

### 189. [Intermediate] JVM/Memory — Code
**Q:** Code: Show a concise example that correctly uses Metaspace.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Metaspace.

### 190. [Beginner] JVM/Memory — Concept
**Q:** What is JIT and when would you use it?
**A:** JIT is a core concept in JVM/Memory. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to JIT.

### 191. [Intermediate] JVM/Memory — Concept
**Q:** Common pitfalls with JIT?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for JIT and write tests for edge cases.

### 192. [Intermediate] JVM/Memory — Concept
**Q:** Important APIs/methods in JIT?
**A:** Know creation, configuration, and core operations of JIT. Practice with realistic code snippets and read the javadoc for nuances.

### 193. [Intermediate] JVM/Memory — Code
**Q:** Code: Show a concise example that correctly uses JIT.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for JIT.

### 194. [Beginner] JVM/Memory — Concept
**Q:** What is escape analysis and when would you use it?
**A:** escape analysis is a core concept in JVM/Memory. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to escape analysis.

### 195. [Intermediate] JVM/Memory — Concept
**Q:** Common pitfalls with escape analysis?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for escape analysis and write tests for edge cases.

### 196. [Intermediate] JVM/Memory — Concept
**Q:** Important APIs/methods in escape analysis?
**A:** Know creation, configuration, and core operations of escape analysis. Practice with realistic code snippets and read the javadoc for nuances.

### 197. [Intermediate] JVM/Memory — Code
**Q:** Code: Show a concise example that correctly uses escape analysis.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for escape analysis.

### 198. [Beginner] I/O/NIO — Concept
**Q:** What is Path & Files and when would you use it?
**A:** Path & Files is a core concept in I/O/NIO. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Path & Files.

### 199. [Intermediate] I/O/NIO — Concept
**Q:** Common pitfalls with Path & Files?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Path & Files and write tests for edge cases.

### 200. [Intermediate] I/O/NIO — Concept
**Q:** Important APIs/methods in Path & Files?
**A:** Know creation, configuration, and core operations of Path & Files. Practice with realistic code snippets and read the javadoc for nuances.

### 201. [Intermediate] I/O/NIO — Code
**Q:** Code: Show a concise example that correctly uses Path & Files.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Path & Files.

### 202. [Beginner] I/O/NIO — Concept
**Q:** What is Channel/Buffer and when would you use it?
**A:** Channel/Buffer is a core concept in I/O/NIO. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Channel/Buffer.

### 203. [Intermediate] I/O/NIO — Concept
**Q:** Common pitfalls with Channel/Buffer?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Channel/Buffer and write tests for edge cases.

### 204. [Intermediate] I/O/NIO — Concept
**Q:** Important APIs/methods in Channel/Buffer?
**A:** Know creation, configuration, and core operations of Channel/Buffer. Practice with realistic code snippets and read the javadoc for nuances.

### 205. [Intermediate] I/O/NIO — Code
**Q:** Code: Show a concise example that correctly uses Channel/Buffer.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Channel/Buffer.

### 206. [Beginner] I/O/NIO — Concept
**Q:** What is Selector and when would you use it?
**A:** Selector is a core concept in I/O/NIO. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Selector.

### 207. [Intermediate] I/O/NIO — Concept
**Q:** Common pitfalls with Selector?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Selector and write tests for edge cases.

### 208. [Intermediate] I/O/NIO — Concept
**Q:** Important APIs/methods in Selector?
**A:** Know creation, configuration, and core operations of Selector. Practice with realistic code snippets and read the javadoc for nuances.

### 209. [Intermediate] I/O/NIO — Code
**Q:** Code: Show a concise example that correctly uses Selector.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Selector.

### 210. [Beginner] I/O/NIO — Concept
**Q:** What is AsynchronousFileChannel and when would you use it?
**A:** AsynchronousFileChannel is a core concept in I/O/NIO. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to AsynchronousFileChannel.

### 211. [Intermediate] I/O/NIO — Concept
**Q:** Common pitfalls with AsynchronousFileChannel?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for AsynchronousFileChannel and write tests for edge cases.

### 212. [Intermediate] I/O/NIO — Concept
**Q:** Important APIs/methods in AsynchronousFileChannel?
**A:** Know creation, configuration, and core operations of AsynchronousFileChannel. Practice with realistic code snippets and read the javadoc for nuances.

### 213. [Intermediate] I/O/NIO — Code
**Q:** Code: Show a concise example that correctly uses AsynchronousFileChannel.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for AsynchronousFileChannel.

### 214. [Beginner] Spring — Concept
**Q:** What is Component scanning and when would you use it?
**A:** Component scanning is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Component scanning.

### 215. [Intermediate] Spring — Concept
**Q:** Common pitfalls with Component scanning?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Component scanning and write tests for edge cases.

### 216. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in Component scanning?
**A:** Know creation, configuration, and core operations of Component scanning. Practice with realistic code snippets and read the javadoc for nuances.

### 217. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses Component scanning.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Component scanning.

### 218. [Beginner] Spring — Concept
**Q:** What is Bean lifecycle and when would you use it?
**A:** Bean lifecycle is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Bean lifecycle.

### 219. [Intermediate] Spring — Concept
**Q:** Common pitfalls with Bean lifecycle?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Bean lifecycle and write tests for edge cases.

### 220. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in Bean lifecycle?
**A:** Know creation, configuration, and core operations of Bean lifecycle. Practice with realistic code snippets and read the javadoc for nuances.

### 221. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses Bean lifecycle.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Bean lifecycle.

### 222. [Beginner] Spring — Concept
**Q:** What is AOP and when would you use it?
**A:** AOP is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to AOP.

### 223. [Intermediate] Spring — Concept
**Q:** Common pitfalls with AOP?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for AOP and write tests for edge cases.

### 224. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in AOP?
**A:** Know creation, configuration, and core operations of AOP. Practice with realistic code snippets and read the javadoc for nuances.

### 225. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses AOP.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for AOP.

### 226. [Beginner] Spring — Concept
**Q:** What is ConfigurationProperties and when would you use it?
**A:** ConfigurationProperties is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to ConfigurationProperties.

### 227. [Intermediate] Spring — Concept
**Q:** Common pitfalls with ConfigurationProperties?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for ConfigurationProperties and write tests for edge cases.

### 228. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in ConfigurationProperties?
**A:** Know creation, configuration, and core operations of ConfigurationProperties. Practice with realistic code snippets and read the javadoc for nuances.

### 229. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses ConfigurationProperties.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for ConfigurationProperties.

### 230. [Beginner] Spring — Concept
**Q:** What is Profiles and when would you use it?
**A:** Profiles is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Profiles.

### 231. [Intermediate] Spring — Concept
**Q:** Common pitfalls with Profiles?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Profiles and write tests for edge cases.

### 232. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in Profiles?
**A:** Know creation, configuration, and core operations of Profiles. Practice with realistic code snippets and read the javadoc for nuances.

### 233. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses Profiles.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Profiles.

### 234. [Beginner] Spring — Concept
**Q:** What is Spring MVC and when would you use it?
**A:** Spring MVC is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Spring MVC.

### 235. [Intermediate] Spring — Concept
**Q:** Common pitfalls with Spring MVC?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Spring MVC and write tests for edge cases.

### 236. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in Spring MVC?
**A:** Know creation, configuration, and core operations of Spring MVC. Practice with realistic code snippets and read the javadoc for nuances.

### 237. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses Spring MVC.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Spring MVC.

### 238. [Beginner] Spring — Concept
**Q:** What is RestTemplate vs WebClient and when would you use it?
**A:** RestTemplate vs WebClient is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to RestTemplate vs WebClient.

### 239. [Intermediate] Spring — Concept
**Q:** Common pitfalls with RestTemplate vs WebClient?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for RestTemplate vs WebClient and write tests for edge cases.

### 240. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in RestTemplate vs WebClient?
**A:** Know creation, configuration, and core operations of RestTemplate vs WebClient. Practice with realistic code snippets and read the javadoc for nuances.

### 241. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses RestTemplate vs WebClient.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for RestTemplate vs WebClient.

### 242. [Beginner] Spring — Concept
**Q:** What is Spring Data JPA and when would you use it?
**A:** Spring Data JPA is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Spring Data JPA.

### 243. [Intermediate] Spring — Concept
**Q:** Common pitfalls with Spring Data JPA?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Spring Data JPA and write tests for edge cases.

### 244. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in Spring Data JPA?
**A:** Know creation, configuration, and core operations of Spring Data JPA. Practice with realistic code snippets and read the javadoc for nuances.

### 245. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses Spring Data JPA.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Spring Data JPA.

### 246. [Beginner] Spring — Concept
**Q:** What is Transactions (@Transactional) and when would you use it?
**A:** Transactions (@Transactional) is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Transactions (@Transactional).

### 247. [Intermediate] Spring — Concept
**Q:** Common pitfalls with Transactions (@Transactional)?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Transactions (@Transactional) and write tests for edge cases.

### 248. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in Transactions (@Transactional)?
**A:** Know creation, configuration, and core operations of Transactions (@Transactional). Practice with realistic code snippets and read the javadoc for nuances.

### 249. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses Transactions (@Transactional).
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Transactions (@Transactional).

### 250. [Beginner] Spring — Concept
**Q:** What is Spring Security and when would you use it?
**A:** Spring Security is a core concept in Spring. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Spring Security.

### 251. [Intermediate] Spring — Concept
**Q:** Common pitfalls with Spring Security?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Spring Security and write tests for edge cases.

### 252. [Intermediate] Spring — Concept
**Q:** Important APIs/methods in Spring Security?
**A:** Know creation, configuration, and core operations of Spring Security. Practice with realistic code snippets and read the javadoc for nuances.

### 253. [Intermediate] Spring — Code
**Q:** Code: Show a concise example that correctly uses Spring Security.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Spring Security.

### 254. [Beginner] Microservices/Cloud — Concept
**Q:** What is Service discovery and when would you use it?
**A:** Service discovery is a core concept in Microservices/Cloud. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Service discovery.

### 255. [Intermediate] Microservices/Cloud — Concept
**Q:** Common pitfalls with Service discovery?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Service discovery and write tests for edge cases.

### 256. [Intermediate] Microservices/Cloud — Concept
**Q:** Important APIs/methods in Service discovery?
**A:** Know creation, configuration, and core operations of Service discovery. Practice with realistic code snippets and read the javadoc for nuances.

### 257. [Intermediate] Microservices/Cloud — Code
**Q:** Code: Show a concise example that correctly uses Service discovery.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Service discovery.

### 258. [Beginner] Microservices/Cloud — Concept
**Q:** What is API gateway and when would you use it?
**A:** API gateway is a core concept in Microservices/Cloud. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to API gateway.

### 259. [Intermediate] Microservices/Cloud — Concept
**Q:** Common pitfalls with API gateway?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for API gateway and write tests for edge cases.

### 260. [Intermediate] Microservices/Cloud — Concept
**Q:** Important APIs/methods in API gateway?
**A:** Know creation, configuration, and core operations of API gateway. Practice with realistic code snippets and read the javadoc for nuances.

### 261. [Intermediate] Microservices/Cloud — Code
**Q:** Code: Show a concise example that correctly uses API gateway.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for API gateway.

### 262. [Beginner] Microservices/Cloud — Concept
**Q:** What is Config server and when would you use it?
**A:** Config server is a core concept in Microservices/Cloud. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Config server.

### 263. [Intermediate] Microservices/Cloud — Concept
**Q:** Common pitfalls with Config server?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Config server and write tests for edge cases.

### 264. [Intermediate] Microservices/Cloud — Concept
**Q:** Important APIs/methods in Config server?
**A:** Know creation, configuration, and core operations of Config server. Practice with realistic code snippets and read the javadoc for nuances.

### 265. [Intermediate] Microservices/Cloud — Code
**Q:** Code: Show a concise example that correctly uses Config server.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Config server.

### 266. [Beginner] Microservices/Cloud — Concept
**Q:** What is Distributed tracing and when would you use it?
**A:** Distributed tracing is a core concept in Microservices/Cloud. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Distributed tracing.

### 267. [Intermediate] Microservices/Cloud — Concept
**Q:** Common pitfalls with Distributed tracing?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Distributed tracing and write tests for edge cases.

### 268. [Intermediate] Microservices/Cloud — Concept
**Q:** Important APIs/methods in Distributed tracing?
**A:** Know creation, configuration, and core operations of Distributed tracing. Practice with realistic code snippets and read the javadoc for nuances.

### 269. [Intermediate] Microservices/Cloud — Code
**Q:** Code: Show a concise example that correctly uses Distributed tracing.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Distributed tracing.

### 270. [Beginner] Microservices/Cloud — Concept
**Q:** What is Message queues (Kafka) and when would you use it?
**A:** Message queues (Kafka) is a core concept in Microservices/Cloud. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Message queues (Kafka).

### 271. [Intermediate] Microservices/Cloud — Concept
**Q:** Common pitfalls with Message queues (Kafka)?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Message queues (Kafka) and write tests for edge cases.

### 272. [Intermediate] Microservices/Cloud — Concept
**Q:** Important APIs/methods in Message queues (Kafka)?
**A:** Know creation, configuration, and core operations of Message queues (Kafka). Practice with realistic code snippets and read the javadoc for nuances.

### 273. [Intermediate] Microservices/Cloud — Code
**Q:** Code: Show a concise example that correctly uses Message queues (Kafka).
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Message queues (Kafka).

### 274. [Beginner] Microservices/Cloud — Concept
**Q:** What is SAGA pattern and when would you use it?
**A:** SAGA pattern is a core concept in Microservices/Cloud. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to SAGA pattern.

### 275. [Intermediate] Microservices/Cloud — Concept
**Q:** Common pitfalls with SAGA pattern?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for SAGA pattern and write tests for edge cases.

### 276. [Intermediate] Microservices/Cloud — Concept
**Q:** Important APIs/methods in SAGA pattern?
**A:** Know creation, configuration, and core operations of SAGA pattern. Practice with realistic code snippets and read the javadoc for nuances.

### 277. [Intermediate] Microservices/Cloud — Code
**Q:** Code: Show a concise example that correctly uses SAGA pattern.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for SAGA pattern.

### 278. [Beginner] Testing/Build — Concept
**Q:** What is JUnit5 and when would you use it?
**A:** JUnit5 is a core concept in Testing/Build. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to JUnit5.

### 279. [Intermediate] Testing/Build — Concept
**Q:** Common pitfalls with JUnit5?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for JUnit5 and write tests for edge cases.

### 280. [Intermediate] Testing/Build — Concept
**Q:** Important APIs/methods in JUnit5?
**A:** Know creation, configuration, and core operations of JUnit5. Practice with realistic code snippets and read the javadoc for nuances.

### 281. [Intermediate] Testing/Build — Code
**Q:** Code: Show a concise example that correctly uses JUnit5.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for JUnit5.

### 282. [Beginner] Testing/Build — Concept
**Q:** What is Mockito and when would you use it?
**A:** Mockito is a core concept in Testing/Build. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Mockito.

### 283. [Intermediate] Testing/Build — Concept
**Q:** Common pitfalls with Mockito?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Mockito and write tests for edge cases.

### 284. [Intermediate] Testing/Build — Concept
**Q:** Important APIs/methods in Mockito?
**A:** Know creation, configuration, and core operations of Mockito. Practice with realistic code snippets and read the javadoc for nuances.

### 285. [Intermediate] Testing/Build — Code
**Q:** Code: Show a concise example that correctly uses Mockito.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Mockito.

### 286. [Beginner] Testing/Build — Concept
**Q:** What is Testcontainers and when would you use it?
**A:** Testcontainers is a core concept in Testing/Build. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Testcontainers.

### 287. [Intermediate] Testing/Build — Concept
**Q:** Common pitfalls with Testcontainers?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Testcontainers and write tests for edge cases.

### 288. [Intermediate] Testing/Build — Concept
**Q:** Important APIs/methods in Testcontainers?
**A:** Know creation, configuration, and core operations of Testcontainers. Practice with realistic code snippets and read the javadoc for nuances.

### 289. [Intermediate] Testing/Build — Code
**Q:** Code: Show a concise example that correctly uses Testcontainers.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Testcontainers.

### 290. [Beginner] Testing/Build — Concept
**Q:** What is Maven vs Gradle and when would you use it?
**A:** Maven vs Gradle is a core concept in Testing/Build. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Maven vs Gradle.

### 291. [Intermediate] Testing/Build — Concept
**Q:** Common pitfalls with Maven vs Gradle?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Maven vs Gradle and write tests for edge cases.

### 292. [Intermediate] Testing/Build — Concept
**Q:** Important APIs/methods in Maven vs Gradle?
**A:** Know creation, configuration, and core operations of Maven vs Gradle. Practice with realistic code snippets and read the javadoc for nuances.

### 293. [Intermediate] Testing/Build — Code
**Q:** Code: Show a concise example that correctly uses Maven vs Gradle.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Maven vs Gradle.

### 294. [Beginner] Database/JPA — Concept
**Q:** What is Entity mappings and when would you use it?
**A:** Entity mappings is a core concept in Database/JPA. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to Entity mappings.

### 295. [Intermediate] Database/JPA — Concept
**Q:** Common pitfalls with Entity mappings?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for Entity mappings and write tests for edge cases.

### 296. [Intermediate] Database/JPA — Concept
**Q:** Important APIs/methods in Entity mappings?
**A:** Know creation, configuration, and core operations of Entity mappings. Practice with realistic code snippets and read the javadoc for nuances.

### 297. [Intermediate] Database/JPA — Code
**Q:** Code: Show a concise example that correctly uses Entity mappings.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for Entity mappings.

### 298. [Beginner] Database/JPA — Concept
**Q:** What is fetch types and when would you use it?
**A:** fetch types is a core concept in Database/JPA. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to fetch types.

### 299. [Intermediate] Database/JPA — Concept
**Q:** Common pitfalls with fetch types?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for fetch types and write tests for edge cases.

### 300. [Intermediate] Database/JPA — Concept
**Q:** Important APIs/methods in fetch types?
**A:** Know creation, configuration, and core operations of fetch types. Practice with realistic code snippets and read the javadoc for nuances.

### 301. [Intermediate] Database/JPA — Code
**Q:** Code: Show a concise example that correctly uses fetch types.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for fetch types.

### 302. [Beginner] Database/JPA — Concept
**Q:** What is cascades and when would you use it?
**A:** cascades is a core concept in Database/JPA. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to cascades.

### 303. [Intermediate] Database/JPA — Concept
**Q:** Common pitfalls with cascades?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for cascades and write tests for edge cases.

### 304. [Intermediate] Database/JPA — Concept
**Q:** Important APIs/methods in cascades?
**A:** Know creation, configuration, and core operations of cascades. Practice with realistic code snippets and read the javadoc for nuances.

### 305. [Intermediate] Database/JPA — Code
**Q:** Code: Show a concise example that correctly uses cascades.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for cascades.

### 306. [Beginner] Database/JPA — Concept
**Q:** What is JPQL vs Criteria API and when would you use it?
**A:** JPQL vs Criteria API is a core concept in Database/JPA. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to JPQL vs Criteria API.

### 307. [Intermediate] Database/JPA — Concept
**Q:** Common pitfalls with JPQL vs Criteria API?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for JPQL vs Criteria API and write tests for edge cases.

### 308. [Intermediate] Database/JPA — Concept
**Q:** Important APIs/methods in JPQL vs Criteria API?
**A:** Know creation, configuration, and core operations of JPQL vs Criteria API. Practice with realistic code snippets and read the javadoc for nuances.

### 309. [Intermediate] Database/JPA — Code
**Q:** Code: Show a concise example that correctly uses JPQL vs Criteria API.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for JPQL vs Criteria API.

### 310. [Beginner] Database/JPA — Concept
**Q:** What is batch inserts and when would you use it?
**A:** batch inserts is a core concept in Database/JPA. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to batch inserts.

### 311. [Intermediate] Database/JPA — Concept
**Q:** Common pitfalls with batch inserts?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for batch inserts and write tests for edge cases.

### 312. [Intermediate] Database/JPA — Concept
**Q:** Important APIs/methods in batch inserts?
**A:** Know creation, configuration, and core operations of batch inserts. Practice with realistic code snippets and read the javadoc for nuances.

### 313. [Intermediate] Database/JPA — Code
**Q:** Code: Show a concise example that correctly uses batch inserts.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for batch inserts.

### 314. [Beginner] Database/JPA — Concept
**Q:** What is N+1 problem and when would you use it?
**A:** N+1 problem is a core concept in Database/JPA. Use it when its properties best match your needs; understand complexity, thread-safety, and typical pitfalls specific to N+1 problem.

### 315. [Intermediate] Database/JPA — Concept
**Q:** Common pitfalls with N+1 problem?
**A:** Misunderstanding performance characteristics, thread-safety assumptions, and misuse of APIs. Always read the javadoc contract for N+1 problem and write tests for edge cases.

### 316. [Intermediate] Database/JPA — Concept
**Q:** Important APIs/methods in N+1 problem?
**A:** Know creation, configuration, and core operations of N+1 problem. Practice with realistic code snippets and read the javadoc for nuances.

### 317. [Intermediate] Database/JPA — Code
**Q:** Code: Show a concise example that correctly uses N+1 problem.
**A:** Provide a minimal, compilable snippet focusing on correctness and resource safety for N+1 problem.

### 318. [Intermediate] Collections — Compare
**Q:** HashMap vs ConcurrentHashMap — key differences?
**A:** HashMap and ConcurrentHashMap differ in purpose and performance. Choose based on access patterns, ordering, and concurrency requirements within Collections.

### 319. [Intermediate] Collections — Compare
**Q:** TreeMap vs HashMap — key differences?
**A:** TreeMap and HashMap differ in purpose and performance. Choose based on access patterns, ordering, and concurrency requirements within Collections.

### 320. [Intermediate] Collections — Compare
**Q:** ArrayList vs Vector — key differences?
**A:** ArrayList and Vector differ in purpose and performance. Choose based on access patterns, ordering, and concurrency requirements within Collections.

### 321. [Intermediate] Concurrency — Compare
**Q:** Future vs CompletableFuture — key differences?
**A:** Future and CompletableFuture differ in purpose and performance. Choose based on access patterns, ordering, and concurrency requirements within Concurrency.

### 322. [Intermediate] Spring — Compare
**Q:** RestTemplate vs WebClient — key differences?
**A:** RestTemplate and WebClient differ in purpose and performance. Choose based on access patterns, ordering, and concurrency requirements within Spring.

### 323. [Intermediate] Database/JPA — Compare
**Q:** JPQL vs Criteria API — key differences?
**A:** JPQL and Criteria API differ in purpose and performance. Choose based on access patterns, ordering, and concurrency requirements within Database/JPA.

### 324. [Intermediate] Testing/Build — Compare
**Q:** Maven vs Gradle — key differences?
**A:** Maven and Gradle differ in purpose and performance. Choose based on access patterns, ordering, and concurrency requirements within Testing/Build.

### 325. [Intermediate] Concurrency — Compare
**Q:** Thread vs ExecutorService — key differences?
**A:** Thread and ExecutorService differ in purpose and performance. Choose based on access patterns, ordering, and concurrency requirements within Concurrency.

### 326. [Intermediate] Concurrency — Scenario
**Q:** A scheduled job occasionally overlaps with itself and corrupts shared state. How do you fix it?
**A:** Enforce single-concurrency via distributed locks (e.g., DB row/Redis/Leader election) or use @Scheduled with LockProvider. Make the critical section atomic and move shared state behind transactions or CAS.

### 327. [Advanced] JPA/Hibernate — Scenario
**Q:** Your /orders API is slow due to N+1 when loading order items. What changes would you make?
**A:** Add fetch joins or EntityGraph for required associations, return DTO projections tailored to the endpoint, and paginate. Verify with Hibernate statistics and SQL logs.

### 328. [Advanced] Resilience — Scenario
**Q:** Intermittent 502s from a downstream service cause request pile‑ups. Steps?
**A:** Add a circuit breaker with timeouts and bulkheads; enable retries with jitter and backoff for idempotent calls; apply request collapsing and client-side caching where safe; observe via tracing/metrics.

### 329. [Intermediate] Security — Scenario
**Q:** You must secure a REST API for internal services. JWT or opaque tokens?
**A:** Prefer opaque reference tokens with introspection if you need revocation/central control; JWT for stateless validation with short TTL and rotation. Validate audience/issuer and use mTLS if internal.

### 330. [Advanced] Performance — Scenario
**Q:** CPU is high after deploying a new release with no traffic increase. How to diagnose?
**A:** Capture thread dumps (jstack), profile CPU (async-profiler/Flight Recorder), look for hot loops/boxing/regex, inspect GC logs for thrash, and verify config changes (pool sizes) and infinite retries.

### 331. [Intermediate] Spring — Scenario
**Q:** A @Transactional method isn't rolling back on a custom checked exception. Why?
**A:** By default Spring rolls back on unchecked exceptions. Configure @Transactional(rollbackFor=YourChecked.class) or throw a RuntimeException wrapper. Also ensure the call goes through the proxy (no self-invocation).

### 332. [Intermediate] Database — Scenario
**Q:** A report query with LIKE '%term%' is slow. How do you speed it up?
**A:** Use full‑text search, trigram indexes, or an external search engine (Elasticsearch). Avoid leading wildcards; or add computed columns for case-insensitive search.

### 333. [Advanced] Distributed — Scenario
**Q:** How do you ensure exactly-once processing for events in a Kafka consumer service?
**A:** Use idempotent consumers with deduplication keys and transactional writes (Kafka transactions + DB outbox/inbox). Prefer at‑least‑once with idempotency over true exactly‑once claims.

### 334. [Intermediate] HTTP/REST — Scenario
**Q:** Clients retry a POST and create duplicate resources. What would you implement?
**A:** Introduce an Idempotency-Key header and store request hash + result server‑side scoped to resource and TTL; return the original response if key repeats.

### 335. [Advanced] JVM — Scenario
**Q:** You see frequent Full GCs and long pauses. What are your next steps?
**A:** Enable GC logging, inspect heap (jcmd/JFR), check allocation rates and large objects, tune heap size, consider G1/ZGC, reduce temporary allocations (e.g., boxing/streams), and fix leaks.

### 336. [Beginner] Language — Concept
**Q:** Explain pass-by-value in Java.
**A:** Java is strictly pass-by-value. For object references, the value passed is the reference copy; reassigning the parameter doesn't affect the caller, but mutating the object does.

### 337. [Beginner] Exceptions — Concept
**Q:** Difference between throw and throws?
**A:** throw actually throws an exception; throws declares that a method may throw it.

### 338. [Beginner] Generics — Concept
**Q:** What is type erasure?
**A:** Generic type information is removed at compile time; the bytecode uses raw types with casts and bridge methods. Hence no List<String>.class.

### 339. [Intermediate] Collections — Concept
**Q:** Why are HashMap keys best immutable?
**A:** If a key's fields used in equals/hashCode change while in the map, lookup breaks. Immutability prevents this class of bugs.

### 340. [Intermediate] Concurrency — Concept
**Q:** What is false sharing?
**A:** Multiple threads updating different variables sharing a cache line cause cache invalidations; mitigate with padding/VarHandle or proper design.

### 341. [Intermediate] Streams — Concept
**Q:** Difference between map and flatMap?
**A:** map transforms each element to one; flatMap flattens streams of elements, enabling one-to-many or optional to stream.

### 342. [Intermediate] Streams — Concept
**Q:** What does Collectors.toMap require to avoid IllegalStateException?
**A:** Provide a merge function when keys can collide and a map supplier when you need a specific map type.

### 343. [Intermediate] Date/Time — Concept
**Q:** Instant vs LocalDateTime vs ZonedDateTime?
**A:** Instant is a point on timeline (UTC), LocalDateTime has no zone/offset, ZonedDateTime binds LocalDateTime with a ZoneId.

### 344. [Advanced] Concurrency — Concept
**Q:** How does ConcurrentHashMap achieve concurrency?
**A:** By using striped bins and CAS operations; table resizing and writes use fine-grained synchronization avoiding global locks.

### 345. [Advanced] JMM — Concept
**Q:** Why is double-checked locking safe only with volatile?
**A:** volatile prevents reordering of writes that could publish a partially constructed object.

### 346. [Intermediate] I/O — Concept
**Q:** Buffered streams — why use them?
**A:** They reduce native I/O calls by accumulating data in memory, improving throughput.

### 347. [Intermediate] Security — Concept
**Q:** Why store passwords with bcrypt/argon2 not SHA‑256?
**A:** Password hash functions are slow and memory-hard to resist brute force; SHA‑256 is fast and unsuitable for password storage.

### 348. [Intermediate] Spring — Concept
**Q:** @Component vs @Bean?
**A:** @Component marks classes for scanning; @Bean declares factory methods inside @Configuration classes.

### 349. [Advanced] Spring — Concept
**Q:** How does AOP work in Spring?
**A:** Through proxies (JDK or CGLIB) that intercept method calls and apply advice based on pointcuts.

### 350. [Advanced] JPA/Hibernate — Concept
**Q:** What does flush() do?
**A:** Synchronizes the persistence context with the database by executing SQL for pending changes; timing depends on FlushMode.

### 351. [Intermediate] Database — Concept
**Q:** What is a covering index?
**A:** An index that includes all columns required by a query so the engine doesn't need to read the base table.

### 352. [Advanced] Performance — Concept
**Q:** What is escape analysis in the JVM?
**A:** The JIT can allocate objects on the stack or eliminate them if they don't escape the method/thread, reducing GC pressure.

### 353. [Beginner] OOP — Concept
**Q:** Explain polymorphism with an example.
**A:** Same method call resolves to different implementations at runtime based on the actual object (e.g., List interface with ArrayList/LinkedList).

### 354. [Intermediate] HTTP/REST — Concept
**Q:** When to return 202 Accepted?
**A:** When you accept a request for asynchronous processing; include a status endpoint/location for tracking.

### 355. [Intermediate] Gradle/Maven — Concept
**Q:** How do you create reproducible builds?
**A:** Pin plugin and dependency versions, use dependency locks, enable build scans, and avoid SNAPSHOTs in release builds.

### 356. [Intermediate] Language — Code
**Q:** What is the output: System.out.println(1 + 2 + "3");
**A:** It prints "33" because left-to-right evaluation adds 1+2 then concatenates with string.

### 357. [Intermediate] Language — Code
**Q:** Output of: System.out.println("3" + 1 + 2);
**A:** "312" — string concatenation first then appends numbers.

### 358. [Intermediate] Exceptions — Code
**Q:** In try/finally without catch, what happens if both throw?
**A:** The exception from finally suppresses the try's unless you capture/suppress; try-with-resources records suppressed exceptions.

### 359. [Intermediate] Collections — Code
**Q:** Why can modifying a list during for-each cause ConcurrentModificationException?
**A:** Fail-fast iterators detect structural modification via modCount; use Iterator.remove or concurrent collections.

### 360. [Advanced] Concurrency — Code
**Q:** Is ++ on AtomicInteger atomic with side effects?
**A:** getAndIncrement() is atomic for the integer but any surrounding read-modify-write of other state still needs coordination.

### 361. [Advanced] Concurrency — Code
**Q:** Why is 'double-checked locking' broken without volatile?
**A:** Reordering can publish a partially constructed object; volatile prevents that by adding memory barriers.

### 362. [Intermediate] Streams — Concept
**Q:** How does short‑circuiting work in streams?
**A:** Operations like anyMatch/findFirst limit traversal by stopping early when the condition is met.

### 363. [Intermediate] Streams — Concept
**Q:** When do streams preserve encounter order?
**A:** Ordered sources (lists, arrays) preserve order unless unordered() is called; some operations require order, impacting performance.

### 364. [Advanced] Streams — Concept
**Q:** Why avoid stateful lambdas?
**A:** They can break parallelism and ordering guarantees, causing race conditions and poor performance.

### 365. [Intermediate] Optional — Concept
**Q:** Optional vs null — when to use which?
**A:** Use Optional to model possibly absent return values in APIs; don't use it for fields/serialization or in performance‑critical paths.

### 366. [Advanced] Concurrency — Concept
**Q:** What is a memory barrier?
**A:** A CPU/JIT construct that enforces ordering/visibility of memory operations (e.g., from volatile or locks).

### 367. [Advanced] Concurrency — Concept
**Q:** Explain ABA problem.
**A:** CAS sees value A→B→A as unchanged; solve with version stamps/AtomicStampedReference.

### 368. [Intermediate] JVM — Concept
**Q:** What is biased locking?
**A:** An optimization to avoid CAS for uncontended locks by biasing the lock to a thread; may be disabled in newer JDKs.

### 369. [Intermediate] JVM — Concept
**Q:** What is Metaspace?
**A:** Area where class metadata lives (native memory). It grows dynamically; tune with MaxMetaspaceSize.

### 370. [Intermediate] I/O — Concept
**Q:** Difference between InputStream and Reader?
**A:** Streams are byte‑based; Readers/Writers are character‑based with charset decoding/encoding.

### 371. [Intermediate] Security — Concept
**Q:** What is CSRF and a common defense?
**A:** Cross‑Site Request Forgery forces a victim to send authenticated requests; defend with same‑site cookies and CSRF tokens.

### 372. [Intermediate] Security — Concept
**Q:** CORS — what problem does it solve?
**A:** A browser policy that controls cross‑origin requests; servers set headers (Access‑Control‑Allow‑*) to permit safe access.

### 373. [Intermediate] Spring — Concept
**Q:** @RestController vs @Controller?
**A:** @RestController = @Controller + @ResponseBody by default for methods, returning JSON/XML directly.

### 374. [Intermediate] Spring — Concept
**Q:** Exception handling in Spring MVC?
**A:** Use @ControllerAdvice with @ExceptionHandler/ResponseEntityExceptionHandler to centralize error responses.

### 375. [Intermediate] Spring — Concept
**Q:** Validation in Spring Boot?
**A:** Use Bean Validation (jakarta.validation) annotations and @Valid/@Validated; customize with ConstraintValidator.

### 376. [Advanced] Spring — Concept
**Q:** What is BeanPostProcessor used for?
**A:** To hook into bean initialization and modify/replace beans (e.g., proxies). Powerful but should be used sparingly.

### 377. [Intermediate] JPA/Hibernate — Concept
**Q:** Difference between merge and persist?
**A:** persist makes a transient entity managed; merge copies state into a managed instance and returns it. merge works with detached entities.

### 378. [Advanced] JPA/Hibernate — Concept
**Q:** Optimistic vs pessimistic locking?
**A:** Optimistic uses version checks and retries; pessimistic acquires DB locks to prevent conflicts. Choose based on contention and business needs.

### 379. [Intermediate] Database — Concept
**Q:** What is a transaction savepoint?
**A:** A marker to which you can roll back partially within a transaction.

### 380. [Intermediate] HTTP/REST — Concept
**Q:** Why use ETags?
**A:** For cache validation and conditional requests (If‑None‑Match) to reduce bandwidth and support optimistic concurrency.

### 381. [Beginner] OOP — Concept
**Q:** Explain encapsulation and its benefits.
**A:** Encapsulation hides internal state behind a stable API, enabling invariants and easier refactoring.

### 382. [Beginner] OOP — Concept
**Q:** What is inheritance and when can it hurt?
**A:** Inheritance models 'is‑a' but can create tight coupling and fragile bases; favor composition for flexibility.

### 383. [Beginner] OOP — Concept
**Q:** What is composition over inheritance?
**A:** Prefer assembling behavior via fields/delegation instead of subclassing; improves modularity and testability.

### 384. [Intermediate] Generics — Concept
**Q:** PECS rule for generics?
**A:** Producer Extends, Consumer Super: use ? extends T for producers, ? super T for consumers.

### 385. [Intermediate] Generics — Concept
**Q:** Why can't you create new T()?
**A:** Due to type erasure the concrete type is unknown at runtime; pass Class<T> or factory instead.

### 386. [Advanced] Concurrency — Concept
**Q:** What are spurious wakeups?
**A:** Threads waiting on Object.wait/Condition.await may wake without notify; always wait in a loop that rechecks the condition.

### 387. [Advanced] JVM — Concept
**Q:** Safepoints — what and why?
**A:** Program points where all threads stop to let the JVM perform GC/deoptimization, etc. Too many can hurt latency.

### 388. [Intermediate] Performance — Concept
**Q:** Big‑O of common collections?
**A:** ArrayList get O(1), insert O(n); LinkedList get O(n), insert with node O(1); HashMap get/put avg O(1), worst O(n); TreeMap O(log n).

### 389. [Intermediate] Serialization — Concept
**Q:** Why prefer JSON/Protobuf over Java serialization?
**A:** They are language‑neutral, safer, versionable, and often faster/smaller.

### 390. [Intermediate] Build — Concept
**Q:** What is a BOM (Bill of Materials) in Maven?
**A:** A dependency management POM that centralizes coherent versions; import it to keep versions aligned.

### 391. [Intermediate] Collections — BestPractice
**Q:** Design a safe usage pattern for HashMap.
**A:** Show initialization, common pitfalls, and how to test behavior.

### 392. [Intermediate] Collections — BestPractice
**Q:** What are the performance characteristics of HashMap under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 393. [Intermediate] Collections — BestPractice
**Q:** How would you write unit tests for code using HashMap?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 394. [Intermediate] Collections — BestPractice
**Q:** What runtime metrics would you track for HashMap in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 395. [Intermediate] Collections — BestPractice
**Q:** How would you migrate legacy code to adopt HashMap safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 396. [Intermediate] Collections — BestPractice
**Q:** What common bugs appear when using HashMap?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 397. [Intermediate] Collections — BestPractice
**Q:** Which alternatives to HashMap would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 398. [Intermediate] Collections — BestPractice
**Q:** How does HashMap interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 399. [Intermediate] Collections — BestPractice
**Q:** What are security concerns involving HashMap?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 400. [Intermediate] Collections — BestPractice
**Q:** How would you teach HashMap to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 401. [Intermediate] Collections — BestPractice
**Q:** Design a safe usage pattern for ConcurrentHashMap.
**A:** Show initialization, common pitfalls, and how to test behavior.

### 402. [Intermediate] Collections — BestPractice
**Q:** What are the performance characteristics of ConcurrentHashMap under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 403. [Intermediate] Collections — BestPractice
**Q:** How would you write unit tests for code using ConcurrentHashMap?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 404. [Intermediate] Collections — BestPractice
**Q:** What runtime metrics would you track for ConcurrentHashMap in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 405. [Intermediate] Collections — BestPractice
**Q:** How would you migrate legacy code to adopt ConcurrentHashMap safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 406. [Intermediate] Collections — BestPractice
**Q:** What common bugs appear when using ConcurrentHashMap?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 407. [Intermediate] Collections — BestPractice
**Q:** Which alternatives to ConcurrentHashMap would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 408. [Intermediate] Collections — BestPractice
**Q:** How does ConcurrentHashMap interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 409. [Intermediate] Collections — BestPractice
**Q:** What are security concerns involving ConcurrentHashMap?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 410. [Intermediate] Collections — BestPractice
**Q:** How would you teach ConcurrentHashMap to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 411. [Intermediate] Concurrency — BestPractice
**Q:** Design a safe usage pattern for CompletableFuture.
**A:** Show initialization, common pitfalls, and how to test behavior.

### 412. [Intermediate] Concurrency — BestPractice
**Q:** What are the performance characteristics of CompletableFuture under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 413. [Intermediate] Concurrency — BestPractice
**Q:** How would you write unit tests for code using CompletableFuture?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 414. [Intermediate] Concurrency — BestPractice
**Q:** What runtime metrics would you track for CompletableFuture in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 415. [Intermediate] Concurrency — BestPractice
**Q:** How would you migrate legacy code to adopt CompletableFuture safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 416. [Intermediate] Concurrency — BestPractice
**Q:** What common bugs appear when using CompletableFuture?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 417. [Intermediate] Concurrency — BestPractice
**Q:** Which alternatives to CompletableFuture would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 418. [Intermediate] Concurrency — BestPractice
**Q:** How does CompletableFuture interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 419. [Intermediate] Concurrency — BestPractice
**Q:** What are security concerns involving CompletableFuture?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 420. [Intermediate] Concurrency — BestPractice
**Q:** How would you teach CompletableFuture to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 421. [Intermediate] Concurrency — BestPractice
**Q:** Design a safe usage pattern for ExecutorService.
**A:** Show initialization, common pitfalls, and how to test behavior.

### 422. [Intermediate] Concurrency — BestPractice
**Q:** What are the performance characteristics of ExecutorService under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 423. [Intermediate] Concurrency — BestPractice
**Q:** How would you write unit tests for code using ExecutorService?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 424. [Intermediate] Concurrency — BestPractice
**Q:** What runtime metrics would you track for ExecutorService in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 425. [Intermediate] Concurrency — BestPractice
**Q:** How would you migrate legacy code to adopt ExecutorService safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 426. [Intermediate] Concurrency — BestPractice
**Q:** What common bugs appear when using ExecutorService?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 427. [Intermediate] Concurrency — BestPractice
**Q:** Which alternatives to ExecutorService would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 428. [Intermediate] Concurrency — BestPractice
**Q:** How does ExecutorService interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 429. [Intermediate] Concurrency — BestPractice
**Q:** What are security concerns involving ExecutorService?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 430. [Intermediate] Concurrency — BestPractice
**Q:** How would you teach ExecutorService to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 431. [Intermediate] Streams/Functional — BestPractice
**Q:** Design a safe usage pattern for Streams.
**A:** Show initialization, common pitfalls, and how to test behavior.

### 432. [Intermediate] Streams/Functional — BestPractice
**Q:** What are the performance characteristics of Streams under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 433. [Intermediate] Streams/Functional — BestPractice
**Q:** How would you write unit tests for code using Streams?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 434. [Intermediate] Streams/Functional — BestPractice
**Q:** What runtime metrics would you track for Streams in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 435. [Intermediate] Streams/Functional — BestPractice
**Q:** How would you migrate legacy code to adopt Streams safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 436. [Intermediate] Streams/Functional — BestPractice
**Q:** What common bugs appear when using Streams?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 437. [Intermediate] Streams/Functional — BestPractice
**Q:** Which alternatives to Streams would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 438. [Intermediate] Streams/Functional — BestPractice
**Q:** How does Streams interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 439. [Intermediate] Streams/Functional — BestPractice
**Q:** What are security concerns involving Streams?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 440. [Intermediate] Streams/Functional — BestPractice
**Q:** How would you teach Streams to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 441. [Intermediate] Streams/Functional — BestPractice
**Q:** Design a safe usage pattern for Optional.
**A:** Show initialization, common pitfalls, and how to test behavior.

### 442. [Intermediate] Streams/Functional — BestPractice
**Q:** What are the performance characteristics of Optional under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 443. [Intermediate] Streams/Functional — BestPractice
**Q:** How would you write unit tests for code using Optional?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 444. [Intermediate] Streams/Functional — BestPractice
**Q:** What runtime metrics would you track for Optional in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 445. [Intermediate] Streams/Functional — BestPractice
**Q:** How would you migrate legacy code to adopt Optional safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 446. [Intermediate] Streams/Functional — BestPractice
**Q:** What common bugs appear when using Optional?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 447. [Intermediate] Streams/Functional — BestPractice
**Q:** Which alternatives to Optional would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 448. [Intermediate] Streams/Functional — BestPractice
**Q:** How does Optional interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 449. [Intermediate] Streams/Functional — BestPractice
**Q:** What are security concerns involving Optional?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 450. [Intermediate] Streams/Functional — BestPractice
**Q:** How would you teach Optional to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 451. [Intermediate] Language — BestPractice
**Q:** Design a safe usage pattern for Records.
**A:** Show initialization, common pitfalls, and how to test behavior.

### 452. [Intermediate] Language — BestPractice
**Q:** What are the performance characteristics of Records under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 453. [Intermediate] Language — BestPractice
**Q:** How would you write unit tests for code using Records?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 454. [Intermediate] Language — BestPractice
**Q:** What runtime metrics would you track for Records in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 455. [Intermediate] Language — BestPractice
**Q:** How would you migrate legacy code to adopt Records safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 456. [Intermediate] Language — BestPractice
**Q:** What common bugs appear when using Records?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 457. [Intermediate] Language — BestPractice
**Q:** Which alternatives to Records would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 458. [Intermediate] Language — BestPractice
**Q:** How does Records interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 459. [Intermediate] Language — BestPractice
**Q:** What are security concerns involving Records?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 460. [Intermediate] Language — BestPractice
**Q:** How would you teach Records to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 461. [Intermediate] Language — BestPractice
**Q:** Design a safe usage pattern for Sealed classes.
**A:** Show initialization, common pitfalls, and how to test behavior.

### 462. [Intermediate] Language — BestPractice
**Q:** What are the performance characteristics of Sealed classes under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 463. [Intermediate] Language — BestPractice
**Q:** How would you write unit tests for code using Sealed classes?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 464. [Intermediate] Language — BestPractice
**Q:** What runtime metrics would you track for Sealed classes in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 465. [Intermediate] Language — BestPractice
**Q:** How would you migrate legacy code to adopt Sealed classes safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 466. [Intermediate] Language — BestPractice
**Q:** What common bugs appear when using Sealed classes?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 467. [Intermediate] Language — BestPractice
**Q:** Which alternatives to Sealed classes would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 468. [Intermediate] Language — BestPractice
**Q:** How does Sealed classes interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 469. [Intermediate] Language — BestPractice
**Q:** What are security concerns involving Sealed classes?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 470. [Intermediate] Language — BestPractice
**Q:** How would you teach Sealed classes to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 471. [Intermediate] JVM/Memory — BestPractice
**Q:** Design a safe usage pattern for GC (G1/ZGC).
**A:** Show initialization, common pitfalls, and how to test behavior.

### 472. [Intermediate] JVM/Memory — BestPractice
**Q:** What are the performance characteristics of GC (G1/ZGC) under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 473. [Intermediate] JVM/Memory — BestPractice
**Q:** How would you write unit tests for code using GC (G1/ZGC)?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 474. [Intermediate] JVM/Memory — BestPractice
**Q:** What runtime metrics would you track for GC (G1/ZGC) in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 475. [Intermediate] JVM/Memory — BestPractice
**Q:** How would you migrate legacy code to adopt GC (G1/ZGC) safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 476. [Intermediate] JVM/Memory — BestPractice
**Q:** What common bugs appear when using GC (G1/ZGC)?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 477. [Intermediate] JVM/Memory — BestPractice
**Q:** Which alternatives to GC (G1/ZGC) would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 478. [Intermediate] JVM/Memory — BestPractice
**Q:** How does GC (G1/ZGC) interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 479. [Intermediate] JVM/Memory — BestPractice
**Q:** What are security concerns involving GC (G1/ZGC)?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 480. [Intermediate] JVM/Memory — BestPractice
**Q:** How would you teach GC (G1/ZGC) to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 481. [Intermediate] Spring — BestPractice
**Q:** Design a safe usage pattern for Spring Boot Auto-Configuration.
**A:** Show initialization, common pitfalls, and how to test behavior.

### 482. [Intermediate] Spring — BestPractice
**Q:** What are the performance characteristics of Spring Boot Auto-Configuration under contention?
**A:** Discuss big‑O, memory overhead, and impact of contention/false sharing or lock granularity.

### 483. [Intermediate] Spring — BestPractice
**Q:** How would you write unit tests for code using Spring Boot Auto-Configuration?
**A:** Use test doubles, deterministic schedulers, and verify behavior at boundaries.

### 484. [Intermediate] Spring — BestPractice
**Q:** What runtime metrics would you track for Spring Boot Auto-Configuration in production?
**A:** Capture latency, error rates, saturation, and resource usage; expose via Micrometer/JFR where applicable.

### 485. [Intermediate] Spring — BestPractice
**Q:** How would you migrate legacy code to adopt Spring Boot Auto-Configuration safely?
**A:** Start with a thin adapter, add tests, migrate incrementally behind feature flags.

### 486. [Intermediate] Spring — BestPractice
**Q:** What common bugs appear when using Spring Boot Auto-Configuration?
**A:** Race conditions, resource leaks, misuse of APIs, and misunderstandings of contracts.

### 487. [Intermediate] Spring — BestPractice
**Q:** Which alternatives to Spring Boot Auto-Configuration would you evaluate?
**A:** List viable choices, tradeoffs, and when to pick each.

### 488. [Intermediate] Spring — BestPractice
**Q:** How does Spring Boot Auto-Configuration interact with the Java Memory Model?
**A:** Explain visibility, ordering, and safe publication concerns.

### 489. [Intermediate] Spring — BestPractice
**Q:** What are security concerns involving Spring Boot Auto-Configuration?
**A:** Validate inputs, avoid injection, and consider authn/z and secrets handling; restrict serialization where relevant.

### 490. [Intermediate] Spring — BestPractice
**Q:** How would you teach Spring Boot Auto-Configuration to a junior developer?
**A:** Start with the problem it solves, show a tiny example, and give them a checklist of dos/don'ts.

### 491. [Beginner] General — Concept
**Q:** Explain hash code in depth.
**A:** Provide definition, typical usage, and a realistic pitfall.

### 492. [Intermediate] General — Concept
**Q:** What mistakes do candidates make around equals?
**A:** They mix up semantics, ignore contracts, and fail to test edge cases.

### 493. [Intermediate] General — Concept
**Q:** How do you test code involving toString?
**A:** Write focused unit tests for boundaries and use integration tests with Testcontainers where external systems are involved.

### 494. [Beginner] General — Concept
**Q:** Give a scenario where Streams pipeline fails and how to fix it.
**A:** Describe a concrete failure mode and a mitigation with tradeoffs.

### 495. [Intermediate] General — Concept
**Q:** Explain Collectors in depth.
**A:** Provide definition, typical usage, and a realistic pitfall.

### 496. [Intermediate] General — Concept
**Q:** What mistakes do candidates make around JPA Entity?
**A:** They mix up semantics, ignore contracts, and fail to test edge cases.

### 497. [Beginner] General — Concept
**Q:** How do you test code involving Transaction?
**A:** Write focused unit tests for boundaries and use integration tests with Testcontainers where external systems are involved.

### 498. [Intermediate] General — Concept
**Q:** Give a scenario where HTTP status fails and how to fix it.
**A:** Describe a concrete failure mode and a mitigation with tradeoffs.

### 499. [Intermediate] General — Concept
**Q:** Explain GC tuning in depth.
**A:** Provide definition, typical usage, and a realistic pitfall.

### 500. [Beginner] General — Concept
**Q:** What mistakes do candidates make around Thread pool?
**A:** They mix up semantics, ignore contracts, and fail to test edge cases.
