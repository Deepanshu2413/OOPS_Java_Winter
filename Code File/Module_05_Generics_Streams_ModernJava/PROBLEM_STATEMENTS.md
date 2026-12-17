# Module 5: Generics, Java 8+ Features and Functional Programming — Lab Problem Statements

---

## Lab 1: Generic Data Utilities with Bounded Type Parameters & Wildcards (PECS)
**File:** `Lab01_GenericsAndWildcardsPECS.java`  
**Topics Covered:** Generic classes (`Box<T>`, `Pair<K,V>`), generic methods, bounded type parameters (`<T extends Comparable<T>>`, `<T extends Number>`), wildcards (`?`, `? extends T`, `? super T` — PECS), and type erasure runtime check.

### Problem Statement
Build a reusable, type-safe `GenericDataKit` library that handles arbitrary comparable elements and numeric collections without sacrificing subtype flexibility.

### Requirements
1. Implement a generic immutable `Pair<K, V>` class and a generic `StatsBox<T extends Number>` class with a `double average()` method.
2. Implement a generic method `<T extends Comparable<T>> Optional<T> findMax(List<T> items)` that returns `Optional.empty()` for an empty list.
3. Apply the **PECS** principle (Producer Extends, Consumer Super):
   - `double sumNumbers(List<? extends Number> producer)` — works on `List<Integer>`, `List<Double>`, etc.
   - `void addDefaultIntegers(List<? super Integer> consumer)` — works on `List<Integer>`, `List<Number>`, `List<Object>`.
   - `<T> void copyAll(List<? extends T> src, List<? super T> dest)` — copies elements from producer to consumer.
4. Demonstrate **type erasure** at runtime (`new ArrayList<String>().getClass() == new ArrayList<Integer>().getClass()`).

### Expected Output
Prints `Pair` values, `StatsBox` averages, `findMax` results on integers and strings, `sumNumbers` across `Integer`/`Double` lists, `copyAll` into `List<Number>`, and type-erasure equality check (`true`).

---

## Lab 2: Functional Interfaces, Lambdas & Stream Analytics Engine
**File:** `Lab02_FunctionalInterfacesAndStreams.java`  
**Topics Covered:** `@FunctionalInterface`, lambdas, method references, built-in functional interfaces (`Predicate`, `Function`, `Consumer`, `Supplier`) with composition (`and`, `negate`, `andThen`, `compose`), `Stream` pipeline (`filter`, `map`, `flatMap`, `sorted`, `distinct`, `reduce`, `collect`, `groupingBy`, `partitioningBy`, `joining`), lazy evaluation, `Optional`.

### Problem Statement
Create an HR & Skill Analytics Engine over a dataset of employees using functional composition and the Java Stream API.

### Requirements
1. Define a custom `@FunctionalInterface` `BonusRule` with a `default` helper method and implement it via a lambda.
2. Build composable `Predicate<Emp>` rules (`highEarner`, `inTech`, `highEarner.and(inTech)`) and `Function` pipelines (`andThen` vs `compose`).
3. Using the Stream API on `List<Emp>`:
   - Group employees by department (`Collectors.groupingBy`).
   - Compute average salary per department (`averagingDouble`).
   - Partition employees into `salary >= 70000` vs `< 70000` (`partitioningBy`).
   - Find the **second-highest distinct salary** returning `Optional<Double>`.
   - Flatten all employee skill lists into a sorted, deduplicated comma-separated string using `flatMap`, `distinct`, `sorted`, and `Collectors.joining(", ")`.
4. Demonstrate **lazy evaluation & short-circuiting** using `peek`, `filter`, `map`, and `findFirst()`, showing elements stop processing right after the first match.

### Expected Output
Prints functional composition outputs, department groupings, averages, second-highest salary, distinct skills summary, and the exact trace of lazy short-circuiting.

---

## Lab 3: Modern Java Records, Sealed Hierarchies, Pattern Matching & `java.time`
**File:** `Lab03_ModernJavaAndDateTimeAPI.java`  
**Topics Covered:** `record` with compact constructors, `sealed interface` + `permits`, Java 21 pattern-matching `switch` with `when` guards, text blocks (`"""`), `var`, `java.time` (`LocalDate`, `LocalTime`, `ZonedDateTime`, `Period`, `Duration`, `DateTimeFormatter`).

### Problem Statement
Build a SaaS Subscription Event Processor using Java 17/21 language features and the immutable `java.time` API.

### Requirements
1. Define a `sealed interface SubscriptionEvent permits TrialStarted, PlanUpgraded, Cancelled`.
2. Implement the permitted types as `record`s with **compact constructors** validating non-blank customer IDs and non-negative prices.
3. Process each `SubscriptionEvent` using an **exhaustive pattern-matching `switch`** (Java 21) with record deconstruction and `when` guards (e.g. flagging high-value upgrades `when newPrice >= 5000`).
4. Use `java.time` to:
   - Compute remaining trial period (`Period.between`) and days (`ChronoUnit.DAYS.between`).
   - Calculate support SLA window (`Duration.between(LocalTime.of(9, 0), LocalTime.of(17, 30))`).
   - Convert an event timestamp from `Asia/Kolkata` to `UTC` (`ZonedDateTime.withZoneSameInstant`) and format it with `DateTimeFormatter`.
5. Render a multi-line invoice summary using a **text block** (`"""`).

### Expected Output
Displays exhaustive switch event logs, validation error on invalid record construction, time/timezone calculations, and the formatted text-block summary.


---

---

## Topic-Wise Mini Practice Problems (5.1 – 5.18)

- **5.1 Introduction to Generics** ([`SafeGenerics.java`](Topic_Practice/SafeGenerics.java)): Replace an unsafe raw List with a type-safe List<String> to catch invalid element types at compile time.
- **5.2 Generic Classes and Methods** ([`GenMethodDemo.java`](Topic_Practice/GenMethodDemo.java)): Write a generic Box<T> class and a generic static method <T> T getLast(List<T> list).
- **5.3 Bounded Type Parameters** ([`BoundedMax.java`](Topic_Practice/BoundedMax.java)): Write a bounded generic method <T extends Number & Comparable<T>> T maxOfTwo(T a, T b).
- **5.4 Wildcards: ?, extends and super** ([`WildcardSum.java`](Topic_Practice/WildcardSum.java)): Write a method double sum(List<? extends Number> nums) and test it with both List<Integer> and List<Double>.
- **5.5 Type Erasure** ([`ErasureCheck.java`](Topic_Practice/ErasureCheck.java)): Verify at runtime that List<String> and List<Double> share the exact same erased Class object.
- **5.6 Functional Interfaces** ([`FuncIfDemo.java`](Topic_Practice/FuncIfDemo.java)): Define @FunctionalInterface Transformer<T> with T apply(T input) and implement it with a lambda that trims and uppercases strings.
- **5.7 Lambda Expressions** ([`LambdaSort.java`](Topic_Practice/LambdaSort.java)): Sort a list of names by length ascending using a concise lambda Comparator.
- **5.8 Method References** ([`MethodRefDemo.java`](Topic_Practice/MethodRefDemo.java)): Convert a List<String> of numbers into List<Integer> using Integer::parseInt and print each via System.out::println.
- **5.9 Built-in Functional Interfaces** ([`BuiltinFuncDemo.java`](Topic_Practice/BuiltinFuncDemo.java)): Combine Predicate<Integer> isEven and >10 with .and() and test on 12 and 7.
- **5.10 Stream API** ([`StreamPipeline.java`](Topic_Practice/StreamPipeline.java)): Filter numbers > 5 from [2, 8, 5, 10, 8], remove duplicates, square them, and collect to a sorted List.
- **5.11 Intermediate vs Terminal Operations** ([`TermOpDemo.java`](Topic_Practice/TermOpDemo.java)): Demonstrate reduce() (terminal) computing the product of [2, 3, 4] after a filter() intermediate step.
- **5.12 Lazy Evaluation** ([`LazyDemo.java`](Topic_Practice/LazyDemo.java)): Show with peek() that findFirst() stops evaluating stream elements right after the first even number is found.
- **5.13 Collectors and Grouping** ([`GroupingDemo.java`](Topic_Practice/GroupingDemo.java)): Group a list of words by their length using Collectors.groupingBy(String::length).
- **5.14 Optional Class** ([`OptionalDemo.java`](Topic_Practice/OptionalDemo.java)): Write findUser(int id) returning Optional<String> and safely handle absence with map() and orElse().
- **5.15 Parallel Streams and Their Limitations** ([`ParallelCount.java`](Topic_Practice/ParallelCount.java)): Count multiples of 7 in 1..1_000_000 using IntStream.rangeClosed(...).parallel() without shared mutable state.
- **5.16 Java Date and Time API Fundamentals** ([`DateTimeDemo.java`](Topic_Practice/DateTimeDemo.java)): Compute the number of days between 2026-12-12 and 2027-01-01 using LocalDate and ChronoUnit.DAYS.
- **5.17 Records and Modern Java Language Features** ([`RecordDemo.java`](Topic_Practice/RecordDemo.java)): Define a record Coordinates(double lat, double lon) with a compact constructor validating latitude in [-90, 90].
- **5.18 Overview of Java 17, Java 21 and Java 25** ([`ModernSwitchDemo.java`](Topic_Practice/ModernSwitchDemo.java)): Use Java 17 sealed interfaces + Java 21 pattern-matching switch with a guard to compute shape areas.

**Module 5 Bulk MCQs CSV:** [`Module_05_MCQs.csv`](Module_05_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [Generic Maximum Finder](https://www.codechef.com/practice/course/advanced-java/JAVAFEATURE/problems/GENERICS01)** — Solution: [`Class_Lab_Practice/L01_GenericMaximumFinder.java`](Class_Lab_Practice/L01_GenericMaximumFinder.java)
- **Lab Q2. [Discount Engine](https://www.codechef.com/practice/course/advanced-java/JAVAFEATURE/problems/DISCOUNTENG)** — Solution: [`Class_Lab_Practice/L02_DiscountEngine.java`](Class_Lab_Practice/L02_DiscountEngine.java)
- **Lab Q3. [Distinct Even Squares](https://www.codechef.com/practice/course/advanced-java/JAVAFEATURE/problems/DISTINCTEVEN)** — Solution: [`Class_Lab_Practice/L03_DistinctEvenSquares.java`](Class_Lab_Practice/L03_DistinctEvenSquares.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [K-th Maximum](https://www.codechef.com/problems/KMAX2)** — Solution: [`Home_Practice/Q01_KthMaximum.java`](Home_Practice/Q01_KthMaximum.java)
- **Q2. [Student Details with Static Members](https://www.codechef.com/learn/course/oops-java/BZGBSV/problems/CDNFAR03)** — Solution: [`Home_Practice/Q02_StudentDetailsStaticMembers.java`](Home_Practice/Q02_StudentDetailsStaticMembers.java)
- **Q3. [Smart City Energy Grid Optimization Using OOP](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND04)** — Solution: [`Home_Practice/Q03_SmartCityEnergyGridOOP.java`](Home_Practice/Q03_SmartCityEnergyGridOOP.java)
- **Q4. [Employee Salary Management System](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND06)** — Solution: [`Home_Practice/Q04_EmployeeSalaryManagement.java`](Home_Practice/Q04_EmployeeSalaryManagement.java)
- **Q5. [Large Small Sum](https://www.codechef.com/practice/course/advanced-java/JAVASORTING/problems/DPNMAO08)** — Solution: [`Home_Practice/Q05_LargeSmallSum.java`](Home_Practice/Q05_LargeSmallSum.java)
