# OOPS Java Winter — Lab & Topic-Wise Practice Code (`LAB_problem_code`)

This directory contains **30 in-class lab problem statements** (3 per module), **149 topic-wise mini practice Java programs** (inside each module's `Topic_Practice/` subfolder), and **per-module CodeChef bulk-format MCQ CSVs** (`Module_XX_MCQs.csv`) across Modules 1–10 targeting JDK 21+ (verified on OpenJDK 23).

- Combined CodeChef Bulk Import CSV (all 50 MCQs): [`../MCQs_CodeChef_Bulk_Import_Ready.csv`](../MCQs_CodeChef_Bulk_Import_Ready.csv)
- Combined CSV with `module_number` column: [`../MCQs_CodeChef_Bulk_All_Modules.csv`](../MCQs_CodeChef_Bulk_All_Modules.csv)

## How to Run Any Lab Program

```bash
cd LAB_problem_code/Module_01_Java_Fundamentals
java Lab01_ElectricityBillCalculator.java
```
Or compile explicitly with `javac`:
```bash
javac -d out Lab01_ElectricityBillCalculator.java
java -cp out Lab01_ElectricityBillCalculator
```

---

## Module-by-Module Index (30 Labs)

### Module 1: Java Fundamentals and OOP Foundations
- Folder: `Module_01_Java_Fundamentals/` ([Problem Statements](Module_01_Java_Fundamentals/PROBLEM_STATEMENTS.md))
  1. `Lab01_ElectricityBillCalculator.java` — Smart Electricity Bill & Type-Casting Calculator (primitives, widening/narrowing, overflow, `switch` expressions, loops, ternary, increments)
  2. `Lab02_JaggedMatrixGradebook.java` — Jagged Matrix Gradebook Analyzer (2D jagged arrays, `Arrays.copyOf`/`sort`, labelled `break`, pass-by-value)
  3. `Lab03_EmployeeRegistry.java` — Employee Registry with Constructor Overloading & Object Lifecycle (`static` block, `this()`, `varargs`, access modifiers, GC eligibility)

### Module 2: Four Pillars of OOP and Advanced Inheritance
- Folder: `Module_02_Four_Pillars_of_OOP/` ([Problem Statements](Module_02_Four_Pillars_of_OOP/PROBLEM_STATEMENTS.md))
  1. `Lab01_EncapsulatedBankAndImmutableReceipt.java` — Encapsulated Bank Account & Immutable Transaction Receipt (data hiding, validation, defensive copying, `with*` methods)
  2. `Lab02_PolymorphicHierarchyAndCovariant.java` — Polymorphic Shape Hierarchy, Method Hiding & Covariant Return Types (constructor chaining, `super`, dynamic dispatch, `instanceof` downcasting)
  3. `Lab03_AbstractionAndComposition.java` — Hybrid Payment & Smart Fleet System (abstract classes, default/static/private interface methods, diamond conflict resolution, Composition vs Aggregation)

### Module 3: Strings, Wrapper Classes and Java Object Internals
- Folder: `Module_03_Strings_Wrappers_Internals/` ([Problem Statements](Module_03_Strings_Wrappers_Internals/PROBLEM_STATEMENTS.md))
  1. `Lab01_StringPoolAndBuilder.java` — String Constant Pool, Immutability & Log Formatter (`==` vs `equals`, constant folding, `intern()`, null-safe checks, `StringBuilder` benchmark)
  2. `Lab02_WrappersAndDeepCopy.java` — Wrapper Caching, Autoboxing Pitfalls & Deep-Copy Course Catalog (`Integer` cache `-128..127`, `List.remove(Integer)`, shallow `clone()` vs deep copy constructor, `unmodifiableList`)
  3. `Lab03_EqualsHashCodeAndReferences.java` — `equals()`/`hashCode()` Contract, `WeakReference` Cache & `AutoCloseable` (hash contract bug, mutable key leak, `WeakReference`/`SoftReference`, `try-with-resources`)

### Module 4: Exception Handling and Java Collections Framework
- Folder: `Module_04_Exceptions_and_Collections/` ([Problem Statements](Module_04_Exceptions_and_Collections/PROBLEM_STATEMENTS.md))
  1. `Lab01_CustomExceptionsAndTryWithResources.java` — Banking Exception Hierarchy & Try-with-Resources Audit Logger (checked/unchecked custom exceptions, exception chaining, multi-catch, `getSuppressed()`)
  2. `Lab02_CollectionsSuiteAndComparators.java` — University Course & Task Scheduler (`LinkedHashSet`, `TreeSet`, `PriorityQueue`, `ArrayDeque`, `Comparable` + chained `Comparator`, `Iterator.remove()`)
  3. `Lab03_MapsAndHashCollisions.java` — Word Analytics, LRU Cache & HashMap Collision Explorer (`TreeMap.merge`, `LinkedHashMap` access-order LRU, intentional hash collisions, `CopyOnWriteArrayList` vs fail-fast)

### Module 5: Generics, Java 8+ Features and Functional Programming
- Folder: `Module_05_Generics_Streams_ModernJava/` ([Problem Statements](Module_05_Generics_Streams_ModernJava/PROBLEM_STATEMENTS.md))
  1. `Lab01_GenericsAndWildcardsPECS.java` — Generic Data Utilities with Bounded Type Parameters & Wildcards (`Pair<K,V>`, `StatsBox<T extends Number>`, PECS `extends`/`super`, type erasure)
  2. `Lab02_FunctionalInterfacesAndStreams.java` — Functional Interfaces, Lambdas & Stream Analytics Engine (`@FunctionalInterface`, `Predicate`/`Function` composition, `groupingBy`, `partitioningBy`, `flatMap`, `Optional`, lazy short-circuiting)
  3. `Lab03_ModernJavaAndDateTimeAPI.java` — Modern Java Records, Sealed Hierarchies, Pattern Matching & `java.time` (`record` compact validation, `sealed interface`, guarded `switch`, `Period`, `Duration`, `ZonedDateTime`, text blocks)

### Module 6: Multithreading and Concurrency in Java
- Folder: `Module_06_Multithreading_and_Concurrency/` ([Problem Statements](Module_06_Multithreading_and_Concurrency/PROBLEM_STATEMENTS.md))
  1. `Lab01_ThreadsSyncAndProducerConsumer.java` — Thread Lifecycle, Race Condition Fixes & Producer-Consumer (`Thread.State`, `synchronized`, `AtomicInteger`, `volatile`, `wait`/`notifyAll`, `BlockingQueue`)
  2. `Lab02_DeadlockPreventionAndReentrantLock.java` — Deadlock Prevention & `ReentrantLock` Bank Transfer Engine (global lock ordering, `tryLock(timeout)`, `ConcurrentHashMap.merge`)
  3. `Lab03_ExecutorsCompletableFutureAndVirtualThreads.java` — `ExecutorService`, `CompletableFuture` Pipeline & Java 21 Virtual Threads (`Callable`/`Future.invokeAll`, `thenCombine`/`exceptionally`, `newVirtualThreadPerTaskExecutor`)

### Module 7: SOLID Principles, Clean Code and Object-Oriented Design
- Folder: `Module_07_SOLID_CleanCode_LLD/` ([Problem Statements](Module_07_SOLID_CleanCode_LLD/PROBLEM_STATEMENTS.md))
  1. `Lab01_SolidRefactoringOrderSystem.java` — Refactoring a God Class to SOLID (SRP, OCP `DiscountPolicy`, DIP abstractions, Constructor DI)
  2. `Lab02_LspIspAndComposition.java` — Fixing LSP & ISP Violations and Applying Composition Over Inheritance (segregated printer interfaces, LSP `Shape`, runtime swappable `DeliveryDrone`)
  3. `Lab03_ParkingLotLLDAndUnitTests.java` — Mini LLD Parking Lot & Arrange-Act-Assert Unit Test Suite (clean LLD entities, `FeeStrategy`, automated unit tests)

### Module 8: Design Patterns and Advanced OOP Concepts
- Folder: `Module_08_Design_Patterns_Advanced_OOP/` ([Problem Statements](Module_08_Design_Patterns_Advanced_OOP/PROBLEM_STATEMENTS.md))
  1. `Lab01_CreationalPatternsSuite.java` — Creational Patterns Suite (Bill Pugh & Enum Singletons, Factory Method, Abstract Factory, Builder)
  2. `Lab02_StructuralPatternsSuite.java` — Structural Patterns Suite (Adapter, Decorator, Proxy, Facade, Composite)
  3. `Lab03_BehavioralPatternsAndReflection.java` — Behavioral Patterns & Reflection/Annotations/Enums (Command undo, State + Observer, Template Method, polymorphic Enum, `@Audited` reflection)

### Module 9: JVM Internals, Memory Management, Java I/O and Modern Java
- Folder: `Module_09_JVM_Memory_IO_ModernJava/` ([Problem Statements](Module_09_JVM_Memory_IO_ModernJava/PROBLEM_STATEMENTS.md))
  1. `Lab01_ClassLoadingAndMemoryInspector.java` — Class Loading Order, Delegation Hierarchy & JVM Memory Inspector (lazy init trace, Bootstrap/Platform/App classloaders, Heap & GC MXBeans, stack depth)
  2. `Lab02_JavaIOAndNIO2Pipeline.java` — Java I/O Byte/Character Streams & NIO.2 File Pipeline (`BufferedInputStream`/`BufferedOutputStream`, `UTF-8` `BufferedReader`, `Files.lines`/`Files.walk`, `try-with-resources`)
  3. `Lab03_SerializationAndModernPatternMatching.java` — Custom Serialization & Java 21 Pattern Matching (`transient`, `writeObject`/`readObject`, `readResolve()`, `ObjectInputFilter`, record patterns)

### Module 10: Advanced Java Coding, LLD and Placement Assessment
- Folder: `Module_10_Placement_Assessment_LLD/` ([Problem Statements](Module_10_Placement_Assessment_LLD/PROBLEM_STATEMENTS.md))
  1. `Lab01_PlacementCollectionsProblems.java` — Placement Collections & Algorithmic Coding Suite (Two Sum, Group Anagrams, Top-K Frequent, First Unique Char, Access-Order LRU Cache)
  2. `Lab02_StringsComparisonAndConcurrency.java` — Placement String Manipulation, Object Comparison & Multithreading Suite (Palindrome, Reverse Words, Anagram, Run-Length Compression, `Student` contract, Odd-Even Threads, Parallel Sum)
  3. `Lab03_VendingMachineLLD.java` — End-to-End Mini LLD: Vending Machine (`State` + `Strategy` + custom checked exceptions + thread-safe operations)

