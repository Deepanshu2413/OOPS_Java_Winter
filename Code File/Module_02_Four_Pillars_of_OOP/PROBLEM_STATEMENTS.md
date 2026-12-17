# Module 2: Four Pillars of OOP and Advanced Inheritance — Lab Problem Statements

---

## Lab 1: Encapsulated Bank Account & Immutable Transaction Receipt
**File:** `Lab01_EncapsulatedBankAndImmutableReceipt.java`  
**Topics Covered:** Encapsulation, data hiding, getter/setter validation, immutable class design (`final` class, `private final` fields, no setters, defensive copying for `java.util.Date` and arrays, `with*` wither method).

### Problem Statement
Build a secure banking module consisting of a mutable, strictly encapsulated `BankAccount` class and an **immutable** `TransactionReceipt` class.

### Requirements
1. **`BankAccount` (Encapsulation):**
   - Keep `accountNumber`, `holderName`, and `balance` as `private` fields.
   - Validate all state transitions in methods/setters: `deposit(double amt)` rejects `amt <= 0`, `withdraw(double amt)` rejects `amt <= 0` or `amt > balance` by throwing `IllegalArgumentException`.
   - `withdraw(...)` and `deposit(...)` return a `TransactionReceipt` object recording the operation.
2. **`TransactionReceipt` (Immutability):**
   - Declare the class `public final` with all fields `private final`: `transactionId`, `amount`, `timestamp` (`java.util.Date`), and `tags` (`String[]`).
   - Do not expose any setters.
   - Perform **defensive copying** in both the constructor (copy incoming `Date` and `String[]`) and getters (`return new Date(timestamp.getTime())`, `return tags.clone()`).
   - Provide a `withNoteTag(String extraTag)` method that returns a **new** `TransactionReceipt` instance without mutating the current one.
3. In `main`, attempt to mutate the `Date` and `String[]` passed into and retrieved from `TransactionReceipt` and prove the receipt remains unchanged.

### Expected Output
Prints deposit/withdrawal receipts, catches an invalid withdrawal attempt, and confirms that external mutations to `Date` and `String[]` do not alter the immutable receipt.

---

## Lab 2: Polymorphic Shape Hierarchy, Method Hiding & Covariant Return Types
**File:** `Lab02_PolymorphicHierarchyAndCovariant.java`  
**Topics Covered:** Multilevel inheritance, constructor execution order (`super()`), `super.field` / `super.method()`, method overriding vs `static` method hiding, dynamic method dispatch, upcasting/downcasting with `instanceof`, covariant return types, `final` keyword.

### Problem Statement
Implement a geometry and factory hierarchy demonstrating the subtle rules of Java inheritance, polymorphism, and binding.

### Requirements
1. Create a 3-level hierarchy: `GeometryEntity` (base class with `String label = "Entity"`, `final String id`, constructor print/trace) -> `TwoDShape` (adds `area()` and `static String category()`) -> `Circle` and `Rectangle` (override `area()`, declare shadowing `label` and hiding `static String category()`).
2. Demonstrate **constructor chaining** order (`GeometryEntity -> TwoDShape -> Circle`).
3. Create a `ShapeProducer` base class with `TwoDShape createDefault()` and a `CircleProducer` subclass overriding it with a **covariant return type** (`@Override Circle createDefault()`), calling it without any cast.
4. Upcast `Circle` and `Rectangle` into a `TwoDShape[]` array and demonstrate:
   - **Dynamic method dispatch** on `area()`
   - **Reference-type resolution** on field `label` and `static` method `category()`
   - Safe downcasting via `instanceof` vs catching `ClassCastException` on an invalid cast.

### Expected Output
Prints constructor trace, covariant factory usage, polymorphic `area()` calls vs static hiding/field shadowing outputs, and safe vs unsafe downcast behavior.

---

## Lab 3: Hybrid Payment & Smart Fleet System (Abstraction, Multiple Interfaces & Composition)
**File:** `Lab03_AbstractionAndComposition.java`  
**Topics Covered:** `abstract` classes vs `interface`s, Java 8 `default`/`static` interface methods, Java 9 `private` interface helpers, resolving diamond `default` method conflicts (`InterfaceA.super.method()`), Association, Aggregation, and Composition (`IS-A` vs `HAS-A`).

### Problem Statement
Model an enterprise ride-billing & fleet system combining abstract class inheritance (`IS-A`), multiple interface capabilities with default method conflict resolution, and `HAS-A` relationships (Composition vs Aggregation).

### Requirements
1. **Abstraction (`abstract class Payment`):**
   - Store `protected final double amount` initialized via an abstract-class constructor.
   - Define `abstract void process();` and a concrete `final void printReceipt()` template step.
   - Implement `UpiPayment` and `CardPayment` subclasses.
2. **Multiple Interfaces & Conflict Resolution:**
   - Define `Auditable` with `default String tag() { return formatTag("AUDIT"); }` (using a Java 9 `private` helper method) and `Refundable` with `default String tag() { return "REFUNDABLE"; }` plus `static String policyVersion()`.
   - Have `CardPayment` implement both `Auditable` and `Refundable`, and explicitly resolve the `tag()` diamond conflict using `Auditable.super.tag()`.
3. **Composition vs Aggregation:**
   - `Engine` is **composed** inside `Cab` (created and owned by `Cab`).
   - `Driver` objects exist independently and are **aggregated** into a `Fleet` via constructor injection (`List<Driver>`).

### Expected Output
Processes UPI and Card payments, prints resolved interface tags and static policy version, and demonstrates `Cab` driving via its composed `Engine` and `Fleet` reporting aggregated `Driver`s.


---

---

## Topic-Wise Mini Practice Problems (2.1 – 2.9)

- **2.1 Introduction to the Four Pillars of OOP** ([`PillarsDemo.java`](Topic_Practice/PillarsDemo.java)): Model a small Notification abstraction demonstrating Encapsulation (private message), Inheritance (Email extends Notification), and Polymorphism (send()).
- **2.2 Encapsulation** ([`Thermostat.java`](Topic_Practice/Thermostat.java)): Create a Thermostat class keeping temperatureCelsius private with a setter rejecting values below -50 or above 100.
- **2.3 Inheritance** ([`InheritanceChain.java`](Topic_Practice/InheritanceChain.java)): Create a Vehicle -> Car -> ElectricCar multilevel hierarchy where each constructor prints its class name via super() chaining.
- **2.4 Polymorphism** ([`PolyDemo.java`](Topic_Practice/PolyDemo.java)): Demonstrate compile-time polymorphism (overloaded area(side) and area(w, h)) and runtime polymorphism (Shape s = new Triangle()).
- **2.5 Abstraction** ([`AbstractionDemo.java`](Topic_Practice/AbstractionDemo.java)): Define an abstract class Appliance with abstract void turnOn() and concrete void status(), plus a Printable interface with a default method.
- **2.6 Association, Aggregation and Composition** ([`RelDemo.java`](Topic_Practice/RelDemo.java)): Model Composition (House owns Room created internally) vs Aggregation (Library accepts existing List<String> books).
- **2.7 IS-A and HAS-A Relationships** ([`IsAHasADemo.java`](Topic_Practice/IsAHasADemo.java)): Demonstrate preferring HAS-A (Printer holding a Formatter) over fragile inheritance, while using IS-A for LaserPrinter extends Printer.
- **2.8 Covariant Return Types** ([`CovariantDemo.java`](Topic_Practice/CovariantDemo.java)): Override a getInstance() method in DogFactory to return Dog instead of Animal without forcing the caller to cast.
- **2.9 The final Keyword** ([`FinalDemo.java`](Topic_Practice/FinalDemo.java)): Show a final class Constants, a final method rules(), and a final List reference whose elements can still be added.

**Module 2 Bulk MCQs CSV:** [`Module_02_MCQs.csv`](Module_02_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [Lab - Bank Account Management System](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND05)** — Solution: [`Class_Lab_Practice/L01_BankAccountManagementSystem.java`](Class_Lab_Practice/L01_BankAccountManagementSystem.java)
- **Lab Q2. [Worked Example - Employee and Manager Salary](https://www.codechef.com/learn/course/oops-java/BBSNBZ/problems/ZVKUSK18)** — Solution: [`Class_Lab_Practice/L02_EmployeeAndManagerSalary.java`](Class_Lab_Practice/L02_EmployeeAndManagerSalary.java)
- **Lab Q3. [Expedition Fleet Management](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND03)** — Solution: [`Class_Lab_Practice/L03_ExpeditionFleetManagement.java`](Class_Lab_Practice/L03_ExpeditionFleetManagement.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [Olympics Ranking](https://www.codechef.com/problems/OLYRANK)** — Solution: [`Home_Practice/Q01_OlympicsRanking.java`](Home_Practice/Q01_OlympicsRanking.java)
- **Q2. [Create a Dog Object](https://www.codechef.com/learn/course/oops-java/HTVZVQ/problems/HDHCEH15)** — Solution: [`Home_Practice/Q02_CreateDogObject.java`](Home_Practice/Q02_CreateDogObject.java)
- **Q3. [Dog Class with Getters](https://www.codechef.com/learn/course/oops-java/TLBFQE/problems/UKORHI19)** — Solution: [`Home_Practice/Q03_DogClassWithGetters.java`](Home_Practice/Q03_DogClassWithGetters.java)
- **Q4. [Cricket Ranking](https://www.codechef.com/START6C/problems/CRICRANK)** — Solution: [`Home_Practice/Q04_CricketRanking.java`](Home_Practice/Q04_CricketRanking.java)
- **Q5. [Vehicle Abstraction](https://www.codechef.com/learn/course/oops-java/CBSTBY/problems/NAJKFV05)** — Solution: [`Home_Practice/Q05_VehicleAbstraction.java`](Home_Practice/Q05_VehicleAbstraction.java)
