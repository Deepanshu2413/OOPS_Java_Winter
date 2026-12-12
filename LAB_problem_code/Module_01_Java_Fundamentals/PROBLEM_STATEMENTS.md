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

