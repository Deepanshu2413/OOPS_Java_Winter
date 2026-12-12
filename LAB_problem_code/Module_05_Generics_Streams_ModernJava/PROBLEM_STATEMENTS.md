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

