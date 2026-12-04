# Java + Spring/Spring Boot Interview: 500 Questions with Answers

*Generated on 2025-11-06 06:25:33*

This guide is organized into curated fundamentals and scenario-based questions. Answers are concise and industry-focused. Use the table of contents to jump to topics.

## Part A — Curated Q&A (100)

**Q1. What is the difference between JDK, JRE, and JVM?**

JDK (Development Kit) = JRE + compilers/tools; JRE (Runtime Environment) = libraries + JVM to run apps; JVM executes bytecode on a specific platform.

---

**Q2. Explain heap vs stack memory in Java.**

Stack holds method frames and primitive/local references (LIFO, thread-owned). Heap holds objects shared across threads; managed by GC.

---

**Q3. How does '==', '.equals()', and 'hashCode()' differ?**

'==' compares references for objects; '.equals()' compares logical equality; 'hashCode()' supports hash-based collections—equal objects must have equal hash codes.

---

**Q4. What is immutability and why is String immutable?**

Immutable objects cannot change state after creation. String is immutable for security (classloading/URLs), caching (intern pool), and thread-safety.

---

**Q5. When would you use a StringBuilder vs StringBuffer?**

StringBuilder is non-synchronized (faster) for single-threaded use; StringBuffer is synchronized for legacy multi-threaded contexts.

---

**Q6. Explain autoboxing/unboxing pitfalls.**

Boxing creates objects; '==' on wrappers compares references; caching in [-128..127]; beware NullPointerException when unboxing null and performance overhead.

---

**Q7. What are records in Java?**

Records are concise immutable data carriers with generated 'equals', 'hashCode', and 'toString'. They can declare compact constructors and validation logic.

---

**Q8. What are sealed classes?**

Sealed classes restrict which other classes may extend them, enabling exhaustive pattern matching and safer hierarchies.

---

**Q9. Describe switch expressions (Java 14+).**

Switch can return a value, uses '->' labels and 'yield', prevents fall-through by default, and supports pattern matching (preview in later versions).

---

**Q10. What is a functional interface?**

An interface with a single abstract method (SAM). Examples: Runnable, Callable, Comparator; annotated with @FunctionalInterface.

---

**Q11. Explain Optional best practices.**

Use Optional for return types to model absence; avoid fields/params; don't call get() blindly—use orElse, orElseGet, orElseThrow, map/flatMap.

---

**Q12. What is a volatile variable?**

It guarantees visibility and ordering of reads/writes but not atomicity for compound actions; often paired with atomic classes or synchronization.

---

**Q13. Explain happens-before relationship.**

A guarantee that memory writes by one thread are visible to another (e.g., via locks, volatile, thread start/join). It defines Java memory model ordering.

---

**Q14. What is a deadlock and how do you avoid it?**

Deadlock occurs when threads hold resources the others need in a cycle. Avoid with lock ordering, timeouts, tryLock, minimizing lock scope, or using STM.

---

**Q15. How does a thread pool improve performance?**

It reuses worker threads to execute tasks, reducing creation overhead and providing back-pressure via bounded queues and rejection policies.

---

**Q16. Explain CompletableFuture vs ExecutorService.**

ExecutorService executes Runnables/Callables; CompletableFuture composes async pipelines with callbacks, chaining, combining, and timeouts.

---

**Q17. What is backpressure?**

A mechanism where consumers signal producers to slow down; in Java reactive streams (Flow, Reactor) it’s implemented via request(n).

---

**Q18. What are checked vs unchecked exceptions?**

Checked must be declared/handled (compile-time); unchecked (RuntimeException) are programming errors or unrecoverable. Favor unchecked for programmer errors.

---

**Q19. What is try-with-resources?**

A construct that auto-closes AutoCloseable resources deterministically, even on exceptions, reducing boilerplate and leaks.

---

**Q20. Explain the difference between final, finally, and finalize.**

'final' is a modifier; 'finally' executes after try/catch; 'finalize()' was GC hook (deprecated/removed—avoid).

---

**Q21. How do ArrayList and LinkedList differ?**

ArrayList offers O(1) random access and amortized O(1) append; LinkedList has O(1) insert/delete at ends but poor cache locality and O(n) access.

---

**Q22. Explain HashMap internals (Java 8+).**

Buckets array of nodes; when a bucket grows beyond threshold, it treeifies to red-black tree; uses hash spreader and resize on load factor.

---

**Q23. Why must equals and hashCode be consistent?**

Because hash-based collections rely on stable hashing; inconsistent methods cause lost entries and lookup failures.

---

**Q24. What is ConcurrentHashMap’s concurrency strategy?**

Uses striped bins and CAS; per-bin locks only on structural changes; operations are non-blocking where possible, with safe publication of values.

---

**Q25. How do you remove duplicates with streams?**

Use stream.distinct(), or toSet(), or custom key-based distinct with a stateful predicate or groupingBy collector.

---

**Q26. Stream map vs flatMap?**

map transforms one-to-one; flatMap flattens nested streams/collections (one-to-many).

---

**Q27. Parallel streams: when and when not?**

Use for large, stateless, associative operations with cheap boxing and no contention; avoid for small collections, IO-bound, or shared state.

---

**Q28. What is Collectors.groupingBy vs partitioningBy?**

groupingBy groups by key (n-way); partitioningBy splits into true/false (2-way).

---

**Q29. How to create an unmodifiable collection?**

Use List.of/Set.of/Map.of (immutable) or Collections.unmodifiableX (view). Beware UnsupportedOperationException on mutation.

---

**Q30. Explain Comparator thenComparing, reversed, nullsFirst.**

Comparator combinators allow multi-level sorting and null handling declaratively.

---

**Q31. What is a spliterator?**

A splitable iterator with characteristics (SIZED, ORDERED, etc.) enabling efficient parallel processing.

---

**Q32. What is the difference between peek and map in streams?**

peek is for debugging/side-effects; map transforms elements. Overusing peek is a code smell.

---

**Q33. How do you avoid N+1 with streams and JPA?**

Do not lazily traverse relationships in streams; use JOIN FETCH queries or entity graphs to prefetch data.

---

**Q34. What is the cost of boxing in streams?**

Boxed streams (Stream<Integer>) allocate per element; prefer IntStream/LongStream/DoubleStream for numeric pipelines.

---

**Q35. Explain reduce vs collect.**

reduce combines elements into a single value; collect is a mutable reduction into a container (e.g., list, map).

---

**Q36. How does garbage collection work in HotSpot?**

Generational heap (young/old) with collectors like G1/ZGC/Shenandoah; stop-the-world phases; concurrent marking; evacuation; tuning via -Xms/-Xmx and collector flags.

---

**Q37. When would you choose G1 vs ZGC?**

G1 balances throughput and pause targets; ZGC aims for ultra-low pauses (<10ms) on large heaps with concurrent relocation—Java 15+ production ready.

---

**Q38. What causes OutOfMemoryError: Metaspace?**

Classloader leaks or too many classes. Fix by unloading (stop reloading), reducing dynamic proxies, increasing -XX:MaxMetaspaceSize, or using CDS.

---

**Q39. How do classloaders work in Java?**

Parent delegation model: bootstrap -> platform -> application; custom loaders for isolation; affects resource loading and type identity.

---

**Q40. What are soft, weak, and phantom references?**

Soft: cleared under memory pressure (caches); Weak: cleared at next GC (maps); Phantom: post-mortem cleanup via ReferenceQueue.

---

**Q41. Explain escape analysis and scalar replacement.**

JIT can allocate on stack and eliminate objects if they don’t escape; reduces GC pressure and improves performance.

---

**Q42. What is JIT compilation?**

Hot methods compiled to native code with profiling feedback; tiered compilation mixes C1 (client) and C2 (server) compilers.

---

**Q43. How do you take a heap dump and analyze it?**

Use -XX:+HeapDumpOnOutOfMemoryError or jcmd/jmap to dump; analyze with Eclipse MAT/VisualVM/YourKit to find leak suspects/dominator trees.

---

**Q44. What is biased locking?**

An optimization to avoid atomic operations for uncontested locks; removed/disabled in recent Java versions due to limited benefit.

---

**Q45. How to size thread pools?**

CPU-bound: threads ≈ cores; IO-bound: threads > cores based on blocking fraction; measure and tune; prefer bounded queues and timeouts.

---

**Q46. Explain Inversion of Control and Dependency Injection.**

IoC transfers control of object creation/wiring to the container; DI injects dependencies via constructor, setter, or field (constructor preferred).

---

**Q47. What are Spring bean scopes?**

singleton, prototype, request, session, application, websocket. In Boot, singleton is default.

---

**Q48. Constructor vs field injection?**

Constructor injection is immutable, testable, and safe for nulls/circular deps; field injection hides dependencies and complicates testing—avoid.

---

**Q49. What is BeanPostProcessor?**

A hook to modify beans after instantiation/before initialization; used by proxies (@Transactional, @Async) and custom wiring.

---

**Q50. Explain @Configuration and @Bean.**

@Configuration marks source of bean definitions; @Bean methods define beans; proxyBeanMethods controls inter-bean method calls.

---

**Q51. How does component scanning work?**

Using @ComponentScan to detect stereotypes (@Component, @Service, @Repository, @Controller) in packages and register beans.

---

**Q52. Difference between @Component and @Bean?**

@Component is classpath scanning; @Bean is factory method inside @Configuration; both produce beans, used in different contexts.

---

**Q53. What is @Primary and @Qualifier?**

@Primary marks default candidate; @Qualifier disambiguates when multiple beans of same type exist.

---

**Q54. Explain AOP in Spring.**

Aspect-Oriented Programming: cross-cutting concerns via advice (before/after/around), pointcuts, proxies (JDK/CGLIB).

---

**Q55. When does @Transactional work and when not?**

It works on public methods called from outside via proxy; internal self-invocation bypasses proxy; method visibility and final classes matter.

---

**Q56. Propagation and isolation in @Transactional?**

Propagation defines transactional boundaries (REQUIRED, REQUIRES_NEW, etc.); isolation controls visibility (READ_COMMITTED, REPEATABLE_READ, SERIALIZABLE).

---

**Q57. What is circular dependency and how to fix?**

Two beans depend on each other; break by refactoring to interfaces/factories, use setter injection, or @Lazy to defer.

---

**Q58. Explain @Value and externalized configuration.**

Inject props from application.properties/yaml, env vars, command-line args; use @ConfigurationProperties for type-safe binding.

---

**Q59. What is the difference between FactoryBean and BeanFactory?**

BeanFactory is the container; FactoryBean is a bean that produces other objects; getBean returns product unless &name for FactoryBean itself.

---

**Q60. How does @Async work?**

Creates proxies to execute methods on task executors; requires @EnableAsync and non-self calls; returns void/Future/CompletableFuture.

---

**Q61. Difference between @Controller and @RestController?**

@RestController = @Controller + @ResponseBody by default; suitable for JSON APIs; @Controller for MVC views.

---

**Q62. How to handle validation in Spring MVC?**

Use Bean Validation with @Valid and constraint annotations; BindingResult captures errors; customize with Validator or ControllerAdvice.

---

**Q63. What is @ControllerAdvice and @ExceptionHandler?**

Global exception handling and data binding; map exceptions to ResponseEntity with consistent error structure.

---

**Q64. How to implement pagination and sorting?**

Use Pageable/Page with Spring Data; expose page, size, sort params; return Page<T> or Slice<T>.

---

**Q65. How to set CORS for a REST API?**

Use @CrossOrigin on controllers or a global CorsConfigurationSource/Filter; configure allowed origins, methods, and headers.

---

**Q66. How to stream large file downloads?**

Use ResponseEntity with InputStreamResource/StreamingResponseBody; set Content-Disposition and buffer sizes; avoid loading fully in memory.

---

**Q67. How to version REST APIs?**

Path-based (/v1), header-based, or media-type versioning; prefer URI versioning for simplicity and caching.

---

**Q68. Idempotency in REST: how to design?**

PUT and DELETE should be idempotent; for POST, use idempotency keys and deduplication to avoid duplicates in retries.

---

**Q69. ETag and conditional requests?**

Use ETag/If-None-Match to support caching and 304 responses; compute stable hashes of representations.

---

**Q70. HATEOAS in Spring?**

Use Spring HATEOAS to add links and affordances; helpful for discoverability but often skipped for simple APIs.

---

**Q71. Entity states in JPA?**

Transient, Managed (Persistent), Detached, Removed. Transitions occur via persist, merge, remove, flush, detach, clear.

---

**Q72. Difference between persist and merge?**

persist makes a new entity managed; merge copies state into a managed instance and returns it; merge works for detached instances.

---

**Q73. What causes LazyInitializationException?**

Accessing a LAZY association outside of an open persistence context/session; fix with fetch join, OpenSessionInView, DTO projection, or explicit fetch.

---

**Q74. What is the N+1 query problem?**

One query loads parents, then N queries load children; fix with JOIN FETCH, batch fetching, or entity graphs.

---

**Q75. Optimistic vs pessimistic locking?**

Optimistic uses @Version field to detect conflicts; pessimistic uses database locks to prevent conflicts; choose based on contention.

---

**Q76. How to write custom queries in Spring Data JPA?**

Use @Query JPQL/native queries, specs (Specification), Querydsl, or method-name-derived queries.

---

**Q77. DTO projection vs entity exposure?**

Expose DTOs to control payload and avoid lazy loading traps; use interface-based projections or JPQL constructor expressions.

---

**Q78. What are cascades in JPA?**

Cascade types (PERSIST, MERGE, REMOVE, REFRESH, DETACH) propagate operations from parent to children; use carefully to avoid wide deletes.

---

**Q79. How to handle transactions with Spring Data?**

Use @Transactional at service layer; repository methods are not transactional by default unless annotated; readOnly optimizes some paths.

---

**Q80. What is fetch join?**

JPQL 'JOIN FETCH' retrieves associations in one query; not allowed in count queries or pagination by default due to duplicates.

---

**Q81. Batch size and fetch size tuning?**

hibernate.jdbc.batch_size batches writes; hibernate.default_batch_fetch_size helps read-side for collections; set statement fetchSize for drivers.

---

**Q82. Why prefer UUID over Long IDs in microservices?**

UUIDs avoid coordination across services and are safer for data exposure; but larger and slower indexes than numeric IDs.

---

**Q83. What is @EntityGraph?**

Defines named/inline graphs to control fetch plans without changing queries.

---

**Q84. When to use native queries?**

For vendor-specific features, performance-critical SQL, or complex projections—ensure portability and mapping.

---

**Q85. How to handle schema migrations?**

Use Flyway or Liquibase for versioned, repeatable migrations; disable Hibernate auto DDL in prod.

---

**Q86. What is auto-configuration in Spring Boot?**

Conditional bean registration based on classpath and properties; driven by @SpringBootApplication and META-INF/spring.factories (or auto-config imports).

---

**Q87. How do profiles work in Spring Boot?**

Activate via spring.profiles.active; use application-{profile}.properties/yaml; @Profile on beans; support group profiles.

---

**Q88. What is the role of Actuator?**

Provides endpoints (/health, /info, /metrics, /env, /prometheus) for monitoring and operations; secure and expose selectively.

---

**Q89. How to externalize configuration securely?**

Use environment variables, mounted volumes, config server/Secrets; avoid committing secrets; support placeholders and property precedence.

---

**Q90. How to configure logging in Boot?**

Use Logback or Log4j2; set levels in properties; add JSON appenders; use MDC for correlation IDs.

---

**Q91. What is Spring Boot starter?**

Opinionated dependency bundles (spring-boot-starter-web, data-jpa, security, actuator) to reduce boilerplate.

---

**Q92. How to build a fat jar?**

Use spring-boot-maven/gradle plugin to repackage; supports layers for Docker images; embedded Tomcat/Netty/Undertow.

---

**Q93. How do you tune Tomcat thread pool?**

Set server.tomcat.threads.max, accept-count, connection-timeout; match to CPU, expected concurrency, and DB pool size.

---

**Q94. How to configure HikariCP?**

Use spring.datasource.hikari.*; set maximumPoolSize, minimumIdle, connectionTimeout, idleTimeout, maxLifetime; size relative to DB and workload.

---

**Q95. Graceful shutdown in Boot?**

Enable server.shutdown=graceful; ensure request timeouts; coordinate with Kubernetes preStop hooks and terminationGracePeriodSeconds.

---

**Q96. What is Spring Cloud Config?**

Centralized external configuration with Git/other backends; clients refresh via /actuator/refresh or Spring Cloud Bus.

---

**Q97. Service discovery options?**

Eureka/Consul/Kubernetes DNS; clients use LoadBalancer/Feign; prefer platform-native discovery in Kubernetes.

---

**Q98. Resilience in Boot apps?**

Use Resilience4j for circuit breakers, rate limiters, bulkheads, retries; expose metrics; test failure modes.

---

**Q99. How to containerize a Boot app efficiently?**

Use layered jars, jlink/CRaC/native images (GraalVM) for startup; slim base images; run as non-root; set memory/CPU limits and JVM flags.

---

**Q100. What are native images with GraalVM?**

Ahead-of-time compilation into a single binary with fast startup/low memory; requires configuration for reflection/proxies/resources.

---

**Q101. Difference between authentication and authorization?**

Authentication verifies identity; authorization grants permissions to resources post-authentication.

---

**Q102. How does Spring Security filter chain work?**

Series of servlet filters handling security contexts, authentication, CSRF, session, headers; ordered and customizable.

---

**Q103. What is CSRF and how to protect?**

Cross-Site Request Forgery—use CSRF tokens for state-changing requests on cookie-based sessions; disable for stateless JWT APIs.

---

**Q104. JWT pros and cons?**

Pros: stateless, scalable; Cons: token revocation and size; sign strongly and set short expirations with refresh tokens.

---

**Q105. How to configure method security?**

Enable @EnableMethodSecurity and use @PreAuthorize/@PostAuthorize; integrate with role/authority hierarchy.

---

**Q106. Password storage best practices?**

Use BCrypt/Argon2 with strength factors; never store plain text; use peppering and rate limiting.

---

**Q107. How to handle CORS in a secure API?**

Restrict allowed origins, methods, headers; avoid '*' with credentials; preflight cache; validate at gateway.

---

**Q108. OAuth2 authorization code flow?**

Client directs user to authorization server, obtains code, exchanges for tokens; uses PKCE for public clients.

---

**Q109. How to secure Actuator endpoints?**

Expose minimal endpoints; require auth; separate management port; restrict sensitive info in /env and /beans.

---

**Q110. What is SecurityContext and how is it propagated?**

Holds Authentication; in async/reactive, use DelegatingSecurityContext / Reactor Context to propagate.

---

**Q111. What is the Saga pattern?**

Distributed transactions via a sequence of local transactions with compensations; choreography or orchestration styles.

---

**Q112. What is the Outbox pattern?**

Write events to an outbox table in the same transaction as state change; a relay publishes to the broker ensuring atomicity.

---

**Q113. Circuit breaker vs retry?**

Retry deals with transient failures; circuit breaker prevents cascading failures by opening after thresholds and recovering via half-open probes.

---

**Q114. Bulkhead pattern?**

Isolate resources (thread pools/queues) per dependency to prevent one failure from exhausting all resources.

---

**Q115. Idempotency in distributed systems?**

Design operations to be safely retried using natural keys, dedup tables, or idempotency keys with TTLs.

---

**Q116. Eventual consistency trade-offs?**

Lower coordination latency and higher availability at the cost of temporary stale reads and complex reconciliation.

---

**Q117. API Gateway responsibilities?**

Routing, auth, rate limiting, aggregation, TLS termination, observability; avoid business logic in the gateway.

---

**Q118. How do you trace a request across services?**

Use distributed tracing (OpenTelemetry), propagate trace/span IDs via headers, visualize in Jaeger/Zipkin.

---

**Q119. Blue‑green vs canary deployment?**

Blue‑green swaps entire environment; canary rolls out to a subset of traffic with metrics-based promotion/rollback.

---

**Q120. How to handle schema evolution in event streams?**

Use schema registry, backward/forward compatibility, versioned topics, and consumer tolerance of unknown fields.

---

## Part B — Scenario-Based Q&A (400)

**Q101. A REST endpoint suddenly returns HTTP 500 in production — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q102. A REST endpoint suddenly returns HTTP 500 in production — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q103. A REST endpoint suddenly returns HTTP 500 in production — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q104. A REST endpoint suddenly returns HTTP 500 in production — stack: Redis cache (variant 1)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q105. A REST endpoint suddenly returns HTTP 500 in production — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q106. High CPU usage on the application pods — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q107. High CPU usage on the application pods — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q108. High CPU usage on the application pods — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q109. High CPU usage on the application pods — stack: Redis cache (variant 1)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q110. High CPU usage on the application pods — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q111. Memory leak suspected (increasing heap) — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q112. Memory leak suspected (increasing heap) — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q113. Memory leak suspected (increasing heap) — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q114. Memory leak suspected (increasing heap) — stack: Redis cache (variant 1)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q115. Memory leak suspected (increasing heap) — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q116. Database response times have spiked — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q117. Database response times have spiked — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q118. Database response times have spiked — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q119. Database response times have spiked — stack: Redis cache (variant 1)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q120. Database response times have spiked — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q121. Thread pool exhaustion (RejectedExecutionException) — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q122. Thread pool exhaustion (RejectedExecutionException) — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q123. Thread pool exhaustion (RejectedExecutionException) — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q124. Thread pool exhaustion (RejectedExecutionException) — stack: Redis cache (variant 1)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q125. Thread pool exhaustion (RejectedExecutionException) — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q126. N+1 queries detected in a critical endpoint — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q127. N+1 queries detected in a critical endpoint — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q128. N+1 queries detected in a critical endpoint — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q129. N+1 queries detected in a critical endpoint — stack: Redis cache (variant 1)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q130. N+1 queries detected in a critical endpoint — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q131. Circuit breaker is open for a downstream service — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q132. Circuit breaker is open for a downstream service — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q133. Circuit breaker is open for a downstream service — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q134. Circuit breaker is open for a downstream service — stack: Redis cache (variant 1)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q135. Circuit breaker is open for a downstream service — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q136. JWT-based auth keeps failing for valid users — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q137. JWT-based auth keeps failing for valid users — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q138. JWT-based auth keeps failing for valid users — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q139. JWT-based auth keeps failing for valid users — stack: Redis cache (variant 1)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q140. JWT-based auth keeps failing for valid users — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q141. Kafka consumer lag growing — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q142. Kafka consumer lag growing — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q143. Kafka consumer lag growing — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q144. Kafka consumer lag growing — stack: Redis cache (variant 1)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q145. Kafka consumer lag growing — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q146. Kubernetes readiness probes flapping — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q147. Kubernetes readiness probes flapping — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q148. Kubernetes readiness probes flapping — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q149. Kubernetes readiness probes flapping — stack: Redis cache (variant 1)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q150. Kubernetes readiness probes flapping — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q151. Flyway migration failed on deploy — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q152. Flyway migration failed on deploy — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q153. Flyway migration failed on deploy — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q154. Flyway migration failed on deploy — stack: Redis cache (variant 1)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q155. Flyway migration failed on deploy — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q156. LazyInitializationException in production logs — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q157. LazyInitializationException in production logs — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q158. LazyInitializationException in production logs — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q159. LazyInitializationException in production logs — stack: Redis cache (variant 1)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q160. LazyInitializationException in production logs — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q161. HTTP 429 Too Many Requests from gateway — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q162. HTTP 429 Too Many Requests from gateway — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q163. HTTP 429 Too Many Requests from gateway — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q164. HTTP 429 Too Many Requests from gateway — stack: Redis cache (variant 1)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q165. HTTP 429 Too Many Requests from gateway — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q166. GC pauses causing latency spikes — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q167. GC pauses causing latency spikes — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q168. GC pauses causing latency spikes — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q169. GC pauses causing latency spikes — stack: Redis cache (variant 1)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q170. GC pauses causing latency spikes — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q171. CORS preflight failing for browsers — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q172. CORS preflight failing for browsers — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q173. CORS preflight failing for browsers — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q174. CORS preflight failing for browsers — stack: Redis cache (variant 1)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q175. CORS preflight failing for browsers — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q176. Connection pool exhaustion (Hikari) — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q177. Connection pool exhaustion (Hikari) — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q178. Connection pool exhaustion (Hikari) — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q179. Connection pool exhaustion (Hikari) — stack: Redis cache (variant 1)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q180. Connection pool exhaustion (Hikari) — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q181. Message duplication in event processing — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q182. Message duplication in event processing — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q183. Message duplication in event processing — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q184. Message duplication in event processing — stack: Redis cache (variant 1)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q185. Message duplication in event processing — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q186. OptimisticLockException frequency increased — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q187. OptimisticLockException frequency increased — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q188. OptimisticLockException frequency increased — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q189. OptimisticLockException frequency increased — stack: Redis cache (variant 1)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q190. OptimisticLockException frequency increased — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q191. Time zone/DST bugs in date handling — stack: MySQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q192. Time zone/DST bugs in date handling — stack: PostgreSQL + JPA + Hibernate (variant 1)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q193. Time zone/DST bugs in date handling — stack: MongoDB + Spring Data (variant 1)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q194. Time zone/DST bugs in date handling — stack: Redis cache (variant 1)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q195. Time zone/DST bugs in date handling — stack: Apache Kafka (variant 1)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q196. A REST endpoint suddenly returns HTTP 500 in production — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q197. A REST endpoint suddenly returns HTTP 500 in production — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q198. A REST endpoint suddenly returns HTTP 500 in production — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q199. A REST endpoint suddenly returns HTTP 500 in production — stack: Redis cache (variant 2)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q200. A REST endpoint suddenly returns HTTP 500 in production — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q201. High CPU usage on the application pods — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q202. High CPU usage on the application pods — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q203. High CPU usage on the application pods — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q204. High CPU usage on the application pods — stack: Redis cache (variant 2)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q205. High CPU usage on the application pods — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q206. Memory leak suspected (increasing heap) — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q207. Memory leak suspected (increasing heap) — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q208. Memory leak suspected (increasing heap) — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q209. Memory leak suspected (increasing heap) — stack: Redis cache (variant 2)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q210. Memory leak suspected (increasing heap) — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q211. Database response times have spiked — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q212. Database response times have spiked — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q213. Database response times have spiked — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q214. Database response times have spiked — stack: Redis cache (variant 2)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q215. Database response times have spiked — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q216. Thread pool exhaustion (RejectedExecutionException) — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q217. Thread pool exhaustion (RejectedExecutionException) — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q218. Thread pool exhaustion (RejectedExecutionException) — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q219. Thread pool exhaustion (RejectedExecutionException) — stack: Redis cache (variant 2)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q220. Thread pool exhaustion (RejectedExecutionException) — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q221. N+1 queries detected in a critical endpoint — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q222. N+1 queries detected in a critical endpoint — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q223. N+1 queries detected in a critical endpoint — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q224. N+1 queries detected in a critical endpoint — stack: Redis cache (variant 2)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q225. N+1 queries detected in a critical endpoint — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q226. Circuit breaker is open for a downstream service — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q227. Circuit breaker is open for a downstream service — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q228. Circuit breaker is open for a downstream service — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q229. Circuit breaker is open for a downstream service — stack: Redis cache (variant 2)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q230. Circuit breaker is open for a downstream service — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q231. JWT-based auth keeps failing for valid users — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q232. JWT-based auth keeps failing for valid users — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q233. JWT-based auth keeps failing for valid users — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q234. JWT-based auth keeps failing for valid users — stack: Redis cache (variant 2)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q235. JWT-based auth keeps failing for valid users — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q236. Kafka consumer lag growing — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q237. Kafka consumer lag growing — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q238. Kafka consumer lag growing — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q239. Kafka consumer lag growing — stack: Redis cache (variant 2)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q240. Kafka consumer lag growing — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q241. Kubernetes readiness probes flapping — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q242. Kubernetes readiness probes flapping — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q243. Kubernetes readiness probes flapping — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q244. Kubernetes readiness probes flapping — stack: Redis cache (variant 2)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q245. Kubernetes readiness probes flapping — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q246. Flyway migration failed on deploy — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q247. Flyway migration failed on deploy — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q248. Flyway migration failed on deploy — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q249. Flyway migration failed on deploy — stack: Redis cache (variant 2)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q250. Flyway migration failed on deploy — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q251. LazyInitializationException in production logs — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q252. LazyInitializationException in production logs — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q253. LazyInitializationException in production logs — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q254. LazyInitializationException in production logs — stack: Redis cache (variant 2)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q255. LazyInitializationException in production logs — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q256. HTTP 429 Too Many Requests from gateway — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q257. HTTP 429 Too Many Requests from gateway — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q258. HTTP 429 Too Many Requests from gateway — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q259. HTTP 429 Too Many Requests from gateway — stack: Redis cache (variant 2)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q260. HTTP 429 Too Many Requests from gateway — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q261. GC pauses causing latency spikes — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q262. GC pauses causing latency spikes — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q263. GC pauses causing latency spikes — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q264. GC pauses causing latency spikes — stack: Redis cache (variant 2)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q265. GC pauses causing latency spikes — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q266. CORS preflight failing for browsers — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q267. CORS preflight failing for browsers — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q268. CORS preflight failing for browsers — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q269. CORS preflight failing for browsers — stack: Redis cache (variant 2)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q270. CORS preflight failing for browsers — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q271. Connection pool exhaustion (Hikari) — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q272. Connection pool exhaustion (Hikari) — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q273. Connection pool exhaustion (Hikari) — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q274. Connection pool exhaustion (Hikari) — stack: Redis cache (variant 2)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q275. Connection pool exhaustion (Hikari) — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q276. Message duplication in event processing — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q277. Message duplication in event processing — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q278. Message duplication in event processing — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q279. Message duplication in event processing — stack: Redis cache (variant 2)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q280. Message duplication in event processing — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q281. OptimisticLockException frequency increased — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q282. OptimisticLockException frequency increased — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q283. OptimisticLockException frequency increased — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q284. OptimisticLockException frequency increased — stack: Redis cache (variant 2)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q285. OptimisticLockException frequency increased — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q286. Time zone/DST bugs in date handling — stack: MySQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q287. Time zone/DST bugs in date handling — stack: PostgreSQL + JPA + Hibernate (variant 2)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q288. Time zone/DST bugs in date handling — stack: MongoDB + Spring Data (variant 2)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q289. Time zone/DST bugs in date handling — stack: Redis cache (variant 2)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q290. Time zone/DST bugs in date handling — stack: Apache Kafka (variant 2)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q291. A REST endpoint suddenly returns HTTP 500 in production — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q292. A REST endpoint suddenly returns HTTP 500 in production — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q293. A REST endpoint suddenly returns HTTP 500 in production — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q294. A REST endpoint suddenly returns HTTP 500 in production — stack: Redis cache (variant 3)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q295. A REST endpoint suddenly returns HTTP 500 in production — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q296. High CPU usage on the application pods — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q297. High CPU usage on the application pods — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q298. High CPU usage on the application pods — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q299. High CPU usage on the application pods — stack: Redis cache (variant 3)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q300. High CPU usage on the application pods — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q301. Memory leak suspected (increasing heap) — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q302. Memory leak suspected (increasing heap) — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q303. Memory leak suspected (increasing heap) — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q304. Memory leak suspected (increasing heap) — stack: Redis cache (variant 3)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q305. Memory leak suspected (increasing heap) — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q306. Database response times have spiked — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q307. Database response times have spiked — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q308. Database response times have spiked — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q309. Database response times have spiked — stack: Redis cache (variant 3)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q310. Database response times have spiked — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q311. Thread pool exhaustion (RejectedExecutionException) — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q312. Thread pool exhaustion (RejectedExecutionException) — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q313. Thread pool exhaustion (RejectedExecutionException) — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q314. Thread pool exhaustion (RejectedExecutionException) — stack: Redis cache (variant 3)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q315. Thread pool exhaustion (RejectedExecutionException) — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q316. N+1 queries detected in a critical endpoint — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q317. N+1 queries detected in a critical endpoint — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q318. N+1 queries detected in a critical endpoint — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q319. N+1 queries detected in a critical endpoint — stack: Redis cache (variant 3)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q320. N+1 queries detected in a critical endpoint — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q321. Circuit breaker is open for a downstream service — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q322. Circuit breaker is open for a downstream service — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q323. Circuit breaker is open for a downstream service — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q324. Circuit breaker is open for a downstream service — stack: Redis cache (variant 3)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q325. Circuit breaker is open for a downstream service — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q326. JWT-based auth keeps failing for valid users — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q327. JWT-based auth keeps failing for valid users — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q328. JWT-based auth keeps failing for valid users — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q329. JWT-based auth keeps failing for valid users — stack: Redis cache (variant 3)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q330. JWT-based auth keeps failing for valid users — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q331. Kafka consumer lag growing — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q332. Kafka consumer lag growing — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q333. Kafka consumer lag growing — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q334. Kafka consumer lag growing — stack: Redis cache (variant 3)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q335. Kafka consumer lag growing — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q336. Kubernetes readiness probes flapping — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q337. Kubernetes readiness probes flapping — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q338. Kubernetes readiness probes flapping — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q339. Kubernetes readiness probes flapping — stack: Redis cache (variant 3)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q340. Kubernetes readiness probes flapping — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q341. Flyway migration failed on deploy — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q342. Flyway migration failed on deploy — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q343. Flyway migration failed on deploy — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q344. Flyway migration failed on deploy — stack: Redis cache (variant 3)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q345. Flyway migration failed on deploy — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q346. LazyInitializationException in production logs — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q347. LazyInitializationException in production logs — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q348. LazyInitializationException in production logs — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q349. LazyInitializationException in production logs — stack: Redis cache (variant 3)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q350. LazyInitializationException in production logs — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q351. HTTP 429 Too Many Requests from gateway — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q352. HTTP 429 Too Many Requests from gateway — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q353. HTTP 429 Too Many Requests from gateway — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q354. HTTP 429 Too Many Requests from gateway — stack: Redis cache (variant 3)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q355. HTTP 429 Too Many Requests from gateway — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q356. GC pauses causing latency spikes — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q357. GC pauses causing latency spikes — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q358. GC pauses causing latency spikes — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q359. GC pauses causing latency spikes — stack: Redis cache (variant 3)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q360. GC pauses causing latency spikes — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q361. CORS preflight failing for browsers — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q362. CORS preflight failing for browsers — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q363. CORS preflight failing for browsers — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q364. CORS preflight failing for browsers — stack: Redis cache (variant 3)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q365. CORS preflight failing for browsers — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q366. Connection pool exhaustion (Hikari) — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q367. Connection pool exhaustion (Hikari) — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q368. Connection pool exhaustion (Hikari) — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q369. Connection pool exhaustion (Hikari) — stack: Redis cache (variant 3)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q370. Connection pool exhaustion (Hikari) — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q371. Message duplication in event processing — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q372. Message duplication in event processing — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q373. Message duplication in event processing — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q374. Message duplication in event processing — stack: Redis cache (variant 3)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q375. Message duplication in event processing — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q376. OptimisticLockException frequency increased — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q377. OptimisticLockException frequency increased — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q378. OptimisticLockException frequency increased — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q379. OptimisticLockException frequency increased — stack: Redis cache (variant 3)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q380. OptimisticLockException frequency increased — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q381. Time zone/DST bugs in date handling — stack: MySQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q382. Time zone/DST bugs in date handling — stack: PostgreSQL + JPA + Hibernate (variant 3)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q383. Time zone/DST bugs in date handling — stack: MongoDB + Spring Data (variant 3)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q384. Time zone/DST bugs in date handling — stack: Redis cache (variant 3)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q385. Time zone/DST bugs in date handling — stack: Apache Kafka (variant 3)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q386. A REST endpoint suddenly returns HTTP 500 in production — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q387. A REST endpoint suddenly returns HTTP 500 in production — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q388. A REST endpoint suddenly returns HTTP 500 in production — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q389. A REST endpoint suddenly returns HTTP 500 in production — stack: Redis cache (variant 4)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q390. A REST endpoint suddenly returns HTTP 500 in production — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q391. High CPU usage on the application pods — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q392. High CPU usage on the application pods — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q393. High CPU usage on the application pods — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q394. High CPU usage on the application pods — stack: Redis cache (variant 4)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q395. High CPU usage on the application pods — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q396. Memory leak suspected (increasing heap) — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q397. Memory leak suspected (increasing heap) — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q398. Memory leak suspected (increasing heap) — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q399. Memory leak suspected (increasing heap) — stack: Redis cache (variant 4)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q400. Memory leak suspected (increasing heap) — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q401. Database response times have spiked — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q402. Database response times have spiked — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q403. Database response times have spiked — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q404. Database response times have spiked — stack: Redis cache (variant 4)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q405. Database response times have spiked — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q406. Thread pool exhaustion (RejectedExecutionException) — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q407. Thread pool exhaustion (RejectedExecutionException) — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q408. Thread pool exhaustion (RejectedExecutionException) — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q409. Thread pool exhaustion (RejectedExecutionException) — stack: Redis cache (variant 4)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q410. Thread pool exhaustion (RejectedExecutionException) — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Inspect queue sizes and submission rates
1. Right-size pool per workload
1. Apply backpressure/rate limits
1. Offload heavy tasks to dedicated pools
1. Harden timeouts
1. Use Bulkhead pattern
1. Add metrics and alerts
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q411. N+1 queries detected in a critical endpoint — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q412. N+1 queries detected in a critical endpoint — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q413. N+1 queries detected in a critical endpoint — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q414. N+1 queries detected in a critical endpoint — stack: Redis cache (variant 4)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q415. N+1 queries detected in a critical endpoint — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Confirm with tracing and JDBC metrics
1. Replace lazy traversal with fetch joins
1. Use DTO projections
1. Tune default_batch_fetch_size
1. Cache reference data
1. Add test to guard regressions
1. Re-evaluate domain boundaries
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q416. Circuit breaker is open for a downstream service — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q417. Circuit breaker is open for a downstream service — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q418. Circuit breaker is open for a downstream service — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q419. Circuit breaker is open for a downstream service — stack: Redis cache (variant 4)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q420. Circuit breaker is open for a downstream service — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Check downstream health and error rate
1. Verify timeouts and retry policy
1. Lower load via rate limiting
1. Implement fallback
1. Adjust thresholds
1. Warm caches
1. Stage rollback if required
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q421. JWT-based auth keeps failing for valid users — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q422. JWT-based auth keeps failing for valid users — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q423. JWT-based auth keeps failing for valid users — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q424. JWT-based auth keeps failing for valid users — stack: Redis cache (variant 4)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q425. JWT-based auth keeps failing for valid users — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Verify clock skew and token expiry
1. Check signing keys/algorithms
1. Validate audience/issuer
1. Confirm header/body parsing
1. Rotate keys safely
1. Add structured logs for auth failures
1. Write security tests
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q426. Kafka consumer lag growing — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q427. Kafka consumer lag growing — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q428. Kafka consumer lag growing — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q429. Kafka consumer lag growing — stack: Redis cache (variant 4)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q430. Kafka consumer lag growing — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Check partition count and assignment
1. Scale consumer group
1. Increase max.poll.interval and fetch sizes
1. Tune batching and concurrency
1. Investigate slow processing or poison pills
1. Add dead-letter topic
1. Monitor offsets
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q431. Kubernetes readiness probes flapping — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q432. Kubernetes readiness probes flapping — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q433. Kubernetes readiness probes flapping — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q434. Kubernetes readiness probes flapping — stack: Redis cache (variant 4)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q435. Kubernetes readiness probes flapping — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Review probe endpoints and latency budgets
1. Increase initial delays/timeouts
1. Ensure dependency readiness gates
1. Avoid heavy work on startup
1. Tune liveness vs readiness
1. Add graceful shutdown
1. Use canary to verify
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q436. Flyway migration failed on deploy — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q437. Flyway migration failed on deploy — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q438. Flyway migration failed on deploy — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q439. Flyway migration failed on deploy — stack: Redis cache (variant 4)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q440. Flyway migration failed on deploy — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Check migration order and checksum
1. Reconcile out-of-band changes
1. Lock handling
1. Use idempotent scripts
1. Add retry for transient errors
1. Test on staging with prod data subset
1. Document rollback path
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q441. LazyInitializationException in production logs — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q442. LazyInitializationException in production logs — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q443. LazyInitializationException in production logs — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q444. LazyInitializationException in production logs — stack: Redis cache (variant 4)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q445. LazyInitializationException in production logs — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Identify the offending access pattern
1. Use join fetch/entity graphs
1. Map DTOs in the service layer
1. Avoid OSIV in write-heavy services
1. Add transactional boundaries
1. Write integration tests
1. Measure DB round trips
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q446. HTTP 429 Too Many Requests from gateway — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q447. HTTP 429 Too Many Requests from gateway — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q448. HTTP 429 Too Many Requests from gateway — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q449. HTTP 429 Too Many Requests from gateway — stack: Redis cache (variant 4)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q450. HTTP 429 Too Many Requests from gateway — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Locate rate limiter and burst configs
1. Add idempotency keys for retried POSTs
1. Backoff with jitter
1. Whitelist critical paths briefly
1. Fix client-side retry storm
1. Introduce queueing
1. Tune quotas per tenant
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q451. GC pauses causing latency spikes — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q452. GC pauses causing latency spikes — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q453. GC pauses causing latency spikes — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q454. GC pauses causing latency spikes — stack: Redis cache (variant 4)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q455. GC pauses causing latency spikes — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Collect GC logs
1. Evaluate collector choice (G1/ZGC)
1. Right-size heap regions
1. Eliminate allocation hot spots
1. Use object pooling only when measured
1. Tune pause targets
1. Load test with realistic traffic
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q456. CORS preflight failing for browsers — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q457. CORS preflight failing for browsers — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q458. CORS preflight failing for browsers — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q459. CORS preflight failing for browsers — stack: Redis cache (variant 4)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q460. CORS preflight failing for browsers — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Inspect Access-Control-* headers
1. Avoid '*' with credentials
1. Add allowed methods/headers
1. Handle OPTIONS in gateway
1. Cache preflight
1. Document client expectations
1. Add tests with WebTestClient
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q461. Connection pool exhaustion (Hikari) — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q462. Connection pool exhaustion (Hikari) — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q463. Connection pool exhaustion (Hikari) — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q464. Connection pool exhaustion (Hikari) — stack: Redis cache (variant 4)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q465. Connection pool exhaustion (Hikari) — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Check maxLifetime vs DB timeouts
1. Tune maximumPoolSize based on workload
1. Detect connection leaks
1. Use proper transaction boundaries
1. Reduce long-running queries
1. Enable leak detection
1. Add pool metrics
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q466. Message duplication in event processing — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q467. Message duplication in event processing — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q468. Message duplication in event processing — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q469. Message duplication in event processing — stack: Redis cache (variant 4)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q470. Message duplication in event processing — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Design idempotent consumers
1. Use natural keys/dedup store
1. Outbox + exactly-once semantics where possible
1. Avoid non-atomic update+publish
1. Set processing guarantees
1. Handle at-least-once correctly
1. Reconcile periodically
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q471. OptimisticLockException frequency increased — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q472. OptimisticLockException frequency increased — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q473. OptimisticLockException frequency increased — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q474. OptimisticLockException frequency increased — stack: Redis cache (variant 4)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q475. OptimisticLockException frequency increased — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Validate proper @Version usage
1. Reduce contention with finer aggregates
1. Retry on conflict
1. Queue writes
1. Consider pessimistic locking strategically
1. Emit domain events
1. Monitor collision rates
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q476. Time zone/DST bugs in date handling — stack: MySQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q477. Time zone/DST bugs in date handling — stack: PostgreSQL + JPA + Hibernate (variant 4)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q478. Time zone/DST bugs in date handling — stack: MongoDB + Spring Data (variant 4)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q479. Time zone/DST bugs in date handling — stack: Redis cache (variant 4)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q480. Time zone/DST bugs in date handling — stack: Apache Kafka (variant 4)**

**How to approach:**

1. Store UTC in DB
1. Use java.time (Instant/ZonedDateTime)
1. Avoid server-local time
1. Normalize at boundaries
1. Add tests across DST transitions
1. Expose offsets in APIs
1. Document contracts
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q481. A REST endpoint suddenly returns HTTP 500 in production — stack: MySQL + JPA + Hibernate (variant 5)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q482. A REST endpoint suddenly returns HTTP 500 in production — stack: PostgreSQL + JPA + Hibernate (variant 5)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q483. A REST endpoint suddenly returns HTTP 500 in production — stack: MongoDB + Spring Data (variant 5)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q484. A REST endpoint suddenly returns HTTP 500 in production — stack: Redis cache (variant 5)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q485. A REST endpoint suddenly returns HTTP 500 in production — stack: Apache Kafka (variant 5)**

**How to approach:**

1. Check logs and correlation IDs
1. Reproduce with the same headers/body
1. Verify recent deploy/config change
1. Inspect stack traces
1. Validate downstream dependency health
1. Add fallback and circuit breaker if needed
1. Write an integration test to lock the fix
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q486. High CPU usage on the application pods — stack: MySQL + JPA + Hibernate (variant 5)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q487. High CPU usage on the application pods — stack: PostgreSQL + JPA + Hibernate (variant 5)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q488. High CPU usage on the application pods — stack: MongoDB + Spring Data (variant 5)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q489. High CPU usage on the application pods — stack: Redis cache (variant 5)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q490. High CPU usage on the application pods — stack: Apache Kafka (variant 5)**

**How to approach:**

1. Capture thread dumps (jcmd/jstack) repeatedly
1. Identify hot threads and blocked locks
1. Profile with async-profiler
1. Check infinite loops or busy-spin
1. Tune thread pools and GC
1. Cache expensive computations
1. Roll out with canary and monitor
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q491. Memory leak suspected (increasing heap) — stack: MySQL + JPA + Hibernate (variant 5)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q492. Memory leak suspected (increasing heap) — stack: PostgreSQL + JPA + Hibernate (variant 5)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q493. Memory leak suspected (increasing heap) — stack: MongoDB + Spring Data (variant 5)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q494. Memory leak suspected (increasing heap) — stack: Redis cache (variant 5)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q495. Memory leak suspected (increasing heap) — stack: Apache Kafka (variant 5)**

**How to approach:**

1. Enable heap dump on OOME
1. Analyze dominator tree in MAT
1. Look for classloader or cache growth
1. Fix unbounded collections and listeners
1. Introduce weak/soft references
1. Add eviction to caches
1. Load test to verify
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q496. Database response times have spiked — stack: MySQL + JPA + Hibernate (variant 5)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check 'EXPLAIN', verify isolation level, use proper indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q497. Database response times have spiked — stack: PostgreSQL + JPA + Hibernate (variant 5)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: analyze with 'EXPLAIN ANALYZE', watch vacuum/autovacuum, use partial indexes

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q498. Database response times have spiked — stack: MongoDB + Spring Data (variant 5)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: check query shape and indexes, limit document size, avoid unbounded arrays

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q499. Database response times have spiked — stack: Redis cache (variant 5)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: verify TTL/eviction policy, use hash/set structures, avoid huge keys

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

**Q500. Database response times have spiked — stack: Apache Kafka (variant 5)**

**How to approach:**

1. Enable SQL logs/tracing
1. Check slow query logs and EXPLAIN plans
1. Add indexes and fix N+1s
1. Tune connection pool size
1. Use read replicas/caching
1. Batch writes
1. Add timeouts and circuit breakers
1. Stack‑specific tips: validate partition keys, tune linger/batch.size, monitor consumer group rebalances

**Code/Config nugget:**

```java
// Example: add timeouts with WebClient
WebClient client = WebClient.builder()
  .clientConnector(new ReactorClientHttpConnector(HttpClient.create()
    .responseTimeout(Duration.ofSeconds(3))))
  .build();
```

```properties
# HikariCP
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.max-lifetime=300000
```


---

