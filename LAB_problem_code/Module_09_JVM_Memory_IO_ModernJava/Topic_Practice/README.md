# Module 9 — Topic-Wise Practice Code (9.1 – 9.14)

| Problem | Topic | File | Problem Statement |
|---|---|---|---|
| 9.1 | JVM Architecture | [JvmArchStats.java](JvmArchStats.java) | Print available CPU cores for the JVM execution engine alongside initial and max heap memory. |
| 9.2 | Class Loading, Linking and Initialization | [ClassInitOrder.java](ClassInitOrder.java) | Observe static field initialization order when loading a class for the first time. |
| 9.3 | Class Loader Delegation Model | [LoaderHierarchy.java](LoaderHierarchy.java) | Print the Bootstrap (null), Platform, and Application ClassLoaders using getClassLoader(). |
| 9.4 | JVM Memory Areas | [MemAreasDemo.java](MemAreasDemo.java) | Use ManagementFactory to inspect current Heap vs Non-Heap (Metaspace) memory usage in KB. |
| 9.5 | Garbage Collection Algorithms and Collectors | [GcStatsDemo.java](GcStatsDemo.java) | Query ManagementFactory.getGarbageCollectorMXBeans() to print the active GC collectors and counts. |
| 9.6 | G1 Garbage Collector Overview | [G1Check.java](G1Check.java) | Print whether G1 GC is active in the current JVM via GarbageCollectorMXBean names. |
| 9.7 | Memory Leaks and OutOfMemoryError | [ErrorDiag.java](ErrorDiag.java) | Demonstrate catching StackOverflowError cleanly in a diagnostic test while avoiding unbounded Heap leaks. |
| 9.8 | Just-In-Time (JIT) Compilation | [JitWarmup.java](JitWarmup.java) | Run a warm-up loop followed by a timed loop to show hot-method JIT execution speed. |
| 9.9 | Java I/O and NIO Fundamentals | [NioQuick.java](NioQuick.java) | Create a temp file via NIO.2 Files.createTempFile, write a string, read it back, and delete it. |
| 9.10 | Byte Streams vs Character Streams | [StreamBridge.java](StreamBridge.java) | Convert UTF-8 bytes into characters explicitly using InputStreamReader(ByteArrayInputStream, UTF_8). |
| 9.11 | File Handling Using Java | [FileLinesDemo.java](FileLinesDemo.java) | Use java.nio.file.Files.write and Files.readAllLines on a temporary file to process multiple lines. |
| 9.12 | Serialization and Deserialization | [ReadResolveDemo.java](ReadResolveDemo.java) | Implement readResolve() on a Serializable Singleton so deserialization returns the exact same instance. |
| 9.13 | Try-with-Resources | [ReverseCloseOrder.java](ReverseCloseOrder.java) | Open two AutoCloseable resources in one try header and verify reverse close order (second closes first). |
| 9.14 | Modern Java Features | [ModernCombo.java](ModernCombo.java) | Use Java 15 text blocks, Java 16 record, and Java 21 pattern-matching switch together. |
