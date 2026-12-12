# Module 9: JVM Internals, Memory Management, Java I/O and Modern Java — Lab Problem Statements

---

## Lab 1: Class Loading Order, Delegation Hierarchy & JVM Memory Inspector
**File:** `Lab01_ClassLoadingAndMemoryInspector.java`  
**Topics Covered:** Class Loading/Linking/Initialization phases, static initialization order, Parent Delegation Model (`Bootstrap -> Platform -> Application`), JVM Memory Areas (`Heap`, `Stack`, `Metaspace`), GC MXBeans, `StackOverflowError` vs `OutOfMemoryError` concepts.

### Problem Statement
Build a JVM Internals Diagnostic Inspector that verifies lazy class initialization order, inspects the ClassLoader delegation chain, and reports live Heap & Garbage Collector metrics.

### Requirements
1. **Class Loading & Initialization Order:**
   - Define `ParentInit` and `ChildInit extends ParentInit` with static fields, static blocks, instance blocks, and constructors.
   - Trigger initialization lazily via `Class.forName(...)` or instantiation and print the exact execution trace.
2. **Parent Delegation Model:**
   - Print `getClassLoader()` for `String.class` (`null` -> Bootstrap), the current class (`Application`), and its `.getParent()` (`Platform`).
3. **JVM Memory & GC Telemetry:**
   - Use `Runtime.getRuntime()` and `ManagementFactory.getMemoryMXBean()` / `getGarbageCollectorMXBeans()` to print Heap `init`/`used`/`max` in MB and active GC collector names (e.g., G1).
4. **Stack Frame Depth Demo:**
   - Write a controlled recursive method measuring stack frame depth up to a safe limit and catching `StackOverflowError` cleanly on a bounded test to illustrate stack exhaustion vs heap allocation.

### Expected Output
Displays lazy class initialization sequence, Bootstrap/Platform/Application classloader hierarchy, live Heap & G1 GC stats, and safe stack-depth diagnostic output.

---

## Lab 2: Java I/O Byte/Character Streams & NIO.2 File Pipeline
**File:** `Lab02_JavaIOAndNIO2Pipeline.java`  
**Topics Covered:** `java.io` byte streams (`BufferedInputStream`/`BufferedOutputStream`) vs character streams (`BufferedReader`/`InputStreamReader` with `UTF-8`), `java.nio.file` (`Path.of`, `Files.writeString`, `Files.lines`, `Files.copy`, `Files.walk`), `try-with-resources`.

### Problem Statement
Create a Log Archiver & Analyzer that demonstrates both classic `java.io` decorator stream chains and modern NIO.2 `Path`/`Files` pipelines safely using `try-with-resources`.

### Requirements
1. Create a temporary working directory using `Files.createTempDirectory("java_io_lab_")`.
2. Write UTF-8 multi-line log entries to `app.log` using `Files.writeString(...)` with `StandardOpenOption`.
3. **Byte Stream Copy:** Copy `app.log` to `app_copy.bin` using buffered byte streams (`BufferedInputStream` + `BufferedOutputStream` with a `4096`-byte buffer) inside `try-with-resources`.
4. **Character Stream Reading (Explicit UTF-8):** Read `app_copy.bin` line by line using `BufferedReader(new InputStreamReader(new FileInputStream(...), StandardCharsets.UTF_8))`.
5. **NIO.2 Stream & Directory Walk:**
   - Filter `"ERROR"` lines using `try (Stream<String> lines = Files.lines(path))`.
   - List created files via `try (Stream<Path> walk = Files.walk(tempDir))` and clean up temporary files before exit.

### Expected Output
Creates and processes temporary log files, prints copied line counts, filtered `ERROR` lines, NIO.2 file walk listing, and cleans up temp artifacts cleanly.

---

## Lab 3: Custom Serialization (`transient`, `readResolve`) & Java 21 Pattern Matching
**File:** `Lab03_SerializationAndModernPatternMatching.java`  
**Topics Covered:** `Serializable`, `serialVersionUID`, `transient` & `static` fields, custom `writeObject`/`readObject`, `readResolve()` singleton preservation, `ObjectInputFilter`, and Java 21 `record` patterns + guarded `switch` + text blocks.

### Problem Statement
Build a secure Session Snapshot serializer and Java 21 event classifier that protects sensitive fields during serialization, preserves Singleton identity across deserialization, and formats reports with Java 21 pattern matching.

### Requirements
1. **Custom Serialization (`UserSession`):**
   - Implement `Serializable` with `private static final long serialVersionUID = 1L`.
   - Mark `transient String apiSecret` and `static int activeCount`.
   - Implement `private void writeObject` / `readObject` to encode/decode `apiSecret` (simple reversible Base64 masking) rather than leaving it `null` or plaintext.
2. **Singleton Preservation (`readResolve()`):**
   - Implement a `Serializable` `GatewayConfig` singleton with `readResolve()` returning `INSTANCE`, and prove `(deserialized == GatewayConfig.INSTANCE)` is `true`.
3. **In-Memory Serialization Round-Trip:**
   - Serialize/deserialize via `ByteArrayOutputStream` + `ObjectOutputStream` / `ObjectInputStream` (with an `ObjectInputFilter` whitelist for security!) inside `try-with-resources`.
4. **Java 21 Pattern Matching & Record Patterns:**
   - Model `sealed interface AuditEvent permits LoginEvent, TokenEvent` using `record`s and classify them with a guarded `switch` (`when` clause + `null` case + record pattern deconstruction).

### Expected Output
Confirms `static` field is not part of serialized state, `transient` secret is restored via custom `writeObject`/`readObject`, `GatewayConfig` maintains singleton identity via `readResolve()`, and prints pattern-matched audit classifications.

