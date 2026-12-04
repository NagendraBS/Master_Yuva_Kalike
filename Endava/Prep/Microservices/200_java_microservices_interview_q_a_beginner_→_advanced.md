# 200 Java Microservices Interview Q&A (Beginner → Advanced)

> Fast, practical answers to the most common microservices questions asked in Java interviews. Organized by level with many scenario prompts.

---

## Table of Contents
- [A. Fundamentals (Beginner)](#a-fundamentals-beginner)
- [B. Spring Boot & Spring Cloud (Core Java focus)](#b-spring-boot--spring-cloud-core-java-focus)
- [C. Architecture, Patterns & Data](#c-architecture-patterns--data)
- [D. Reliability, Observability, Security & DevOps](#d-reliability-observability-security--devops)
- [E. Advanced & Scenario-Based](#e-advanced--scenario-based)

---

## A. Fundamentals (Beginner)

1. **What is a microservice?**  
   A small, independently deployable service focused on a single business capability, owning its data and communicating over lightweight protocols.

2. **Monolith vs microservices?**  
   Monolith = single deployable unit; microservices = many small services, independent deploy/release, better scalability but higher ops complexity.

3. **Why microservices became popular?**  
   Faster delivery, autonomous teams, independent scalability, tech flexibility, resilience through isolation.

4. **Drawbacks of microservices?**  
   Operational overhead, distributed data consistency, network latency, observability complexity, eventual consistency.

5. **Key characteristics of microservices?**  
   Single responsibility, autonomy, automation, decentralized data, fault isolation, observability, continuous delivery.

6. **What is domain-driven design (DDD)?**  
   A modeling approach focusing on domain, ubiquitous language, and bounded contexts that map well to services.

7. **Bounded context?**  
   A boundary around a domain model with clear meaning; each context can map to a microservice.

8. **Service contract?**  
   The published API (e.g., REST/Async messages) that consumers rely on; must be stable and versioned.

9. **Synchronous vs asynchronous communication?**  
   Sync (HTTP/gRPC) requires immediate response; async (messaging/event) decouples time and improves resilience.

10. **REST vs RPC vs gRPC?**  
    REST is resource-based over HTTP/JSON; RPC focuses on operations; gRPC uses HTTP/2 + Protobuf for speed/streaming.

11. **Idempotency?**  
    Multiple identical requests have the same effect (PUT, DELETE); crucial for retries.

12. **Statelessness in services?**  
    Server doesn’t store client session; improves scalability and resilience.

13. **Service discovery?**  
    Mechanism to find service instances dynamically (e.g., Eureka, Consul, Kubernetes DNS).

14. **API gateway?**  
    Entry point for clients: routing, auth, rate limiting, protocol translation, aggregation.

15. **Circuit breaker?**  
    Prevents cascading failures by short‑circuiting calls to unhealthy dependencies (Resilience4j).

16. **Bulkhead pattern?**  
    Isolates resources so failure in one part doesn’t sink the whole system (thread pools, connection pools).

17. **Rate limiting?**  
    Controls request rate per key to protect resources (token bucket, leaky bucket).

18. **Backpressure?**  
    Mechanism to signal producers to slow down; common in reactive streams.

19. **Event-driven architecture (EDA)?**  
    Services publish/subscribe to events (Kafka) enabling loose coupling and async workflows.

20. **Eventual consistency?**  
    Data becomes consistent over time; trade short-term inconsistency for availability and performance.

21. **CAP theorem quick recap?**  
    In partitions, you choose Consistency or Availability (CP vs AP); microservices often favor AP with eventual consistency.

22. **ACID vs BASE?**  
    ACID (transactions) vs BASE (Basically Available, Soft state, Eventual consistency) for distributed systems.

23. **Saga pattern?**  
    Coordinates distributed transactions via a sequence of local transactions with compensations on failure.

24. **Choreography vs orchestration (sagas)?**  
    Choreography uses events; orchestration uses a central coordinator.

25. **Id vs correlation id?**  
    ID identifies resource; correlation id ties together a distributed request across services.

26. **Schema evolution?**  
    Changing data contracts without breaking consumers (backward/forward compatibility, Avro/Protobuf).

27. **Blue/green vs canary deploys?**  
    Blue/green swaps environments; canary rolls out to a slice of users first.

28. **Feature flags?**  
    Toggle behavior at runtime to decouple release from deploy.

29. **Configuration management?**  
    Externalized, versioned, and secured configuration (Spring Cloud Config, Kubernetes ConfigMaps/Secrets).

30. **Twelve-Factor App?**  
    Set of practices for building cloud-native services (config in env, stateless processes, disposability, logs as streams).

31. **What is a DTO?**  
    Data Transfer Object for API payloads; avoids leaking domain entities.

32. **OpenAPI/Swagger?**  
    Standard to define and document REST APIs; enables codegen and contract testing.

33. **HATEOAS?**  
    Hypermedia links in REST responses to drive client; rarely required in internal APIs.

34. **Idempotency keys?**  
    Client-provided token to de‑duplicate operations in POST endpoints.

35. **Pagination strategies?**  
    Offset/limit (simple) vs keyset/continuation tokens (stable, faster for large data).

36. **HTTP status codes to know?**  
    200/201/202/204, 400/401/403/404/409/422, 429, 500/502/503/504.

37. **Retry vs repeat?**  
    Retry on transient failures; repeat re-executes by design (e.g., scheduled jobs).

38. **Poison message?**  
    A message that always fails processing; send to DLQ after retries with context for debugging.

39. **Idempotent consumer?**  
    Message handlers safe on redelivery by using unique keys and dedupe tables.

40. **Serialization formats?**  
    JSON (human), Avro/Protobuf (binary & schema), CSV (bulk data), Parquet (analytics).

41. **What is gRPC streaming?**  
    Client-, server-, or bidirectional streams over HTTP/2; efficient for chat/telemetry.

42. **CORS?**  
    Browser security policy for cross-origin requests; configured via headers at API gateway.

43. **Health check vs readiness vs liveness?**  
    Health/readiness = ready to receive traffic; liveness = app not deadlocked; used by k8s probes.

44. **Horizontal vs vertical scaling?**  
    Horizontal adds instances; vertical adds resources per instance.

45. **Config per environment?**  
    Separate configs for dev/stage/prod; use profiles and secrets management.

46. **What is a sidecar?**  
    Helper container co-deployed with the app (e.g., service mesh proxy, log shipper).

47. **Service mesh?**  
    Infrastructure layer for service‑to‑service networking with mTLS, retries, telemetry (Istio, Linkerd).

48. **Id generation strategies?**  
    UUID, ULID, Snowflake; prefer k‑ordered for DB indexes.

49. **Clock skew issues?**  
    Use NTP, avoid relying on system time for ordering; prefer server-generated timestamps.

50. **What is eventual vs strong read?**  
    Strong reflects latest writes; eventual may lag; choose per use case.

51. **What’s a resource model?**  
    Structured representation of domain resources and relationships exposed by APIs.

52. **What is a gateway timeout (504)?**  
    Upstream didn’t respond in time; often indicates dependency slowness.

53. **Security basics?**  
    TLS everywhere, OAuth2/OIDC for auth, RBAC for authorization, secrets in vaults.

54. **What is OIDC?**  
    Identity layer on top of OAuth2 providing user authentication and claims.

55. **JWT pros/cons?**  
    Self‑contained, stateless, scalable; cons: revocation hard, token bloat, careful with long TTLs.

56. **Refresh tokens?**  
    Used to get new access tokens without credentials; store securely (httpOnly cookies).

57. **N+1 problem?**  
    Many small queries instead of one optimized query; fix with joins, batching, caching.

58. **Caching layers?**  
    Client, CDN, gateway, service, DB; choose appropriate TTL/invalidations.

59. **Chaos engineering?**  
    Inject failures to validate resilience (kill pods, add latency, drop packets).

60. **Infrastructure as code (IaC)?**  
    Versioned, repeatable infra (Terraform, Helm, Kustomize) for environments.

---

## B. Spring Boot & Spring Cloud (Core Java focus)

61. **Why Spring Boot for microservices?**  
    Autoconfiguration, embedded servers, opinionated starters, actuator, testing support.

62. **Difference between `@RestController` and `@Controller`?**  
    `@RestController` = `@Controller + @ResponseBody` by default for JSON responses.

63. **Common Spring Boot starters?**  
    `spring-boot-starter-web`, `data-jpa`, `validation`, `security`, `actuator`, `test`.

64. **How does autoconfiguration work?**  
    Conditional beans loaded via `spring.factories`/`@AutoConfiguration` based on classpath & properties.

65. **Profiles in Spring?**  
    `@Profile` and `spring.profiles.active` to load env‑specific beans/config.

66. **Actuator endpoints to know?**  
    `/actuator/health`, `/info`, `/metrics`, `/prometheus`, `/env`, `/loggers`.

67. **Health indicator customization?**  
    Implement `HealthIndicator` to include DB, MQ, downstream checks.

68. **Spring Validation?**  
    Bean Validation annotations (`@NotNull`, `@Size`, `@Valid`) and custom validators.

69. **Exception handling in REST?**  
    `@ControllerAdvice` + `@ExceptionHandler` to map exceptions to error responses.

70. **Idempotency in Spring?**  
    Use idempotency keys, request filters/interceptors, dedupe tables.

71. **Spring Data JPA pros/cons?**  
    Fast development, queries by method; cons: N+1, abstraction leaks, less control than MyBatis/Jooq.

72. **Entity vs DTO mapping?**  
    Use MapStruct/ModelMapper or manual mapping to separate persistence from API models.

73. **Transaction management?**  
    `@Transactional` with propagation/isolation; keep transactions short and local per service.

74. **Optimistic vs pessimistic locking?**  
    Optimistic uses version checks; pessimistic uses DB locks; choose based on contention.

75. **Spring Retry & Resilience4j?**  
    Add retries, circuit breakers, timeouts, rate limiters with annotations & configs.

76. **Feign vs RestTemplate vs WebClient?**  
    Feign (declarative clients), RestTemplate (blocking, deprecated for new dev), WebClient (reactive, non‑blocking).

77. **gRPC with Spring?**  
    Use `grpc-spring-boot-starter` or plain Java gRPC; integrate with interceptors/observability.

78. **Spring Cloud Config?**  
    Centralized externalized config with Git backends; client refresh via bus/actuator.

79. **Service discovery choices?**  
    Eureka, Consul, Kubernetes; Spring Cloud integrates via DiscoveryClient.

80. **API gateway options?**  
    Spring Cloud Gateway, NGINX, Kong, APIM, Envoy/Istio Ingress.

81. **Reactive programming in Spring?**  
    Project Reactor, Flux/Mono, backpressure; use for IO‑heavy workloads.

82. **R2DBC vs JPA?**  
    R2DBC for reactive SQL; JPA is blocking; pick per stack consistency.

83. **Testing pyramid for Spring services?**  
    Unit (JUnit/Mockito), slice tests (@WebMvcTest), integration (@SpringBootTest, Testcontainers), contract tests.

84. **Testcontainers?**  
    Run real DB/MQ in Docker for tests; yields realistic integration tests.

85. **Consumer‑driven contracts (CDC)?**  
    Pact/Spring Cloud Contract to verify provider meets consumers’ expectations.

86. **Flyway/Liquibase?**  
    Versioned DB migrations applied at startup or CI/CD.

87. **Cache with Spring?**  
    `@Cacheable`, `@CacheEvict`, Redis integration, proper keys and TTLs.

88. **Async messaging in Spring?**  
    Spring Kafka, Spring AMQP; use dead letter, retries, exactly-once semantics where needed.

89. **Exactly-once with Kafka?**  
    Enable idempotent producers + transactions; consumers track offsets within transactions.

90. **Schema registry with Kafka?**  
    Enforce compatible evolution (backward/forward), reduce payload size, detect breaking changes.

91. **OpenAPI generation in Spring?**  
    springdoc-openapi to auto-generate docs and UI.

92. **Security with Spring Security?**  
    Authentication (JWT/OIDC), authorization via `@PreAuthorize`, method security and filters.

93. **CORS in Spring Security?**  
    Configure `CorsConfigurationSource` or http.cors() with allowed origins/headers/methods.

94. **Graceful shutdown in Spring Boot?**  
    `server.shutdown=graceful`, k8s preStop hooks, drain connection pools before exit.

95. **Actuator metrics to watch?**  
    HTTP/DB/MQ latencies, error rates, thread pools, GC, JVM memory, custom business KPIs.

96. **Thread pool tuning?**  
    Size based on CPU vs IO; isolate pools per dependency (bulkhead) and cap queues.

97. **Config secrets?**  
    Don’t in Git; use Vault/KMS/Secrets Manager; mount via env/volumes.

98. **Property precedence?**  
    Command line > env vars > application-*.yml > defaults.

99. **Versioning APIs in Spring?**  
    URI version (`/v1`), header, or content‑negotiation; deprecate before removal.

100. **Distributed tracing with Spring?**  
     Micrometer Tracing/Brave/OpenTelemetry: inject trace/span ids into logs/headers.

101. **Resilience4j circuit breaker config tips?**  
     Use sliding window, failure rate threshold, slow call threshold, and meaningful timeouts.

102. **Handling 429s?**  
     Retry with jitter + respect `Retry-After`; implement client‑side rate limiters.

103. **Request validation best practices?**  
     Validate at edges; return 400/422 with field errors; avoid partial success unless designed.

104. **File upload/download in Spring?**  
     Use streaming, limits, antivirus scanning, signed URLs via object storage.

105. **Clock abstraction in code?**  
     Inject `Clock` for testability; don’t call `System.currentTimeMillis()` directly in logic.

106. **Localization/i18n in APIs?**  
     Accept `Accept-Language`; keep server messages minimal; clients handle UX text.

107. **HSTS and TLS config?**  
     Force HTTPS, disable weak ciphers, pin certs at clients if needed.

108. **Request/response compression?**  
     Enable gzip/br; watch for already‑compressed media; size thresholds.

109. **HTTP keep-alive & connection pooling?**  
     Tune pools/timeouts to avoid connection storm or leaks.

110. **Handling partial failures in aggregators?**  
     Return partial data + errors structure, or degrade features gracefully.

111. **Idempotent POST implementation idea?**  
     Accept `Idempotency-Key`, store request hash + outcome, return cached response on replay.

112. **Schema validation for JSON?**  
     JSON Schema libraries or Bean Validation on DTOs; fail fast.

113. **Rate limit at gateway in Spring?**  
     Redis‑based token bucket via Spring Cloud Gateway filters.

114. **Expose build info?**  
     `/actuator/info` with git hash, build time, version for debugging.

115. **Property encryption?**  
     Jasypt or Vault; never home‑roll crypto.

116. **Graceful startup ordering?**  
     Depend on readiness checks and retries; avoid strict startup ordering across services.

117. **Upload large payloads reliably?**  
     Use chunking, presigned URLs, resumable uploads; avoid base64 in JSON.

118. **Testing timeouts/circuit breakers?**  
     Use `Awaitility`, fault injection, Testcontainers network emulation.

119. **Shadow traffic?**  
     Mirror prod requests to new version without impacting users to validate behavior.

120. **OpenTelemetry with Spring Boot?**  
     Auto-instrumentation agent + Micrometer bridge; export to OTLP collector (Jaeger/Tempo/New Relic).

---

## C. Architecture, Patterns & Data

121. **How do you pick service boundaries?**  
     Align with DDD bounded contexts, cohesion, and team ownership; minimize cross‑service chatter.

122. **Database per service?**  
     Prefer per‑service data ownership to avoid tight coupling; share via APIs/events, not shared DB.

123. **Handling distributed transactions?**  
     Prefer sagas; reserve 2PC for rare homogeneous systems due to coordination overhead.

124. **CQRS pattern?**  
     Separate command (write) and query (read) models for scale or complexity reasons.

125. **Event sourcing?**  
     Store state as immutable events; rebuild projections for queries; great auditability.

126. **Outbox pattern?**  
     Write domain change + event to same DB transaction; background relays to broker, ensuring no lost messages.

127. **Change Data Capture (CDC)?**  
     Stream DB changes via binlog (Debezium) to Kafka for integration with minimal app changes.

128. **API Composition vs Backend for Frontend (BFF)?**  
     Composition aggregates multiple services; BFF tailors APIs per client (web/mobile) to reduce chattiness.

129. **Strangler‑fig pattern?**  
     Gradually replace monolith endpoints by routing traffic to new microservices.

130. **Handling schema changes across services?**  
     Version events/fields with defaults; deploy tolerant readers first, then writers.

131. **Id mapping across services?**  
     Use immutable surrogate IDs; maintain mapping tables or derive from events.

132. **Consistency models selection?**  
     Choose per use case: strong (money transfers) vs eventual (catalog, analytics).

133. **Global search across services?**  
     Build read model (Elasticsearch) fed by events/CDC instead of cross‑service queries.

134. **Batch vs streaming?**  
     Batch for large periodic jobs; streaming for near‑real‑time updates.

135. **Multi‑tenancy approaches?**  
     Shared DB with tenant_id, schema‑per‑tenant, or DB‑per‑tenant; weigh isolation vs cost.

136. **Data retention & GDPR/DPDP compliance?**  
     TTLs, soft/hard deletes, encryption, subject access & erasure workflows.

137. **API id design tips?**  
     Use opaque IDs externally; avoid exposing internal keys or meaning.

138. **Pagination + sorting at scale?**  
     Use keyset pagination with indexed sort keys; avoid deep offsets.

139. **Hot partition avoidance?**  
     Add randomness to keys, time‑bucketing, or range sharding.

140. **DB sharding strategies?**  
     Range, hash, directory; evaluate rebalancing cost and cross‑shard queries.

141. **Read replicas and lag?**  
     Route read‑heavy traffic; handle replica lag with read‑your‑writes or stickiness.

142. **Global deployments & latency?**  
     Place data near users, edge caches, active‑active with conflict resolution.

143. **API deprecation strategy?**  
     Sunset headers, version windows, communication and dashboards to track usage.

144. **Backward compatibility tests?**  
     Replay production traffic, contract tests, consumer canary runs.

145. **Handling large reports/exports?**  
     Async job + polling or webhooks; stream results to object storage.

146. **Data ownership disputes between teams?**  
     Define authoritative source; replicate via events; avoid shared write access.

147. **Distributed locks?**  
     Use Redis/ZooKeeper for coordination; prefer idempotency over locking when possible.

148. **API id vs natural key?**  
     Prefer surrogate ids to avoid cascading updates and leaking business rules.

149. **Schema-on-read vs schema-on-write?**  
     Data lakes use schema-on-read; OLTP prefers schema-on-write for validation.

150. **GraphQL in microservices?**  
     Single graph layer over many services; watch N+1 via data loaders & caching.

151. **Denormalization trade‑offs?**  
     Speeds reads, complicates writes; use events to keep projections updated.

152. **Retries with idempotent writes?**  
     Store requestId + status; safe to retry after timeouts without double effects.

153. **Multi‑region failover?**  
     DNS/GSLB, active‑active or active‑passive; replicate data with RPO/RTO goals.

154. **Hands‑off scaling?**  
     Autoscalers (HPA/VPA), queue‑length based scaling, and SLO‑driven policies.

155. **Dealing with schema drift in events?**  
     Use schema registry, compatibility checks in CI, consumer tolerance.

156. **API compatibility at compile time?**  
     For gRPC/Protobuf use `reserved` fields/numbers; never reuse removed field numbers.

157. **Idempotent consumer with JPA?**  
     Unique constraint on messageId; upsert pattern; transactional outbox + consumer.

158. **When to split a service?**  
     If team friction, unrelated change cadence, or scalability isolation is needed.

159. **When not to split?**  
     If split increases chatty calls, circular dependencies, or immature platform capabilities.

160. **Centralized vs decentralized governance?**  
     Central standards for security/observability; decentralized tech choices within guardrails.

---

## D. Reliability, Observability, Security & DevOps

161. **SLO vs SLA vs SLI?**  
     SLI = metric; SLO = target; SLA = contractual promise with penalties.

162. **Four golden signals?**  
     Latency, traffic, errors, saturation.

163. **Error budgets?**  
     Acceptable unreliability buffer allowing controlled risk for releases.

164. **Tracing basics?**  
     Trace id spans across services; use baggage for user/session context.

165. **Structured logging?**  
     JSON logs with fields (traceId, userId, httpStatus); easy to query in ELK/Loki.

166. **Sampling strategies?**  
     Probabilistic, tail‑based; keep 100% of errors and rare paths.

167. **Time‑outs and retries defaults?**  
     Timeouts < 95th percentile; retries with exponential backoff + jitter; cap attempts.

168. **Load testing types?**  
     Smoke, stress, soak, capacity, chaos; use realistic data.

169. **Blue/green safety checks?**  
     Health, error rates, key KPIs, and traffic shadowing before flip.

170. **Canary metrics to watch?**  
     p95 latency, error %, saturation, business conversion; rollback if degraded.

171. **Secrets management?**  
     Vault/KMS, short‑lived credentials, rotate keys, avoid env var dumps in logs.

172. **mTLS between services?**  
     Authenticates both sides, encrypts in‑transit; often via service mesh.

173. **OWASP risks for APIs?**  
     Broken auth, excessive data exposure, injection, rate limit bypass, SSRF, insecure deserialization.

174. **Security testing?**  
     SAST, DAST, dependency scans, container scans, penetration tests.

175. **Docker image hardening?**  
     Distroless/alpine, non‑root user, minimal layers, pin versions, scan images.

176. **Kubernetes readiness/liveness probes?**  
     HTTP/TCP/command checks; align with app health and startup behavior.

177. **Resource requests/limits?**  
     Prevent noisy neighbors; right‑size via profiling; avoid OOMKills.

178. **HPA signals?**  
     CPU, memory, custom metrics (queue depth, RPS) for autoscaling.

179. **Zero‑downtime migrations?**  
     Expand‑migrate‑contract strategy; backward‑compatible releases.

180. **Disaster recovery (DR)?**  
     RTO/RPO targets, backups + restore drills, multi‑region strategies.

181. **Rollbacks vs roll‑forwards?**  
     Prefer roll‑forward with fixes; keep rollback path if needed.

182. **Immutability in deployments?**  
     Build once, promote; don’t mutate containers in prod.

183. **Infra drift detection?**  
     Use IaC plan checks, policy as code (OPA), drift tools.

184. **API rate‑limit fairness?**  
     Per‑key quotas with priority buckets; protect internal dependencies.

185. **Handling Secrets in CI/CD?**  
     Use secure stores, masked logs, ephemeral runners; avoid plaintext in pipeline files.

186. **Blue/green DB changes?**  
     Dual‑write/read strategies, shadow tables, compare checksums before cutover.

187. **Resilience testing in CI?**  
     Inject latency, kill containers, network partitions in automated tests.

188. **Caching invalidation strategies?**  
     Time‑based TTLs, write‑through/write‑behind, event‑driven cache evictions.

189. **Rate limit leak prevention?**  
     Align keys with identity, cleanse on logout/rotation, distributed counters.

190. **PII handling in logs/traces?**  
     Mask or avoid; enforce data classification and retention.

---

## E. Advanced & Scenario-Based

191. **Scenario: An order service times out on payment 5% of the time. What do you do?**  
     Measure p95/p99, add client timeouts < dependency p95, implement retries with idempotency keys, fallback to async confirmation, expose status endpoint, and use circuit breaker to shed load.

192. **Scenario: You need to migrate a monolith to microservices. First steps?**  
     Identify bounded contexts, add strangler gateway, carve out low‑risk read endpoints, introduce shared auth/observability, automate CI/CD before large splits.

193. **Scenario: Duplicate events causing double shipments. Fix?**  
     Add outbox + unique messageId with DB unique index, idempotent consumers, and at‑least‑once processing with dedupe cache.

194. **Scenario: Cross‑service reporting is slow due to fan‑out calls. Approach?**  
     Build read model (ES/OLAP) fed by CDC/events; expose reporting API backed by projection instead of live joins.

195. **Scenario: Need GDPR ‘right to be forgotten’ across services. Design?**  
     Central deletion orchestration publishing a `SubjectErasureRequested` event; services subscribe and execute irreversible deletion/anonymization with audit logs.

196. **Scenario: Hot key in Redis causing latency. Options?**  
     Add per‑key sharding, randomize key suffixes, local caches with TTL jitter, request coalescing (single-flight), and cap max in‑flight per key.

197. **Scenario: Canary shows increased 429s at gateway. Next steps?**  
     Inspect rate‑limit buckets, verify token refill, identify noisy clients, scale downstreams, add client‑side backoff and tune thresholds.

198. **Scenario: Multi‑region active‑active cart service. Conflict resolution?**  
     Use commutative operations (add/remove item), vector/lamport clocks, or CRDTs; last‑write‑wins only if UX acceptable.

199. **Scenario: Payments must never double‑charge. Architecture?**  
     Idempotent API with idempotency‑key per order, outbox for `PaymentAuthorized` event, exactly‑once Kafka processing, and reconciliation job comparing ledger vs provider.

200. **Scenario: A dependency has 99.9% SLO; your product needs 99.99%. What do you do?**  
     Add redundancy (multi‑AZ/region/providers), caching, graceful degradation, and avoid serial dependencies; compose reliability via retries and hedging where safe.

---

### Bonus Rapid‑Fire (Use in Whiteboard Rounds)
- Draw sequence diagram for `CreateOrder` saga (reserve inventory → authorize payment → confirm order → compensations).
- Design idempotent POST handler using `Idempotency-Key` and dedupe table.
- Show expand‑migrate‑contract DB migration steps for renaming a column.
- Sketch metrics you’d alert on for an API: latency p95>300ms, error>1%, saturation>80%.

---

### Final Tips for Interviews
- Start answers with trade‑offs and failure modes; mention observability.
- Emphasize automation (CI/CD, tests, IaC) and safe deployments (canary, flags).
- Bring a small story from your experience: problem → hypothesis → experiment → result.

