# Module 1: Java Fundamentals and OOP Foundations — Lab Problem Statements

---

## Lab 1: Smart Electricity Bill & Type-Casting Calculator
**File:** `Lab01_ElectricityBillCalculator.java`  
**Topics Covered:** Primitive data types, arithmetic/unary/ternary operators, implicit widening & explicit narrowing type casting, overflow handling, `if-else`, `switch` expressions, `for`/`while` loops.

### Problem Statement
Design a console-based utility billing calculator for a smart grid that processes multiple electricity meters across three tariff categories: `DOMESTIC`, `COMMERCIAL`, and `INDUSTRIAL`.

### Requirements
1. Read/process an array of meter records containing consumer name, category code (`"DOM"`, `"COM"`, `"IND"`), and units consumed (`int`).
2. Use a Java `switch` expression to map each category code to a base rate per unit (`double`):
   - `DOM` -> `4.50`
   - `COM` -> `7.25`
   - `IND` -> `9.00`
   - Any other code -> `5.00` (default)
3. Apply progressive slab multipliers using `if-else` statements:
   - `0–100` units: `1.0x`
   - `101–300` units: `1.15x`
   - `> 300` units: `1.30x`
4. Demonstrate **widening** (`int` units -> `double` computation) and **narrowing** (`double` total -> `int` rounded whole-rupee surcharge via `(int)` cast).
5. Include a `byte` safety check method that demonstrates what happens when an `int` value (`130`) is narrowed to `byte` (overflow to `-126`) vs clamped safely into `[-128, 127]`.
6. Demonstrate pre-increment (`++i`) vs post-increment (`i++`) in a billing sequence counter and use the ternary operator (`?:`) to tag bills above `2000` as `"HIGH"` or `"NORMAL"`.

### Expected Output
Prints each consumer's itemized bill (category, units, exact double bill, narrowed integer payable amount, usage tag) along with a demonstration of narrowing overflow clamping.

---

## Lab 2: Jagged Matrix Gradebook Analyzer
**File:** `Lab02_JaggedMatrixGradebook.java`  
**Topics Covered:** 1D & 2D jagged arrays, `java.util.Arrays` (`sort`, `copyOf`, `toString`), enhanced `for` loop, labelled `break`, pass-by-value semantics for primitives and array references.

### Problem Statement
A university department allows students to enroll in a different number of elective subjects each semester. Build a Gradebook Analyzer using a **jagged 2D array** where each row stores a student's marks across their enrolled subjects.

### Requirements
1. Initialize a jagged `int[][]` array with at least 4 students having varying subject counts (e.g., 3, 5, 2, 4 subjects).
2. Compute and print each student's total, average (`double`), and highest mark using loops (including enhanced `for`).
3. Sort a **defensive copy** of a student's marks using `Arrays.copyOf()` and `Arrays.sort()` so that the original subject order in the jagged matrix remains unmodified. Print both original and sorted arrays with `Arrays.toString()`.
4. Use a **labelled `break`** (`search:`) to find and report the `(studentIndex, subjectIndex)` of the first failing score (`< 40`) in the matrix.
5. Demonstrate Java's **pass-by-value** behavior with two helper methods:
   - `tryModifyPrimitive(int score)` (caller primitive stays unchanged)
   - `applyGraceMark(int[] row, int index, int bonus)` (caller array element mutates because reference copy points to the same heap array).

### Expected Output
Displays per-student statistics, proves original array order is preserved after sorting a copy, prints the first failing score coordinates, and verifies pass-by-value behavior.

---

## Lab 3: Employee Registry with Constructor Overloading & Object Lifecycle
**File:** `Lab03_EmployeeRegistry.java`  
**Topics Covered:** Classes & objects, instance vs `static` vs local variables, `static` initialization blocks, `this` & `this()` constructor chaining, constructor overloading, `varargs`, access modifiers (`private`/`public`), object lifecycle & GC eligibility.

### Problem Statement
Build an `Employee` management registry for a software firm that tracks unique employee IDs automatically, supports flexible onboarding via overloaded constructors, and computes total compensation using variable-argument bonuses.

### Requirements
1. Create an `Employee` class with `private` instance fields (`empId`, `name`, `department`, `baseSalary`) and a `private static int count` plus a `private static String companyPrefix`.
2. Use a **`static` block** to initialize `companyPrefix = "TECH"` once when the class loads.
3. Provide **3 overloaded constructors** chained using `this(...)`:
   - `Employee()` -> defaults to `"Unassigned"`, `"General"`, `30000.0`
   - `Employee(String name)` -> defaults department to `"Engineering"`, salary `50000.0`
   - `Employee(String name, String department, double baseSalary)` -> assigns auto-incremented `empId` and validates non-negative salary.
4. Implement a **varargs** method `double calculateTotalPay(double... bonuses)` that sums `baseSalary` plus any number of bonus amounts.
5. Expose getters and a formatted `displayInfo()` method, plus a `static int getTotalEmployees()` method.
6. In `main`, demonstrate object creation, pass-by-value reference reassignment vs state mutation, and explicitly make a temporary object unreachable (`temp = null;`) while calling `System.gc()` (noting that GC execution is JVM-managed).

### Expected Output
Prints static initialization trace, details of employees created via all 3 constructors, total pay with varying varargs bonuses, total employee count, and pass-by-value/GC lifecycle output.


---

---

## Topic-Wise Mini Practice Problems (1.1 – 1.16)

- **1.1 Introduction to Java and Its Features** ([`IntroDemo.java`](Topic_Practice/IntroDemo.java)): Write a Java program that prints your name, course title, and Java's WORA motto on separate lines without using pointers.
- **1.2 Java Architecture: JDK, JRE and JVM** ([`JvmInfo.java`](Topic_Practice/JvmInfo.java)): Write a program that queries System properties to print the running JVM vendor, Java runtime version, and OS architecture.
- **1.3 Java Compilation and Execution Process** ([`Greeting.java`](Topic_Practice/Greeting.java)): Create a class Greeting that accepts command-line arguments (args) and prints a greeting or a fallback message if none are passed.
- **1.4 Bytecode and Platform Independence** ([`BytecodeSample.java`](Topic_Practice/BytecodeSample.java)): Write a small class with an add(int a, int b) method so its bytecode instructions (iload, iadd, ireturn) can be inspected with javap -c.
- **1.5 Primitive and Non-Primitive Data Types** ([`DataTypesDemo.java`](Topic_Practice/DataTypesDemo.java)): Declare variables for a student's age (byte), roll number (int), GPA (double), grade (char), pass status (boolean), and name (String), then print them.
- **1.6 Variables, Operators and Type Casting** ([`OperatorsCasting.java`](Topic_Practice/OperatorsCasting.java)): Given two integers a = 15 and b = 4, compute integer division, exact double division (widening), and narrow 99.85 to an int, plus show byte overflow of 130.
- **1.7 Control Statements and Loops** ([`ControlAndLoops.java`](Topic_Practice/ControlAndLoops.java)): Write a program using a switch expression to return the day type (Weekday/Weekend) and a for loop to print the sum of even numbers from 1 to 20.
- **1.8 Arrays and Multidimensional Arrays** ([`JaggedArraysDemo.java`](Topic_Practice/JaggedArraysDemo.java)): Create a 2D jagged array representing 2 batches with 3 and 2 scores respectively, sort a copy of batch 1, and print both.
- **1.9 Classes and Objects** ([`BookMain.java`](Topic_Practice/BookMain.java)): Define a Book class with title and pages fields and a display() method, then instantiate two Book objects in main.
- **1.10 Instance, Static and Local Variables** ([`TicketCounter.java`](Topic_Practice/TicketCounter.java)): Create a TicketCounter class with a static totalSold counter shared across objects and an instance ticketId, using a local variable for discount.
- **1.11 Methods, Parameters and Return Types** ([`MethodVarargs.java`](Topic_Practice/MethodVarargs.java)): Write an overloaded average method: one taking two ints and another taking varargs (double... vals) returning their mean.
- **1.12 Constructors and Constructor Overloading** ([`Laptop.java`](Topic_Practice/Laptop.java)): Build a Laptop class with 3 overloaded constructors (default, brand-only, brand+ramGB) chained using this(...).
- **1.13 this and static Keywords** ([`FluentDemo.java`](Topic_Practice/FluentDemo.java)): Create a fluent UserBuilder using 'return this;' for method chaining and a static block to print startup configuration.
- **1.14 Access Modifiers** ([`PinLocker.java`](Topic_Practice/PinLocker.java)): Create a PinLocker class with a private pin field and public methods verifyPin(int) and changePin(int oldPin, int newPin).
- **1.15 Packages and Imports** ([`ImportsDemo.java`](Topic_Practice/ImportsDemo.java)): Demonstrate using explicit class import (java.time.LocalDate) and static import (java.lang.Math.*) to compute a circle area and today's date.
- **1.16 Object Creation and Object Lifecycle** ([`LifecycleDemo.java`](Topic_Practice/LifecycleDemo.java)): Create an object inside a helper method and another via Class.forName reflection, then make a reference null so it becomes eligible for GC.

**Module 1 Bulk MCQs CSV:** [`Module_01_MCQs.csv`](Module_01_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [Total Expenses](https://www.codechef.com/problems/FLOW009)** — Solution: [`Class_Lab_Practice/L01_TotalExpenses.java`](Class_Lab_Practice/L01_TotalExpenses.java)
- **Lab Q2. [Trace of Matrix](https://www.codechef.com/practice/course/1-star-difficulty-problems/DIFF1200/problems/TRACE)** — Solution: [`Class_Lab_Practice/L02_TraceOfMatrix.java`](Class_Lab_Practice/L02_TraceOfMatrix.java)
- **Lab Q3. [Rectangle with Overloaded Constructors](https://www.codechef.com/learn/course/oops-java/FRDUDO/problems/GBQKIC15)** — Solution: [`Class_Lab_Practice/L03_RectangleConstructors.java`](Class_Lab_Practice/L03_RectangleConstructors.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [Add Two Numbers](https://www.codechef.com/problems/FLOW001)** — Solution: [`Home_Practice/Q01_AddTwoNumbers.java`](Home_Practice/Q01_AddTwoNumbers.java)
- **Q2. [Find Remainder](https://www.codechef.com/problems/FLOW002)** — Solution: [`Home_Practice/Q02_FindRemainder.java`](Home_Practice/Q02_FindRemainder.java)
- **Q3. [Sum of Digits](https://www.codechef.com/problems/FLOW006)** — Solution: [`Home_Practice/Q03_SumOfDigits.java`](Home_Practice/Q03_SumOfDigits.java)
- **Q4. [Reverse The Number](https://www.codechef.com/problems/FLOW007)** — Solution: [`Home_Practice/Q04_ReverseTheNumber.java`](Home_Practice/Q04_ReverseTheNumber.java)
- **Q5. [First and Last Digit](https://www.codechef.com/problems/FLOW008)** — Solution: [`Home_Practice/Q05_HelpingChefFlow008.java`](Home_Practice/Q05_HelpingChefFlow008.java)
