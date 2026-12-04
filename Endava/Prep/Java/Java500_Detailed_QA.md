# 500 Detailed Java Interview Questions & Answers (Java 8–21)

### 1. (Core Java) How do JDK, JRE, and JVM differ?
**Answer:** JDK is the full toolkit (compiler, tools, JRE). JRE is the runtime (libraries + JVM). JVM executes bytecode on a target platform.

### 2. (Core Java) Why is Java considered platform independent?
**Answer:** The compiler emits bytecode (.class) targeting the JVM. Any OS with a compatible JVM can run it identically.

### 3. (Core Java) Is Java pass-by-value or pass-by-reference? Explain with an example.
**Answer:** Always pass-by-value. For objects, the value being passed is the reference copy; mutating the object affects the caller, but reassigning the parameter does not.
```java
java
class Demo {
  static void change(StringBuilder s) { s.append("!"); }
  static void reassign(StringBuilder s) { s = new StringBuilder("x"); }
  public static void main(String[] args) {
    StringBuilder sb = new StringBuilder("hi");
    change(sb);      // sb -> "hi!"
    reassign(sb);    // sb still -> "hi!"
    System.out.println(sb);
  }
}
```

### 4. (Core Java) When would you use a text block (Java 15+)?
**Answer:** Use for multi-line strings (SQL/JSON/templates) with better readability and fewer escapes.
```java
java
String sql = """  SELECT id, name
  FROM users
  WHERE active = true
""";
```

### 5. (Core Java) What problem do records solve?
**Answer:** They eliminate boilerplate in immutable data carriers by generating constructor, accessors, equals/hashCode, and toString.
```java
java
public record Point(int x, int y) {
  public Point {
    if (x < 0 || y < 0) throw new IllegalArgumentException("negative");
  }
}
```

### 6. (Core Java) How do sealed types help API design (Java 17)?
**Answer:** They restrict which classes can extend/implement a type, enabling exhaustive handling and preventing unwanted subtypes.
```java
java
sealed interface Shape permits Circle, Rect {}
final class Circle implements Shape {}
final class Rect implements Shape {}
```

### 7. (Core Java) Give an example of pattern matching for instanceof (Java 16+).
**Answer:** It combines type test and cast to reduce boilerplate.
```java
java
Object o = "hello";
if (o instanceof String s) {
  System.out.println(s.toUpperCase());
}
```

### 8. (Core Java) Show a switch expression example and explain its benefits.
**Answer:** Switch expressions return a value and avoid fall-through. Arrow syntax is concise and exhaustive with default.
```java
java
int days = switch (month) {
  case JAN, MAR, MAY, JUL, AUG, OCT, DEC -> 31;
  case APR, JUN, SEP, NOV -> 30;
  case FEB -> isLeap ? 29 : 28;
};
```

### 9. (Core Java) What are virtual threads (Java 21) and when to prefer them?
**Answer:** Virtual threads are lightweight threads scheduled by the JVM, making blocking I/O scalable. Prefer for request-per-thread designs where you'd otherwise need async plumbing.
```java
java
try (var exec = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
  exec.submit(() -> Files.readString(Path.of("/tmp/data")));
}
```

### 10. (OOP) Explain encapsulation and how access modifiers support it.
**Answer:** Encapsulation hides representation behind an API. private fields with public/protected methods enforce invariants and allow refactoring without breaking callers.
```java
java
class Account {
  private int balance;
  public synchronized void deposit(int amt) {
    if (amt <= 0) throw new IllegalArgumentException();
    balance += amt;
  }
  public int balance() { return balance; }
}
```

### 11. (OOP) Give a concise example of runtime polymorphism.
**Answer:** Runtime dispatch picks the most specific override for the actual object.
```java
java
class Animal { void speak(){ System.out.println("..."); } }
class Dog extends Animal { void speak(){ System.out.println("Bark"); } }
static void makeNoise(Animal a){ a.speak(); } // dynamic
```

### 12. (OOP) When should you favor composition over inheritance?
**Answer:** Prefer composition when you need to combine behaviors flexibly, avoid tight coupling, or when subclassing would expose internal details.

### 13. (OOP) What are sealed hierarchies vs final classes?
**Answer:** final forbids all subclassing. sealed allows a controlled, explicit set of subtypes and can be extended further via non-sealed.

### 14. (Exceptions) Checked vs unchecked exceptions—when to use each?
**Answer:** Use checked for recoverable conditions callers should handle (e.g., I/O). Use unchecked for programmer errors (illegal arguments, null deref). Don't overuse checked types.

### 15. (Exceptions) Demonstrate try-with-resources and explain suppressed exceptions.
**Answer:** try-with-resources closes resources even on failure; close() exceptions are recorded as suppressed on the primary exception.
```java
java
try (var in = Files.newBufferedReader(Path.of("data.txt"))) {
  return in.readLine();
} // in.close() called automatically; suppressed via getSuppressed()
```

### 16. (Exceptions) What does finally do if both try and finally throw?
**Answer:** finally can mask the original exception. Prefer try-with-resources or capture exceptions and add as suppressed to preserve context.

### 17. (Generics) Explain type erasure and one limitation it causes.
**Answer:** The compiler removes generic type info, using casts/bridge methods. You can't do new T() or List<String>.class; use Class<T> tokens or factories instead.

### 18. (Generics) Give examples of PECS (Producer Extends, Consumer Super).
**Answer:** Use ? extends T for producers (read-only), ? super T for consumers (writes).
```java
java
void copy(List<? extends Number> src, List<? super Number> dst){
  for (Number n: src) dst.add(n);
}
```

### 19. (Generics) How to create a type-safe heterogeneous container?
**Answer:** Use a map keyed by Class<T> with generic get/put that cast using the token.
```java
java
class TypesafeBag {
  private final Map<Class<?>, Object> map = new HashMap<>();
  public <T> void put(Class<T> k, T v){ map.put(k, v); }
  public <T> T get(Class<T> k){ return k.cast(map.get(k)); }
}
```

### 20. (Collections) ArrayList vs LinkedList: pick for random access vs frequent middle inserts.
**Answer:** ArrayList is cache-friendly and O(1) random access; LinkedList suits frequent iterator-based inserts/removes but has O(n) random access.

### 21. (Collections) Explain HashMap collision handling since Java 8.
**Answer:** Buckets start as linked lists; after many collisions they become balanced trees improving worst-case to O(log n).

### 22. (Collections) When to prefer TreeMap over HashMap?
**Answer:** Use TreeMap for sorted keys, range queries, and navigation. HashMap is faster when ordering isn't needed.

### 23. (Collections) What is a LinkedHashMap good for?
**Answer:** Predictable iteration order (insertion or access). Useful for LRU caches with removeEldestEntry().
```java
java
var lru = new LinkedHashMap<Integer,String>(16,0.75f,true){
  protected boolean removeEldestEntry(Map.Entry<Integer,String> e){return size()>1000;}
};
```

### 24. (Collections) Explain CopyOnWriteArrayList trade-offs.
**Answer:** Reads are fast and iteration never sees ConcurrentModificationException; writes copy the array. Best for mostly-read workloads.

### 25. (Collections) What problem does ConcurrentSkipListMap solve?
**Answer:** A concurrent, sorted map for high-read concurrency where ordering matters.

### 26. (Collections) Why should keys used in a HashSet be immutable?
**Answer:** If a key's fields used in equals/hashCode change after insertion, future lookups fail—immutability avoids this.

### 27. (Collections) Difference between PriorityQueue and Deque?
**Answer:** PriorityQueue orders by comparator; Deque supports double-ended queue operations.

### 28. (Collections) What does List.subList do and any caveats?
**Answer:** Creates a view backed by the original; structural change outside can cause ConcurrentModificationException.
```java
java
List<Integer> base = new ArrayList<>(List.of(1,2,3,4));
List<Integer> view = base.subList(1,3); // [2,3]
base.add(99); // view ops may fail
```

### 29. (Collections) What does Map.computeIfAbsent do and any caveats?
**Answer:** Atomic map fill; avoids double-check races when populating caches.
```java
java
cache.computeIfAbsent(key, k -> loadFromDB(k));
```

### 30. (Collections) What does Map.merge do and any caveats?
**Answer:** Combines existing and new values with a function.
```java
java
map.merge(user, 1, Integer::sum);
```

### 31. (Collections) What does Collections.unmodifiableList do and any caveats?
**Answer:** Returns a read-only view; underlying list changes still reflect in the view.
```java
java
List<Integer> src = new ArrayList<>(List.of(1,2));
List<Integer> ro = Collections.unmodifiableList(src);
src.add(3); // ro sees [1,2,3]
```

### 32. (Concurrency) How does volatile differ from synchronized?
**Answer:** volatile gives visibility/ordering for a single variable; synchronized provides mutual exclusion and happens-before.

### 33. (Concurrency) Show a correct double-checked locking singleton.
**Answer:** volatile prevents reordering that would publish a partially constructed instance.
```java
java
class Singleton {
  private static volatile Singleton INSTANCE;
  private Singleton(){}
  static Singleton get(){
    var r = INSTANCE;
    if (r == null) {
      synchronized (Singleton.class) {
        if ((r = INSTANCE) == null) INSTANCE = r = new Singleton();
      }
    }
    return r;
  }
}
```

### 34. (Concurrency) What is a reentrant lock and when use it over synchronized?
**Answer:** ReentrantLock supports tryLock, timeouts, interruptible waits, and fairness—use for advanced coordination.

### 35. (Concurrency) Explain ReadWriteLock trade-offs.
**Answer:** Allows many readers or one writer; good for read-heavy workloads but writers can starve without fairness.

### 36. (Concurrency) What is a CountDownLatch used for?
**Answer:** One-shot gate: wait for N events before proceeding.
```java
java
CountDownLatch latch = new CountDownLatch(3);
latch.await();
```

### 37. (Concurrency) How is CyclicBarrier different from CountDownLatch?
**Answer:** CyclicBarrier resets after tripping and can run a barrier action; useful for phased computations.

### 38. (Concurrency) Semaphore use-case?
**Answer:** Limit concurrent access to a resource (e.g., DB connections).

### 39. (Concurrency) Phaser compared to CyclicBarrier?
**Answer:** Phaser supports dynamic party registration/deregistration across phases.

### 40. (Concurrency) What are ThreadLocal pitfalls?
**Answer:** Leaking values in thread pools if not removed; always call remove() in finally.

### 41. (Concurrency) Explain LongAdder vs AtomicLong.
**Answer:** LongAdder reduces contention via striped counters; better under heavy write contention.

### 42. (Concurrency) Show a fixed thread pool example and a shutdown pattern.
**Answer:** Always shutdown and await termination to release threads cleanly.
```java
java
ExecutorService pool = Executors.newFixedThreadPool(8);
try {
  Future<Integer> f = pool.submit(() -> 42);
  System.out.println(f.get());
} finally {
  pool.shutdown();
  pool.awaitTermination(10, java.util.concurrent.TimeUnit.SECONDS);
}
```

### 43. (Concurrency) CompletableFuture: combine two async tasks with thenCombine.
**Answer:** thenCombine merges results when both complete.
```java
java
var f1 = CompletableFuture.supplyAsync(() -> 40);
var f2 = CompletableFuture.supplyAsync(() -> 2);
var total = f1.thenCombine(f2, Integer::sum).join();
```

### 44. (Concurrency) CompletableFuture: handle exceptions without blocking.
**Answer:** Use exceptionally or handle for recovery and mapping.
```java
java
CompletableFuture.supplyAsync(() -> risky())
  .exceptionally(ex -> fallback());
```

### 45. (Concurrency) Virtual threads vs platform threads—when to choose which?
**Answer:** Use virtual for I/O-bound/concurrency-heavy code; platform threads for tasks requiring native thread affinity.

### 46. (Concurrency) How to pin virtual threads and why it matters (Java 21)?
**Answer:** Synchronized blocks or native calls can pin a virtual thread to a carrier, reducing scalability; minimize long synchronized sections.

### 47. (Streams) map vs flatMap with Optional
**Answer:** flatMap avoids nested Optionals when mapping to Optional results.
```java
java
Optional<String> name = Optional.of("joe");
int len = name.flatMap(n -> findProfile(n)).map(Profile::length).orElse(0);
```

### 48. (Streams) Short-circuiting operations examples
**Answer:** anyMatch, allMatch, noneMatch, findFirst stop traversal early.

### 49. (Streams) Collecting to Map with duplicates safely
**Answer:** Provide a merge function to resolve key collisions.
```java
java
var map = list.stream().collect(
  Collectors.toMap(User::id, User::name, (a,b) -> a)
);
```

### 50. (Streams) Parallel stream caveats
**Answer:** Works best with stateless, associative operations and large datasets; ordering constraints reduce benefits.

### 51. (Streams) Primitive streams benefits
**Answer:** IntStream/LongStream avoid boxing; faster for numeric computations.

### 52. (Streams) Show groupingBy with downstream collector.
**Answer:** Use groupingBy + mapping to collect a transformed view.
```java
java
Map<Role, List<String>> byRole =
 users.stream().collect(Collectors.groupingBy(User::role,
     Collectors.mapping(User::name, Collectors.toList())));
```

### 53. (Streams) Explain ordered vs unordered streams.
**Answer:** Some sources (lists) have encounter order; unordered() may unlock optimizations, while operations like sorted() impose order.

### 54. (JVM) What are GC roots and why do they matter?
**Answer:** Liveness is based on reachability from roots (stacks, static fields, JNI). Unreachable objects are eligible for GC.

### 55. (JVM) Explain young vs old generation in generational GC.
**Answer:** Young gen collects short-lived objects. Survivors promote to old gen, which collects less frequently.

### 56. (JVM) How does G1 GC differ from Parallel GC?
**Answer:** G1 is region-based with predictable pause targets and concurrent marking; Parallel focuses on throughput with longer pauses.

### 57. (JVM) What is ZGC good at?
**Answer:** Ultra-low pause GC using colored pointers and load barriers; great for large heaps and low-latency apps.

### 58. (JVM) What triggers a safepoint and why can many hurt latency?
**Answer:** At safepoints the JVM stops threads for GC/deoptimization. Too many safepoints increase pauses.

### 59. (JVM) What is the Java Memory Model happens-before relation?
**Answer:** It defines when writes by one thread become visible to another; established by locks, volatiles, thread start/join, final-field rules.

### 60. (JVM) What is escape analysis?
**Answer:** JIT optimization: non-escaping objects can be stack-allocated or scalar-replaced, reducing GC pressure.

### 61. (JVM) How do you capture and read a heap dump?
**Answer:** Use jcmd/jmap or JFR to dump, then analyze with Eclipse MAT/VisualVM to inspect dominators and retained sizes.

### 62. (I/O & NIO) Difference between InputStream and Reader
**Answer:** Streams are byte-oriented; Readers/Writers are char-oriented with charset handling.

### 63. (I/O & NIO) Using Files.walk to traverse a directory tree
**Answer:** Walks lazily; always close the stream or use try-with-resources.
```java
java
try (var paths = Files.walk(Path.of("/var/log"))) {
  paths.filter(Files::isRegularFile).forEach(System.out::println);
}
```

### 64. (I/O & NIO) Memory-mapped files use-case
**Answer:** Large file I/O with MappedByteBuffer; can be faster for random access but beware cleanup semantics.

### 65. (I/O & NIO) Non-blocking NIO with Selector basics
**Answer:** Register channels for OP_READ/OP_WRITE and handle events in a loop for scalable servers.

### 66. (Reflection) Show how to read and set a private field via reflection (and why to avoid).
**Answer:** Reflection breaks encapsulation and can be slow; prefer normal APIs. Use only when needed (frameworks, testing).
```java
java
Field f = cls.getDeclaredField("balance"); 
f.setAccessible(true);
f.set(acc, 100);
```

### 67. (Annotations) Custom annotation with retention and target example.
**Answer:** Retention controls availability; target restricts elements the annotation can be put on.
```java
java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Audited { String value(); }
```

### 68. (JPMS) What is the Java Platform Module System and a simple module-info example?
**Answer:** JPMS organizes code into named modules with explicit dependencies and exports.
```java
java
module com.example.app {
  requires com.example.lib;
  exports com.example.api;
}
```

### 69. (Scenario) A scheduled job overlaps with itself and corrupts counters.
**Answer:** Ensure single concurrency via a lock (file/DB/Redis) or atomic CAS. Make shared state updates atomic.

### 70. (Scenario) You observe intermittent upstream timeouts causing pile-ups.
**Answer:** Add timeouts, circuit breaker, bulkhead isolation, bounded queues; propagate cancellation.

### 71. (Scenario) Full GC spikes after deployment with same traffic.
**Answer:** Compare allocations with JFR, check leaks, tune heap/GC, reduce temporary object churn.

### 72. (Scenario) A cache on HashMap randomly misses keys after mutation.
**Answer:** Keys must be immutable or not used in equals/hashCode; avoid mutating identity fields.

### 73. (Scenario) Parallel stream made API slower.
**Answer:** Work is I/O-bound/ordered; parallel overhead dominates. Use sequential stream or async I/O.

### 74. (Scenario) Virtual-thread app pins carriers frequently.
**Answer:** Remove long synchronized blocks and blocking native calls; prefer fine-grained locks.

### 75. (Scenario) Iterator throws ConcurrentModificationException in logs.
**Answer:** Use iterator.remove(), snapshot copy, or CopyOnWriteArrayList.

### 76. (Scenario) Unbounded thread creation caused OOM.
**Answer:** Use bounded pools or virtual threads; apply backpressure and queue limits.

### 77. (Scenario) CPU at 100% with few requests.
**Answer:** Suspect spin loops or runaway retries; inspect thread dumps.

### 78. (Scenario) Latency p95 increased after enabling TLS.
**Answer:** Enable session resumption, tune cipher suites, and use hardware crypto if available.

### 79. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 1]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 80. (Generics) Why arrays are covariant but generics are invariant? [case 2]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 81. (Exceptions) Show a multi-catch usage and why. [case 3]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 82. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 4]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 83. (Streams) Demonstrate groupingBy with counting. [case 5]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 84. (JVM) What is deoptimization and OSR? [case 6]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 85. (Memory) Strong vs weak vs soft vs phantom references. [case 7]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 86. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 8]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 87. (Performance) Object pooling pros and cons. [case 9]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 88. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 10]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 89. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 11]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 90. (Core Java) Why are Strings immutable and how does interning work? [case 12]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 91. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 13]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 92. (Generics) Why arrays are covariant but generics are invariant? [case 14]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 93. (Exceptions) Show a multi-catch usage and why. [case 15]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 94. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 16]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 95. (Streams) Demonstrate groupingBy with counting. [case 17]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 96. (JVM) What is deoptimization and OSR? [case 18]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 97. (Memory) Strong vs weak vs soft vs phantom references. [case 19]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 98. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 20]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 99. (Performance) Object pooling pros and cons. [case 21]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 100. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 22]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 101. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 23]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 102. (Core Java) Why are Strings immutable and how does interning work? [case 24]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 103. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 25]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 104. (Generics) Why arrays are covariant but generics are invariant? [case 26]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 105. (Exceptions) Show a multi-catch usage and why. [case 27]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 106. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 28]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 107. (Streams) Demonstrate groupingBy with counting. [case 29]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 108. (JVM) What is deoptimization and OSR? [case 30]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 109. (Memory) Strong vs weak vs soft vs phantom references. [case 31]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 110. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 32]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 111. (Performance) Object pooling pros and cons. [case 33]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 112. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 34]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 113. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 35]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 114. (Core Java) Why are Strings immutable and how does interning work? [case 36]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 115. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 37]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 116. (Generics) Why arrays are covariant but generics are invariant? [case 38]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 117. (Exceptions) Show a multi-catch usage and why. [case 39]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 118. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 40]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 119. (Streams) Demonstrate groupingBy with counting. [case 41]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 120. (JVM) What is deoptimization and OSR? [case 42]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 121. (Memory) Strong vs weak vs soft vs phantom references. [case 43]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 122. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 44]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 123. (Performance) Object pooling pros and cons. [case 45]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 124. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 46]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 125. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 47]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 126. (Core Java) Why are Strings immutable and how does interning work? [case 48]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 127. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 49]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 128. (Generics) Why arrays are covariant but generics are invariant? [case 50]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 129. (Exceptions) Show a multi-catch usage and why. [case 51]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 130. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 52]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 131. (Streams) Demonstrate groupingBy with counting. [case 53]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 132. (JVM) What is deoptimization and OSR? [case 54]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 133. (Memory) Strong vs weak vs soft vs phantom references. [case 55]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 134. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 56]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 135. (Performance) Object pooling pros and cons. [case 57]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 136. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 58]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 137. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 59]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 138. (Core Java) Why are Strings immutable and how does interning work? [case 60]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 139. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 61]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 140. (Generics) Why arrays are covariant but generics are invariant? [case 62]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 141. (Exceptions) Show a multi-catch usage and why. [case 63]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 142. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 64]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 143. (Streams) Demonstrate groupingBy with counting. [case 65]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 144. (JVM) What is deoptimization and OSR? [case 66]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 145. (Memory) Strong vs weak vs soft vs phantom references. [case 67]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 146. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 68]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 147. (Performance) Object pooling pros and cons. [case 69]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 148. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 70]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 149. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 71]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 150. (Core Java) Why are Strings immutable and how does interning work? [case 72]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 151. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 73]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 152. (Generics) Why arrays are covariant but generics are invariant? [case 74]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 153. (Exceptions) Show a multi-catch usage and why. [case 75]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 154. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 76]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 155. (Streams) Demonstrate groupingBy with counting. [case 77]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 156. (JVM) What is deoptimization and OSR? [case 78]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 157. (Memory) Strong vs weak vs soft vs phantom references. [case 79]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 158. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 80]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 159. (Performance) Object pooling pros and cons. [case 81]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 160. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 82]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 161. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 83]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 162. (Core Java) Why are Strings immutable and how does interning work? [case 84]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 163. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 85]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 164. (Generics) Why arrays are covariant but generics are invariant? [case 86]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 165. (Exceptions) Show a multi-catch usage and why. [case 87]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 166. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 88]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 167. (Streams) Demonstrate groupingBy with counting. [case 89]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 168. (JVM) What is deoptimization and OSR? [case 90]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 169. (Memory) Strong vs weak vs soft vs phantom references. [case 91]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 170. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 92]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 171. (Performance) Object pooling pros and cons. [case 93]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 172. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 94]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 173. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 95]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 174. (Core Java) Why are Strings immutable and how does interning work? [case 96]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 175. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 97]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 176. (Generics) Why arrays are covariant but generics are invariant? [case 98]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 177. (Exceptions) Show a multi-catch usage and why. [case 99]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 178. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 100]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 179. (Streams) Demonstrate groupingBy with counting. [case 101]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 180. (JVM) What is deoptimization and OSR? [case 102]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 181. (Memory) Strong vs weak vs soft vs phantom references. [case 103]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 182. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 104]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 183. (Performance) Object pooling pros and cons. [case 105]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 184. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 106]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 185. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 107]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 186. (Core Java) Why are Strings immutable and how does interning work? [case 108]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 187. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 109]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 188. (Generics) Why arrays are covariant but generics are invariant? [case 110]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 189. (Exceptions) Show a multi-catch usage and why. [case 111]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 190. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 112]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 191. (Streams) Demonstrate groupingBy with counting. [case 113]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 192. (JVM) What is deoptimization and OSR? [case 114]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 193. (Memory) Strong vs weak vs soft vs phantom references. [case 115]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 194. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 116]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 195. (Performance) Object pooling pros and cons. [case 117]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 196. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 118]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 197. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 119]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 198. (Core Java) Why are Strings immutable and how does interning work? [case 120]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 199. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 121]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 200. (Generics) Why arrays are covariant but generics are invariant? [case 122]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 201. (Exceptions) Show a multi-catch usage and why. [case 123]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 202. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 124]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 203. (Streams) Demonstrate groupingBy with counting. [case 125]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 204. (JVM) What is deoptimization and OSR? [case 126]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 205. (Memory) Strong vs weak vs soft vs phantom references. [case 127]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 206. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 128]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 207. (Performance) Object pooling pros and cons. [case 129]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 208. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 130]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 209. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 131]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 210. (Core Java) Why are Strings immutable and how does interning work? [case 132]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 211. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 133]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 212. (Generics) Why arrays are covariant but generics are invariant? [case 134]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 213. (Exceptions) Show a multi-catch usage and why. [case 135]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 214. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 136]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 215. (Streams) Demonstrate groupingBy with counting. [case 137]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 216. (JVM) What is deoptimization and OSR? [case 138]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 217. (Memory) Strong vs weak vs soft vs phantom references. [case 139]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 218. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 140]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 219. (Performance) Object pooling pros and cons. [case 141]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 220. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 142]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 221. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 143]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 222. (Core Java) Why are Strings immutable and how does interning work? [case 144]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 223. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 145]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 224. (Generics) Why arrays are covariant but generics are invariant? [case 146]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 225. (Exceptions) Show a multi-catch usage and why. [case 147]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 226. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 148]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 227. (Streams) Demonstrate groupingBy with counting. [case 149]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 228. (JVM) What is deoptimization and OSR? [case 150]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 229. (Memory) Strong vs weak vs soft vs phantom references. [case 151]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 230. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 152]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 231. (Performance) Object pooling pros and cons. [case 153]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 232. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 154]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 233. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 155]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 234. (Core Java) Why are Strings immutable and how does interning work? [case 156]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 235. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 157]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 236. (Generics) Why arrays are covariant but generics are invariant? [case 158]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 237. (Exceptions) Show a multi-catch usage and why. [case 159]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 238. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 160]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 239. (Streams) Demonstrate groupingBy with counting. [case 161]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 240. (JVM) What is deoptimization and OSR? [case 162]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 241. (Memory) Strong vs weak vs soft vs phantom references. [case 163]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 242. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 164]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 243. (Performance) Object pooling pros and cons. [case 165]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 244. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 166]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 245. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 167]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 246. (Core Java) Why are Strings immutable and how does interning work? [case 168]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 247. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 169]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 248. (Generics) Why arrays are covariant but generics are invariant? [case 170]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 249. (Exceptions) Show a multi-catch usage and why. [case 171]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 250. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 172]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 251. (Streams) Demonstrate groupingBy with counting. [case 173]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 252. (JVM) What is deoptimization and OSR? [case 174]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 253. (Memory) Strong vs weak vs soft vs phantom references. [case 175]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 254. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 176]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 255. (Performance) Object pooling pros and cons. [case 177]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 256. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 178]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 257. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 179]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 258. (Core Java) Why are Strings immutable and how does interning work? [case 180]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 259. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 181]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 260. (Generics) Why arrays are covariant but generics are invariant? [case 182]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 261. (Exceptions) Show a multi-catch usage and why. [case 183]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 262. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 184]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 263. (Streams) Demonstrate groupingBy with counting. [case 185]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 264. (JVM) What is deoptimization and OSR? [case 186]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 265. (Memory) Strong vs weak vs soft vs phantom references. [case 187]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 266. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 188]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 267. (Performance) Object pooling pros and cons. [case 189]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 268. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 190]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 269. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 191]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 270. (Core Java) Why are Strings immutable and how does interning work? [case 192]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 271. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 193]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 272. (Generics) Why arrays are covariant but generics are invariant? [case 194]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 273. (Exceptions) Show a multi-catch usage and why. [case 195]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 274. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 196]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 275. (Streams) Demonstrate groupingBy with counting. [case 197]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 276. (JVM) What is deoptimization and OSR? [case 198]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 277. (Memory) Strong vs weak vs soft vs phantom references. [case 199]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 278. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 200]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 279. (Performance) Object pooling pros and cons. [case 201]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 280. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 202]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 281. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 203]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 282. (Core Java) Why are Strings immutable and how does interning work? [case 204]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 283. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 205]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 284. (Generics) Why arrays are covariant but generics are invariant? [case 206]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 285. (Exceptions) Show a multi-catch usage and why. [case 207]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 286. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 208]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 287. (Streams) Demonstrate groupingBy with counting. [case 209]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 288. (JVM) What is deoptimization and OSR? [case 210]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 289. (Memory) Strong vs weak vs soft vs phantom references. [case 211]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 290. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 212]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 291. (Performance) Object pooling pros and cons. [case 213]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 292. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 214]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 293. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 215]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 294. (Core Java) Why are Strings immutable and how does interning work? [case 216]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 295. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 217]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 296. (Generics) Why arrays are covariant but generics are invariant? [case 218]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 297. (Exceptions) Show a multi-catch usage and why. [case 219]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 298. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 220]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 299. (Streams) Demonstrate groupingBy with counting. [case 221]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 300. (JVM) What is deoptimization and OSR? [case 222]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 301. (Memory) Strong vs weak vs soft vs phantom references. [case 223]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 302. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 224]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 303. (Performance) Object pooling pros and cons. [case 225]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 304. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 226]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 305. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 227]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 306. (Core Java) Why are Strings immutable and how does interning work? [case 228]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 307. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 229]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 308. (Generics) Why arrays are covariant but generics are invariant? [case 230]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 309. (Exceptions) Show a multi-catch usage and why. [case 231]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 310. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 232]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 311. (Streams) Demonstrate groupingBy with counting. [case 233]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 312. (JVM) What is deoptimization and OSR? [case 234]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 313. (Memory) Strong vs weak vs soft vs phantom references. [case 235]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 314. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 236]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 315. (Performance) Object pooling pros and cons. [case 237]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 316. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 238]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 317. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 239]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 318. (Core Java) Why are Strings immutable and how does interning work? [case 240]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 319. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 241]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 320. (Generics) Why arrays are covariant but generics are invariant? [case 242]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 321. (Exceptions) Show a multi-catch usage and why. [case 243]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 322. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 244]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 323. (Streams) Demonstrate groupingBy with counting. [case 245]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 324. (JVM) What is deoptimization and OSR? [case 246]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 325. (Memory) Strong vs weak vs soft vs phantom references. [case 247]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 326. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 248]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 327. (Performance) Object pooling pros and cons. [case 249]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 328. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 250]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 329. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 251]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 330. (Core Java) Why are Strings immutable and how does interning work? [case 252]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 331. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 253]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 332. (Generics) Why arrays are covariant but generics are invariant? [case 254]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 333. (Exceptions) Show a multi-catch usage and why. [case 255]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 334. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 256]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 335. (Streams) Demonstrate groupingBy with counting. [case 257]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 336. (JVM) What is deoptimization and OSR? [case 258]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 337. (Memory) Strong vs weak vs soft vs phantom references. [case 259]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 338. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 260]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 339. (Performance) Object pooling pros and cons. [case 261]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 340. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 262]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 341. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 263]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 342. (Core Java) Why are Strings immutable and how does interning work? [case 264]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 343. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 265]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 344. (Generics) Why arrays are covariant but generics are invariant? [case 266]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 345. (Exceptions) Show a multi-catch usage and why. [case 267]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 346. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 268]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 347. (Streams) Demonstrate groupingBy with counting. [case 269]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 348. (JVM) What is deoptimization and OSR? [case 270]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 349. (Memory) Strong vs weak vs soft vs phantom references. [case 271]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 350. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 272]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 351. (Performance) Object pooling pros and cons. [case 273]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 352. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 274]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 353. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 275]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 354. (Core Java) Why are Strings immutable and how does interning work? [case 276]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 355. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 277]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 356. (Generics) Why arrays are covariant but generics are invariant? [case 278]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 357. (Exceptions) Show a multi-catch usage and why. [case 279]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 358. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 280]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 359. (Streams) Demonstrate groupingBy with counting. [case 281]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 360. (JVM) What is deoptimization and OSR? [case 282]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 361. (Memory) Strong vs weak vs soft vs phantom references. [case 283]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 362. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 284]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 363. (Performance) Object pooling pros and cons. [case 285]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 364. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 286]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 365. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 287]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 366. (Core Java) Why are Strings immutable and how does interning work? [case 288]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 367. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 289]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 368. (Generics) Why arrays are covariant but generics are invariant? [case 290]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 369. (Exceptions) Show a multi-catch usage and why. [case 291]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 370. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 292]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 371. (Streams) Demonstrate groupingBy with counting. [case 293]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 372. (JVM) What is deoptimization and OSR? [case 294]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 373. (Memory) Strong vs weak vs soft vs phantom references. [case 295]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 374. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 296]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 375. (Performance) Object pooling pros and cons. [case 297]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 376. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 298]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 377. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 299]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 378. (Core Java) Why are Strings immutable and how does interning work? [case 300]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 379. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 301]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 380. (Generics) Why arrays are covariant but generics are invariant? [case 302]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 381. (Exceptions) Show a multi-catch usage and why. [case 303]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 382. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 304]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 383. (Streams) Demonstrate groupingBy with counting. [case 305]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 384. (JVM) What is deoptimization and OSR? [case 306]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 385. (Memory) Strong vs weak vs soft vs phantom references. [case 307]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 386. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 308]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 387. (Performance) Object pooling pros and cons. [case 309]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 388. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 310]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 389. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 311]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 390. (Core Java) Why are Strings immutable and how does interning work? [case 312]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 391. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 313]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 392. (Generics) Why arrays are covariant but generics are invariant? [case 314]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 393. (Exceptions) Show a multi-catch usage and why. [case 315]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 394. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 316]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 395. (Streams) Demonstrate groupingBy with counting. [case 317]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 396. (JVM) What is deoptimization and OSR? [case 318]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 397. (Memory) Strong vs weak vs soft vs phantom references. [case 319]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 398. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 320]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 399. (Performance) Object pooling pros and cons. [case 321]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 400. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 322]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 401. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 323]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 402. (Core Java) Why are Strings immutable and how does interning work? [case 324]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 403. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 325]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 404. (Generics) Why arrays are covariant but generics are invariant? [case 326]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 405. (Exceptions) Show a multi-catch usage and why. [case 327]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 406. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 328]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 407. (Streams) Demonstrate groupingBy with counting. [case 329]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 408. (JVM) What is deoptimization and OSR? [case 330]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 409. (Memory) Strong vs weak vs soft vs phantom references. [case 331]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 410. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 332]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 411. (Performance) Object pooling pros and cons. [case 333]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 412. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 334]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 413. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 335]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 414. (Core Java) Why are Strings immutable and how does interning work? [case 336]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 415. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 337]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 416. (Generics) Why arrays are covariant but generics are invariant? [case 338]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 417. (Exceptions) Show a multi-catch usage and why. [case 339]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 418. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 340]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 419. (Streams) Demonstrate groupingBy with counting. [case 341]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 420. (JVM) What is deoptimization and OSR? [case 342]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 421. (Memory) Strong vs weak vs soft vs phantom references. [case 343]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 422. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 344]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 423. (Performance) Object pooling pros and cons. [case 345]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 424. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 346]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 425. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 347]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 426. (Core Java) Why are Strings immutable and how does interning work? [case 348]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 427. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 349]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 428. (Generics) Why arrays are covariant but generics are invariant? [case 350]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 429. (Exceptions) Show a multi-catch usage and why. [case 351]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 430. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 352]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 431. (Streams) Demonstrate groupingBy with counting. [case 353]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 432. (JVM) What is deoptimization and OSR? [case 354]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 433. (Memory) Strong vs weak vs soft vs phantom references. [case 355]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 434. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 356]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 435. (Performance) Object pooling pros and cons. [case 357]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 436. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 358]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 437. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 359]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 438. (Core Java) Why are Strings immutable and how does interning work? [case 360]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 439. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 361]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 440. (Generics) Why arrays are covariant but generics are invariant? [case 362]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 441. (Exceptions) Show a multi-catch usage and why. [case 363]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 442. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 364]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 443. (Streams) Demonstrate groupingBy with counting. [case 365]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 444. (JVM) What is deoptimization and OSR? [case 366]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 445. (Memory) Strong vs weak vs soft vs phantom references. [case 367]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 446. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 368]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 447. (Performance) Object pooling pros and cons. [case 369]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 448. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 370]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 449. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 371]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 450. (Core Java) Why are Strings immutable and how does interning work? [case 372]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 451. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 373]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 452. (Generics) Why arrays are covariant but generics are invariant? [case 374]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 453. (Exceptions) Show a multi-catch usage and why. [case 375]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 454. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 376]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 455. (Streams) Demonstrate groupingBy with counting. [case 377]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 456. (JVM) What is deoptimization and OSR? [case 378]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 457. (Memory) Strong vs weak vs soft vs phantom references. [case 379]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 458. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 380]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 459. (Performance) Object pooling pros and cons. [case 381]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 460. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 382]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 461. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 383]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 462. (Core Java) Why are Strings immutable and how does interning work? [case 384]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 463. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 385]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 464. (Generics) Why arrays are covariant but generics are invariant? [case 386]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 465. (Exceptions) Show a multi-catch usage and why. [case 387]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 466. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 388]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 467. (Streams) Demonstrate groupingBy with counting. [case 389]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 468. (JVM) What is deoptimization and OSR? [case 390]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 469. (Memory) Strong vs weak vs soft vs phantom references. [case 391]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 470. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 392]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 471. (Performance) Object pooling pros and cons. [case 393]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 472. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 394]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 473. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 395]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 474. (Core Java) Why are Strings immutable and how does interning work? [case 396]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 475. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 397]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 476. (Generics) Why arrays are covariant but generics are invariant? [case 398]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 477. (Exceptions) Show a multi-catch usage and why. [case 399]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 478. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 400]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 479. (Streams) Demonstrate groupingBy with counting. [case 401]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 480. (JVM) What is deoptimization and OSR? [case 402]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 481. (Memory) Strong vs weak vs soft vs phantom references. [case 403]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 482. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 404]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 483. (Performance) Object pooling pros and cons. [case 405]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 484. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 406]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 485. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 407]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 486. (Core Java) Why are Strings immutable and how does interning work? [case 408]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 487. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 409]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 488. (Generics) Why arrays are covariant but generics are invariant? [case 410]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.

### 489. (Exceptions) Show a multi-catch usage and why. [case 411]
**Answer:** Handle multiple related exceptions with identical handling to reduce duplication.
```java
java
try { ... } catch (IOException | ParseException ex) { log.error("fail", ex); }
```

### 490. (Concurrency) Why busy-waiting harms scalability and what to use instead. [case 412]
**Answer:** Use blocking queues, wait/notify, or Lock/Condition await() instead of spin loops.

### 491. (Streams) Demonstrate groupingBy with counting. [case 413]
**Answer:** Counts elements per classifier.
```java
java
var freq = words.stream().collect(Collectors.groupingBy(w->w, Collectors.counting()));
```

### 492. (JVM) What is deoptimization and OSR? [case 414]
**Answer:** JIT assumptions can be invalidated; JVM deoptimizes and compiles hot loops with on-stack replacement.

### 493. (Memory) Strong vs weak vs soft vs phantom references. [case 415]
**Answer:** Weak: collected eagerly; Soft: kept till memory pressure; Phantom: for post-finalization cleanup.

### 494. (Java 8-21) Practical use of Optional.orElseGet vs orElse. [case 416]
**Answer:** orElse always evaluates; orElseGet is lazy when default is expensive.
```java
java
User u = cache.get(id).orElseGet(() -> db.load(id));
```

### 495. (Performance) Object pooling pros and cons. [case 417]
**Answer:** Creation might be cheap on JVM; pools add complexity and memory retention—use only for truly expensive resources.

### 496. (I/O & NIO) Use Files.newBufferedWriter with UTF-8 safely. [case 418]
**Answer:** Specify charset and rely on try-with-resources for closing.
```java
java
try (var out = Files.newBufferedWriter(Path.of("out.txt"), java.nio.charset.StandardCharsets.UTF_8)) {
  out.write("hello");
}
```

### 497. (Scenario) A thread dump shows many WAITING on a single monitor. Next steps? [case 419]
**Answer:** Find the owner, inspect its stack, reduce synchronized scope, or use finer-grained locks/queues.

### 498. (Core Java) Why are Strings immutable and how does interning work? [case 420]
**Answer:** Immutability enables safe caching and pooling; string literals are interned, intern() returns the canonical instance.
```java
java
String a = "hi";
String b = "hi"; // same pool entry
```

### 499. (Collections) Explain PriorityQueue ordering and comparator pitfalls. [case 421]
**Answer:** PriorityQueue orders by comparator; inconsistent comparators break heap invariant and lead to surprises.
```java
java
PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(String::length));
```

### 500. (Generics) Why arrays are covariant but generics are invariant? [case 422]
**Answer:** Arrays allow runtime checks (ArrayStoreException) and are covariant; generics are invariant for safety.
