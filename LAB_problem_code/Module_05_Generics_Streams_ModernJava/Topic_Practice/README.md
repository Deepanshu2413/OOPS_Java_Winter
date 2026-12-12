# Module 5 — Topic-Wise Practice Code (5.1 – 5.18)

| Problem | Topic | File | Problem Statement |
|---|---|---|---|
| 5.1 | Introduction to Generics | [SafeGenerics.java](SafeGenerics.java) | Replace an unsafe raw List with a type-safe List<String> to catch invalid element types at compile time. |
| 5.2 | Generic Classes and Methods | [GenMethodDemo.java](GenMethodDemo.java) | Write a generic Box<T> class and a generic static method <T> T getLast(List<T> list). |
| 5.3 | Bounded Type Parameters | [BoundedMax.java](BoundedMax.java) | Write a bounded generic method <T extends Number & Comparable<T>> T maxOfTwo(T a, T b). |
| 5.4 | Wildcards: ?, extends and super | [WildcardSum.java](WildcardSum.java) | Write a method double sum(List<? extends Number> nums) and test it with both List<Integer> and List<Double>. |
| 5.5 | Type Erasure | [ErasureCheck.java](ErasureCheck.java) | Verify at runtime that List<String> and List<Double> share the exact same erased Class object. |
| 5.6 | Functional Interfaces | [FuncIfDemo.java](FuncIfDemo.java) | Define @FunctionalInterface Transformer<T> with T apply(T input) and implement it with a lambda that trims and uppercases strings. |
| 5.7 | Lambda Expressions | [LambdaSort.java](LambdaSort.java) | Sort a list of names by length ascending using a concise lambda Comparator. |
| 5.8 | Method References | [MethodRefDemo.java](MethodRefDemo.java) | Convert a List<String> of numbers into List<Integer> using Integer::parseInt and print each via System.out::println. |
| 5.9 | Built-in Functional Interfaces | [BuiltinFuncDemo.java](BuiltinFuncDemo.java) | Combine Predicate<Integer> isEven and >10 with .and() and test on 12 and 7. |
| 5.10 | Stream API | [StreamPipeline.java](StreamPipeline.java) | Filter numbers > 5 from [2, 8, 5, 10, 8], remove duplicates, square them, and collect to a sorted List. |
| 5.11 | Intermediate vs Terminal Operations | [TermOpDemo.java](TermOpDemo.java) | Demonstrate reduce() (terminal) computing the product of [2, 3, 4] after a filter() intermediate step. |
| 5.12 | Lazy Evaluation | [LazyDemo.java](LazyDemo.java) | Show with peek() that findFirst() stops evaluating stream elements right after the first even number is found. |
| 5.13 | Collectors and Grouping | [GroupingDemo.java](GroupingDemo.java) | Group a list of words by their length using Collectors.groupingBy(String::length). |
| 5.14 | Optional Class | [OptionalDemo.java](OptionalDemo.java) | Write findUser(int id) returning Optional<String> and safely handle absence with map() and orElse(). |
| 5.15 | Parallel Streams and Their Limitations | [ParallelCount.java](ParallelCount.java) | Count multiples of 7 in 1..1_000_000 using IntStream.rangeClosed(...).parallel() without shared mutable state. |
| 5.16 | Java Date and Time API Fundamentals | [DateTimeDemo.java](DateTimeDemo.java) | Compute the number of days between 2026-12-12 and 2027-01-01 using LocalDate and ChronoUnit.DAYS. |
| 5.17 | Records and Modern Java Language Features | [RecordDemo.java](RecordDemo.java) | Define a record Coordinates(double lat, double lon) with a compact constructor validating latitude in [-90, 90]. |
| 5.18 | Overview of Java 17, Java 21 and Java 25 | [ModernSwitchDemo.java](ModernSwitchDemo.java) | Use Java 17 sealed interfaces + Java 21 pattern-matching switch with a guard to compute shape areas. |
