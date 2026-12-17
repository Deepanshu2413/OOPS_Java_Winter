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


---

---

## Topic-Wise Mini Practice Problems (9.1 – 9.14)

- **9.1 JVM Architecture** ([`JvmArchStats.java`](Topic_Practice/JvmArchStats.java)): Print available CPU cores for the JVM execution engine alongside initial and max heap memory.
- **9.2 Class Loading, Linking and Initialization** ([`ClassInitOrder.java`](Topic_Practice/ClassInitOrder.java)): Observe static field initialization order when loading a class for the first time.
- **9.3 Class Loader Delegation Model** ([`LoaderHierarchy.java`](Topic_Practice/LoaderHierarchy.java)): Print the Bootstrap (null), Platform, and Application ClassLoaders using getClassLoader().
- **9.4 JVM Memory Areas** ([`MemAreasDemo.java`](Topic_Practice/MemAreasDemo.java)): Use ManagementFactory to inspect current Heap vs Non-Heap (Metaspace) memory usage in KB.
- **9.5 Garbage Collection Algorithms and Collectors** ([`GcStatsDemo.java`](Topic_Practice/GcStatsDemo.java)): Query ManagementFactory.getGarbageCollectorMXBeans() to print the active GC collectors and counts.
- **9.6 G1 Garbage Collector Overview** ([`G1Check.java`](Topic_Practice/G1Check.java)): Print whether G1 GC is active in the current JVM via GarbageCollectorMXBean names.
- **9.7 Memory Leaks and OutOfMemoryError** ([`ErrorDiag.java`](Topic_Practice/ErrorDiag.java)): Demonstrate catching StackOverflowError cleanly in a diagnostic test while avoiding unbounded Heap leaks.
- **9.8 Just-In-Time (JIT) Compilation** ([`JitWarmup.java`](Topic_Practice/JitWarmup.java)): Run a warm-up loop followed by a timed loop to show hot-method JIT execution speed.
- **9.9 Java I/O and NIO Fundamentals** ([`NioQuick.java`](Topic_Practice/NioQuick.java)): Create a temp file via NIO.2 Files.createTempFile, write a string, read it back, and delete it.
- **9.10 Byte Streams vs Character Streams** ([`StreamBridge.java`](Topic_Practice/StreamBridge.java)): Convert UTF-8 bytes into characters explicitly using InputStreamReader(ByteArrayInputStream, UTF_8).
- **9.11 File Handling Using Java** ([`FileLinesDemo.java`](Topic_Practice/FileLinesDemo.java)): Use java.nio.file.Files.write and Files.readAllLines on a temporary file to process multiple lines.
- **9.12 Serialization and Deserialization** ([`ReadResolveDemo.java`](Topic_Practice/ReadResolveDemo.java)): Implement readResolve() on a Serializable Singleton so deserialization returns the exact same instance.
- **9.13 Try-with-Resources** ([`ReverseCloseOrder.java`](Topic_Practice/ReverseCloseOrder.java)): Open two AutoCloseable resources in one try header and verify reverse close order (second closes first).
- **9.14 Modern Java Features** ([`ModernCombo.java`](Topic_Practice/ModernCombo.java)): Use Java 15 text blocks, Java 16 record, and Java 21 pattern-matching switch together.

**Module 9 Bulk MCQs CSV:** [`Module_09_MCQs.csv`](Module_09_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [File Reader with Exception Handling](https://www.codechef.com/learn/course/advanced-java/AJPCBP/problems/MLRHZM03)** — Solution: [`Class_Lab_Practice/L01_FileReaderExceptionHandling.java`](Class_Lab_Practice/L01_FileReaderExceptionHandling.java)
- **Lab Q2. [Read Cities File](https://www.codechef.com/learn/course/java/JAVANEW31/problems/TWOLMM15)** — Solution: [`Class_Lab_Practice/L02_ReadCitiesFile.java`](Class_Lab_Practice/L02_ReadCitiesFile.java)
- **Lab Q3. [Save User Details](https://www.codechef.com/learn/course/java/JAVANEW31/problems/TWOLMM23)** — Solution: [`Class_Lab_Practice/L03_SaveUserDetailsFile.java`](Class_Lab_Practice/L03_SaveUserDetailsFile.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [Hello World in Java](https://www.codechef.com/learn/course/java/JAVANEW01/problems/JAVAPROB03B)** — Solution: [`Home_Practice/Q01_HelloWorldInJava.java`](Home_Practice/Q01_HelloWorldInJava.java)
- **Q2. [Enormous Input Test](https://www.codechef.com/problems/INTEST)** — Solution: [`Home_Practice/Q02_EnormousInputTest.java`](Home_Practice/Q02_EnormousInputTest.java)
- **Q3. [Chef and Digits of Large Numbers](https://www.codechef.com/problems/CDIGLNUM)** — Solution: [`Home_Practice/Q03_ChefAndDigitsOfLargeNumbers.java`](Home_Practice/Q03_ChefAndDigitsOfLargeNumbers.java)
- **Q4. [Sum of Digits](https://www.codechef.com/problems/FLOW006)** — Solution: [`Home_Practice/Q04_SumOfDigits.java`](Home_Practice/Q04_SumOfDigits.java)
- **Q5. [First and Last Digit](https://www.codechef.com/problems/FLOW008)** — Solution: [`Home_Practice/Q05_HelpingChefFlow008.java`](Home_Practice/Q05_HelpingChefFlow008.java)
