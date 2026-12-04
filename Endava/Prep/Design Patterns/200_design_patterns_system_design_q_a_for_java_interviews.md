# 200 Design Patterns & System Design Q&A (Beginner → Advanced)

> Curated for Java backend engineers (5+ yrs). Answers are concise, interview-ready, and include scenario prompts.

---

## Table of Contents
- [A. Design Patterns — Fundamentals (1–40)](#a-design-patterns--fundamentals-140)
- [B. Design Patterns — Creational & Structural (41–80)](#b-design-patterns--creational--structural-4180)
- [C. Design Patterns — Behavioral, Concurrency & Enterprise (81–100)](#c-design-patterns--behavioral-concurrency--enterprise-81100)
- [D. Design Pattern Scenarios (101–120)](#d-design-pattern-scenarios-101120)
- [E. System Design — Core Concepts (121–150)](#e-system-design--core-concepts-121150)
- [F. System Design — Components & Trade‑offs (151–170)](#f-system-design--components--tradeoffs-151170)
- [G. System Design Scenarios (171–195)](#g-system-design-scenarios-171195)
- [H. Lightning Round (196–200)](#h-lightning-round-196200)

---

## A. Design Patterns — Fundamentals (1–40)
1. **What is a design pattern?** Reusable solution template for common design problems; communicates intent and trade‑offs.
2. **Why use patterns?** Improve readability, reduce bugs, standardize solutions, accelerate onboarding.
3. **GoF categories?** Creational, Structural, Behavioral.
4. **Composition over inheritance?** Prefer assembling objects (flexible) to deep class hierarchies (rigid).
5. **SOLID quick recap?** SRP, OCP, LSP, ISP, DIP—guide extensible, testable designs.
6. **YAGNI vs over‑engineering?** Build only what’s needed now; patterns should solve actual pain.
7. **Anti‑patterns?** Singleton‑god, Big Ball of Mud, Anemic Domain Model, Golden Hammer.
8. **Interface vs abstract class in Java?** Interface: contract/mixins; abstract: base with partial impl/state.
9. **Immutable objects benefits?** Thread‑safety, simpler reasoning, safe sharing/caching.
10. **Favor small cohesive classes?** Eases testing and changes; aids substitution.
11. **Callbacks vs observers?** Callback: single consumer; Observer: many subscribers.
12. **Strategy vs Template Method?** Strategy swaps behavior at runtime; Template fixes algorithm skeleton with hooks.
13. **Factory vs Builder?** Factory chooses product type; Builder assembles complex object step‑by‑step.
14. **Adapter vs Facade?** Adapter changes interface of one component; Facade simplifies a subsystem.
15. **Decorator vs Proxy?** Decorator adds behavior; Proxy controls access (lazy, remote, cache, security).
16. **Bridge vs Adapter?** Bridge decouples abstraction from implementation at design time; Adapter retrofits compatibility.
17. **Mediator vs Observer?** Mediator centralizes interactions; Observer broadcasts state changes.
18. **Command vs Strategy?** Command encapsulates an action (undo, queues); Strategy encapsulates an algorithm variant.
19. **Memento purpose?** Snapshot/restore object state without exposing internals.
20. **Flyweight use?** Share intrinsic state across many small objects to save memory.
21. **Composite intent?** Treat part‑whole hierarchies uniformly (tree operations).
22. **State vs Strategy?** State models internal state transitions; Strategy is externally chosen behavior.
23. **Chain of Responsibility?** Pass request through handlers until one processes it (pluggable rules).
24. **Observer pitfalls?** Leaks, unexpected cycles, order sensitivity—use weak refs or event buses carefully.
25. **Null Object pattern?** Non‑functional stand‑in to avoid null checks.
26. **Repository pattern?** Abstraction over persistence; isolates domain from data access.
27. **Unit of Work?** Tracks changes to aggregate and commits as one transaction.
28. **Specification pattern?** Composable business rules/predicates for filtering/validation.
29. **Value Object vs Entity?** VO is immutable and equals by value; Entity has identity and lifecycle.
30. **Anti‑corruption layer (ACL)?** Isolates domain from legacy/third‑party models via translators/facades.
31. **Event Sourcing vs CRUD?** Store events to derive state (auditable); CRUD stores current state directly.
32. **CQRS basics?** Separate read/write models for scale/clarity; often with events.
33. **DDD Aggregate?** Consistency boundary ensuring invariants; one repository per aggregate.
34. **Aggregate design tips?** Small, transactional boundaries; avoid cross‑aggregate invariants.
35. **Factory Method vs Abstract Factory?** FM creates one product; AF creates families of related products.
36. **Open/Closed Principle in patterns?** Strategy, Decorator, Observer enable extension without modification.
37. **Law of Demeter?** Talk only to your immediate friends; reduce coupling.
38. **Adapter smell:** Too many adapters may signal misaligned boundaries/specs.
39. **When not to use patterns?** If they add indirection with no clear benefit; keep it simple.
40. **Testing with patterns?** Patterns like Strategy/Factory ease mocking and isolation.

## B. Design Patterns — Creational & Structural (41–80)
41. **Singleton (safe in Java)?** Private ctor + static holder; avoid global state—prefer DI frameworks.
42. **Builder in Java?** Fluent APIs for complex objects; Lombok `@Builder` or manual.
43. **Prototype?** Clone from a prototype to avoid costly construction (watch deep vs shallow copy).
44. **Object Pool?** Reuse expensive objects (e.g., DB connections) with lifecycle control.
45. **Factory Method example?** `Document.createParser()` returns JSON/XML parser based on input.
46. **Abstract Factory example?** `UIFactory` builds `Button`, `TextField` for different themes.
47. **Dependency Injection (DI)?** Externalizes construction; frameworks: Spring, Guice, Micronaut.
48. **Service Locator vs DI?** Locator hides dependencies (hard to test); DI is explicit (preferred).
49. **Facade use in Java?** Wraps complex subsystem (e.g., `PaymentFacade`) for simpler calls.
50. **Adapter with legacy SOAP → REST?** Convert REST DTOs to SOAP types and back.
51. **Decorator for cross‑cutting concerns?** Add logging/caching to service without changing core.
52. **Proxy types?** Virtual (lazy), Remote (RPC), Protection (auth), Caching.
53. **Bridge example?** `Message` abstraction with `MessageSender` implementations (email/SMS/push).
54. **Composite in Java collections?** Treat file/folder with same interface (add/remove/list).
55. **Flyweight in rendering?** Share glyph/font data across many characters.
56. **Data Mapper vs Active Record?** Mapper separates domain and persistence; AR mixes (less clean for complex domains).
57. **DTO vs Entity mapping pitfalls?** Leaking lazy proxies/N+1; use explicit mapping layers.
58. **Repository + Specification** for queries: compose predicates for flexible filtering.
59. **Module pattern (Java 9+)?** `module-info.java` to encapsulate packages/exports.
60. **Extension Object pattern?** Add new behavior via pluggable extensions (SPI).
61. **Gateway pattern (integration)?** Encapsulate external service API with clear error handling/retries.
62. **Circuit Breaker as a pattern?** Protects from cascading failure; use Resilience4j/Hystrix legacy.
63. **Retry pattern?** Exponential backoff + jitter; respect idempotency.
64. **Bulkhead pattern?** Isolate resources per dependency via thread/connection pools.
65. **Cache Aside pattern?** App loads from cache, falls back to DB, then populates cache.
66. **Write‑Through/Behind?** Through writes cache and DB synchronously; behind writes to DB async.
67. **Sidecar pattern?** Deploy helpers (proxy/log shipper) alongside service.
68. **Strangler Fig (modernization)?** Route certain calls to new service gradually.
69. **Saga pattern types?** Orchestration vs Choreography for distributed transactions.
70. **Outbox pattern?** Transactionally publish events alongside DB writes.
71. **Event Aggregator?** Consolidate events from multiple sources into a single stream.
72. **Publisher/Subscriber vs Observer?** Pub/Sub decouples via broker; Observer is in‑process.
73. **Gateway Aggregation?** API gateway composes several backend calls.
74. **Idempotent Receiver?** Deduplicate via unique keys and storage.
75. **Sharding pattern?** Partition data by key/range to scale horizontally.
76. **Leader Election pattern?** Choose primary via ZooKeeper/Consul for coordination.
77. **Pipes and Filters?** Chain transformations (stream processing pipelines).
78. **Scheduler Agent Supervisor?** Manage distributed jobs/retries.
79. **Retry‑Storm prevention?** Add jitter, circuit breaking, and bounded concurrency.
80. **Service Mesh pattern?** Offload comms concerns (mTLS, retries) to infrastructure proxies.

## C. Design Patterns — Behavioral, Concurrency & Enterprise (81–100)
81. **Observer with Event Bus?** Use an event bus (Guava/Spring) to decouple publishers/subscribers.
82. **State pattern for workflows?** Encapsulate states and transitions (e.g., order: NEW→PAID→SHIPPED).
83. **Command with undo?** Store inverse operations; useful in editors.
84. **Interpreter?** Parse/execute DSLs (e.g., rule expressions).
85. **Iterator patterns in Java?** `Iterator`, `Iterable`, streams; support lazy traversal.
86. **Visitor usage?** Add operations to stable hierarchies (AST processing) without changing nodes.
87. **Mediator in UI?** Central dialog coordinates widgets to avoid direct coupling.
88. **Template Method pitfalls?** Inheritance coupling; prefer composition/Strategy when possible.
89. **Reactor pattern?** Event loop with non‑blocking IO (Netty, Project Reactor).
90. **Proactor vs Reactor?** Proactor completes async ops via OS; Reactor demultiplexes events.
91. **Actor model in Java?** Akka/Erlang style mailboxes; isolate state, avoid locks.
92. **Double‑checked locking (DCL)?** Safe with `volatile` in Java 5+; still prefer simpler constructs.
93. **Immutable + Builder for threads?** Build once, share many; no synchronization needed.
94. **Fork/Join vs Parallel Streams?** F/J gives control; parallel streams are high‑level convenience.
95. **CompletableFuture patterns?** Compose async tasks (`thenCompose`, `allOf`, timeouts, fallback).
96. **StampedLock vs ReentrantReadWriteLock?** Optimistic reads reduce contention.
97. **Semaphore usage?** Limit concurrent access to scarce resources (e.g., connections).
98. **Disruptor pattern?** Lock‑free ring buffer for ultra‑low latency messaging.
99. **Circuit Breaker + Retry + Timeout trio?** Foundational for robust remote calls.
100. **Saga vs 2PC?** Sagas favor availability and autonomy; 2PC is coordinated, brittle across heterogeneous systems.

## D. Design Pattern Scenarios (101–120)
101. **You must support multiple payment providers. Pattern?** Strategy + Factory; select provider by config/tenant.
102. **Add per‑tenant custom pricing without `if/else` sprawl.** Strategy + Chain of Responsibility for rule evaluation.
103. **Wrap a complex legacy SOAP API.** Facade + Adapter; map DTOs and centralize error handling.
104. **Add request‑scoped logging/tracing.** Decorator/Proxy around service clients to inject correlation IDs.
105. **Prevent duplicate order processing.** Idempotent Receiver + Outbox; dedupe keys + unique index.
106. **Build configurable export pipelines.** Pipes & Filters with pluggable transforms.
107. **Switch DB vendors without core changes.** Repository + Abstract Factory for drivers/dialects.
108. **UI theme switching at runtime.** Bridge (abstraction: widgets; implementor: theme) or Abstract Factory.
109. **Undo in a workflow tool.** Command + Memento to snapshot and revert.
110. **Centralize cross‑service retry rules.** Policy objects + Decorator/Proxy; externalize via Resilience configs.
111. **Scale message processing with backpressure.** Reactor/Actor + bounded queues + Semaphore limits.
112. **Feature toggles in code.** Strategy selected by feature flag; DI to inject behavior.
113. **Audit immutable order history.** Event Sourcing + CQRS projections.
114. **Avoid chatty calls across boundaries.** Facade + Aggregator endpoints; cache‑aside reads.
115. **Evolve API without breaking clients.** Adapter on server, tolerant readers, versioned DTOs.
116. **Support plug‑in modules from partners.** Extension Object + SPI loading.
117. **Ensure only one job runs cluster‑wide.** Leader Election + Scheduler Supervisor.
118. **Throttle high‑volume clients.** Proxy with rate limiter + token bucket; return 429 with `Retry-After`.
119. **Reduce memory overhead of many small objects.** Flyweight with shared intrinsic state.
120. **Replace monolith gradually.** Strangler Fig at gateway + ACL between models.

---

## E. System Design — Core Concepts (121–150)
121. **Functional vs non‑functional requirements?** What it does vs qualities (latency, availability, cost).
122. **SLA/SLO/SLI?** SLI=metric; SLO=target; SLA=contract w/ penalties.
123. **Latency vs throughput?** Time per request vs requests per time unit; often trade‑off.
124. **Tail latency (p99) importance?** Long tails degrade UX and cascade timeouts.
125. **Vertical vs horizontal scaling?** Bigger machines vs more machines.
126. **Load balancers types?** L4 (TCP), L7 (HTTP), global (GSLB/Anycast).
127. **Caching layers?** CDN, edge, client, gateway, service, DB.
128. **Cache invalidation strategies?** TTL, write‑through, write‑behind, event‑driven evictions.
129. **Database choices?** OLTP SQL, NoSQL (KV, doc, column, graph), time‑series, OLAP.
130. **Read replicas?** Offload reads; handle replication lag.
131. **Sharding basics?** Partition by key; consider rebalancing and hotspots.
132. **Consistency models?** Strong, eventual, causal, read‑your‑writes.
133. **CAP theorem?** In partition, pick C or A; plan for failures.
134. **Idempotency & retries?** Mandatory with networks; design request keys.
135. **Message delivery semantics?** At‑most‑once, at‑least‑once, exactly‑once (costly/limited).
136. **Event‑driven architecture?** Async pub/sub for decoupling and scale.
137. **Streaming vs batching?** Low‑latency continuous vs periodic bulk; choose per SLA.
138. **Backpressure?** Prevent overload by signaling producers; drop/degrade if needed.
139. **Search systems?** Inverted indexes (Elasticsearch), analyzers, relevance.
140. **CDN use?** Offload static/edge cache; reduces latency/bandwidth.
141. **API gateway role?** Routing, authn/z, rate limiting, observability, aggregation.
142. **Service discovery?** DNS, Eureka/Consul, Kubernetes.
143. **Observability pillars?** Logs, metrics, traces; plus profiling.
144. **Security basics?** TLS, OAuth2/OIDC, secrets mgmt, least privilege.
145. **Data migrations?** Expand‑migrate‑contract; feature flags for cutover.
146. **Disaster Recovery (RPO/RTO)?** Data loss window vs restore time target.
147. **Canary/blue‑green deploys?** Risk mitigation strategies for releases.
148. **Multitenancy models?** Shared DB + tenant_id; schema per tenant; DB per tenant.
149. **Geo‑replication?** Multi‑region active‑active/active‑passive; conflict resolution.
150. **Cost awareness?** Optimize hot paths, cache, right‑size infra, autoscale.

## F. System Design — Components & Trade‑offs (151–170)
151. **Design a rate limiter.** Token/leaky bucket per key; distributed via Redis with Lua for atomicity.
152. **Design an API pagination scheme.** Prefer keyset/continuation tokens; avoid deep offsets.
153. **Design a feed (e.g., Twitter).** Fan‑out on write for small users; fan‑out on read for heavy users; hybrid + cache.
154. **Design search autocomplete.** Prefix index (Trie) or edge N‑grams; cache popular queries.
155. **Design URL shortener.** Base‑62 IDs, partitioning, cache hits, rate limiting, abuse detection.
156. **Design file storage.** Object store (S3/GCS), presigned URLs, chunked uploads, virus scanning.
157. **Design notification system.** Queue per channel (email/SMS/push), user preferences, retries, DLQ.
158. **Design analytics pipeline.** Ingest (Kafka), stream processors, cold storage, OLAP/Presto.
159. **Design real‑time chat.** WebSockets/gRPC streams, presence service, partitions by room, delivery acks.
160. **Design a metrics system.** Pull (Prometheus) vs push, time‑series DB, downsampling, cardinality control.
161. **Design an order system.** Sagas for payment/inventory; idempotent APIs; outbox + CDC to Kafka.
162. **Design leaderboards.** Sorted sets; periodic recompute vs rolling updates.
163. **Design a recommendation engine (basic).** Collect events, compute similarities offline, serve via cache.
164. **Design a web crawler.** Frontier queue, politeness, dedupe (Bloom filters), distributed fetchers.
165. **Design a CDN‑like image service.** Resize/format at edge, cache variants, signed URLs.
166. **Design a feature flag service.** Low‑latency key lookups, targeting rules, local caches, audit.
167. **Design a scheduler.** Priority queues, at‑least‑once, idempotent jobs, backoff.
168. **Design a payments platform.** Vaulted tokens, PCI isolation, reconciliation jobs, webhooks.
169. **Design a multi‑region key‑value store.** Quorum reads/writes, hinted handoff, vector clocks.
170. **Design a fraud detection pipeline.** Real‑time scoring + offline models; feedback loops, explainability.

## G. System Design Scenarios (171–195)
171. **Scenario: Read spikes overwhelm DB.** Add caches (read‑through), denormalized read models, CQRS, and backpressure.
172. **Scenario: p99 latency regression after release.** Compare canary vs baseline traces, identify hot endpoints, rollback/feature‑flag suspect code.
173. **Scenario: Duplicate events processed.** Ensure idempotent consumers, dedupe table, outbox with unique message IDs.
174. **Scenario: Hot partition causes throttling.** Introduce key randomization/bucketing; rebalance shards; pre‑split.
175. **Scenario: Global user sessions across regions.** Use sticky sessions to nearest region + global token introspection; avoid shared in‑memory state.
176. **Scenario: Slow third‑party dependency.** Timeouts < p95, circuit breaker, bulkheads, request collapsing, caching.
177. **Scenario: GDPR erasure across microservices.** `SubjectErasureRequested` event + per‑service data deletion with audit.
178. **Scenario: Search returns stale results.** Event‑driven index updates, versioned documents, read‑repair.
179. **Scenario: Blue/green DB migration.** Dual‑write, backfill, verify checksums, switch reads, then writes.
180. **Scenario: API needs burst tolerance.** Queue async work, 202 Accepted with status endpoint, scale consumers.
181. **Scenario: Mobile clients on flaky networks.** Idempotent requests, retries with backoff, offline queues, conflict resolution.
182. **Scenario: Video uploads at scale.** Chunked uploads to object store, transcoding workers, CDN delivery, signed URLs.
183. **Scenario: Multi‑tenant noisy neighbor.** Rate limits/quotas per tenant, resource isolation, throttled background jobs.
184. **Scenario: Incident “works on my machine”.** Standard containers, Testcontainers in CI, environment parity.
185. **Scenario: Cache stampede.** Add jitter, request coalescing, stale‑while‑revalidate.
186. **Scenario: Secrets leaked in logs.** Redaction middleware, structured logging, rotation & invalidation.
187. **Scenario: Chat message ordering issues.** Per‑conversation sequence IDs, vector clocks, or server ordering.
188. **Scenario: Paying once but charged twice.** Idempotency keys, transactional outbox, reconciliation job.
189. **Scenario: Schema evolution breaks consumers.** Backward‑compatible changes, canary consumers, schema registry.
190. **Scenario: Metrics cardinality explosion.** Limit label space, drop high‑cardinality dimensions, rollups.
191. **Scenario: Search personalization privacy.** Pseudonymous segmentation, on‑device signals, consent management.
192. **Scenario: Bot abuse on signup.** Rate limiting, device fingerprinting, CAPTCHA, risk scoring.
193. **Scenario: Feature rollout to 1%.** Canary at gateway, per‑user bucketing, kill‑switch.
194. **Scenario: Webhook delivery guarantees.** Retries with backoff, signatures, idempotent receivers, DLQ.
195. **Scenario: High availability for payments.** Multi‑AZ, redundant providers, hedged requests, strict monitoring.

## H. Lightning Round (196–200)
196. **What’s a good API error model?** Problem+json with codes, correlation ID, human message, remediation.
197. **Best practice for pagination + sort?** Stable keyset with next/prev cursors; index by sort key.
198. **How to select a DB?** Model access patterns, consistency/latency needs, ops maturity, cost.
199. **SLO breach—ship or stop?** Use error budget; pause risky launches when budget low.
200. **Answer structure in interviews?** State problem → constraints → options → trade‑offs → decision → risks → rollout → metrics.

---

### Final Prep Tips
- Use pattern names sparingly—explain *why* you chose them and trade‑offs.
- Tie answers to real incidents you’ve handled (timeouts, retries, migrations).
- Practice drawing: request flow, data model, and failure modes for each scenario.

