# Module 7: SOLID Principles, Clean Code and Object-Oriented Design — Lab Problem Statements

---

## Lab 1: Refactoring a God Class to SOLID (SRP, OCP, DIP & Constructor DI)
**File:** `Lab01_SolidRefactoringOrderSystem.java`  
**Topics Covered:** Code smells (God class, switch/if-else on type, tight coupling, magic numbers), Single Responsibility Principle (SRP), Open/Closed Principle (OCP), Dependency Inversion Principle (DIP), Constructor Dependency Injection, Separation of Concerns.

### Problem Statement
An existing e-commerce codebase has a tightly coupled `GodOrderProcessor` that validates orders, computes hardcoded `if-else` discounts, saves directly to an internal list, and sends hardcoded emails. Refactor it cleanly using SOLID principles and Constructor DI.

### Requirements
1. **SRP (Separation of Concerns):** Split responsibilities into:
   - `Order` (immutable domain record/model)
   - `OrderValidator` (validation rules)
   - `OrderRepository` interface + `InMemoryOrderRepository` (persistence)
   - `Notifier` interface + `EmailNotifier` / `SmsNotifier` (notifications)
2. **OCP (Open/Closed):** Replace the discount `if-else` chain with a `DiscountPolicy` interface (`NoDiscount`, `FestivalDiscount`, `LoyaltyDiscount`) so new tiers require zero edits to `OrderService`.
3. **DIP & Constructor Injection:** `OrderService` depends only on abstractions (`OrderValidator`, `DiscountPolicy`, `OrderRepository`, `Notifier`) injected via its constructor.
4. Wire and run multiple configurations in `main` (e.g. Festival + Email, Loyalty + SMS).

### Expected Output
Processes valid orders through injected policies/notifiers, persists them in the repository, and rejects an invalid order without touching `OrderService` internals.

---

## Lab 2: Fixing LSP & ISP Violations and Applying Composition Over Inheritance
**File:** `Lab02_LspIspAndComposition.java`  
**Topics Covered:** Liskov Substitution Principle (LSP), Interface Segregation Principle (ISP), Composition over Inheritance, Law of Demeter & "Tell, don't ask".

### Problem Statement
Eliminate fragile inheritance and fat-interface anti-patterns in an office device & drone simulation system.

### Requirements
1. **ISP Fix:** Replace a fat `SmartOfficeDevice` interface (`print()`, `scan()`, `fax()` causing `BasicPrinter` to throw `UnsupportedOperationException`) with segregated interfaces: `Printable`, `Scannable`, `Faxable`. Have `BasicPrinter` implement only `Printable`, and `AllInOnePrinter` implement all three.
2. **LSP Fix:** Model `Rectangle` and `Square` implementing a shared `Shape` interface (`double area()`) instead of `Square extends Rectangle`, guaranteeing zero behavioral surprises when substituting any `Shape`.
3. **Composition Over Inheritance & Tell-Don't-Ask:** Model a `DeliveryDrone` that composes `NavigationModule` and `DeliveryPolicy` interfaces and swaps `NavigationModule` at runtime (`GpsNavigation` -> `IndoorLidarNavigation`) without subclass explosion.

### Expected Output
Prints clean outputs from segregated printers, accurate areas from LSP-compliant `Shape`s, and dynamic runtime behavior switching on `DeliveryDrone`.

---

## Lab 3: Mini LLD Parking Lot & Arrange-Act-Assert Unit Test Suite
**File:** `Lab03_ParkingLotLLDAndUnitTests.java`  
**Topics Covered:** Low-Level Design (entities, multiplicity, Strategy), clean code naming, Arrange-Act-Assert unit testing, edge cases, exception assertions.

### Problem Statement
Design and implement a modular **Parking Lot Low-Level Design** and verify every behavior with an automated Arrange-Act-Assert unit test suite (following JUnit 5 test structure and `FIRST` principles).

### Requirements
1. **LLD Entities & Strategy:**
   - `VehicleType` enum (`BIKE`, `CAR`, `TRUCK`), `Vehicle` record (`plate`, `type`).
   - `ParkingSpot` (`id`, `type`, `occupied`) with encapsulated `occupy()` / `release()` methods.
   - `Ticket` (`ticketId`, `vehicle`, `spot`, `entryTime`).
   - `FeeStrategy` interface with `HourlyFeeStrategy` and `FlatFeeStrategy`.
   - `ParkingLot` managing `List<ParkingSpot>` and `Map<String, Ticket>` with `park(Vehicle, LocalDateTime)` and `exit(String ticketId, LocalDateTime exitTime)`.
2. **Unit Test Suite (Arrange-Act-Assert):**
   - `shouldParkVehicleAndOccupyMatchingSpot`
   - `shouldCalculateHourlyFeeCorrectlyOnExit`
   - `shouldThrowWhenNoMatchingSpotIsAvailable`
   - `shouldThrowOnDuplicateOrInvalidTicketExit`
   - Track pass/fail counts and assert all tests pass cleanly.

### Expected Output
Prints each unit test's `[PASS]` status and summary report (`4/4 tests passed`), proving the Parking Lot LLD handles normal and edge cases cleanly.


---

---

## Topic-Wise Mini Practice Problems (7.1 – 7.14)

- **7.1 Introduction to Clean Code and Maintainable Software** ([`CleanNaming.java`](Topic_Practice/CleanNaming.java)): Refactor an unclear method double c(double p, int q) into a clean, named calculateTotalWithTax(double unitPrice, int quantity) method.
- **7.2 Tight Coupling vs Loose Coupling** ([`CouplingDemo.java`](Topic_Practice/CouplingDemo.java)): Replace a hardcoded ConsoleLogger inside ReportJob with a Logger interface passed via constructor.
- **7.3 High Cohesion and Low Coupling** ([`CohesionDemo.java`](Topic_Practice/CohesionDemo.java)): Keep TaxCalculator cohesive (only tax logic) separate from InvoicePrinter (only output formatting).
- **7.4 SOLID Principles** ([`SolidOcp.java`](Topic_Practice/SolidOcp.java)): Apply Open/Closed Principle (OCP) using a FeeRule interface so new fee types do not edit Checkout.
- **7.5 Composition over Inheritance** ([`CompOverInh.java`](Topic_Practice/CompOverInh.java)): Compose an EngineBehavior interface inside Vehicle instead of subclassing every engine combination.
- **7.6 Dependency Injection Fundamentals** ([`DiDemo.java`](Topic_Practice/DiDemo.java)): Demonstrate constructor dependency injection wiring an InMemoryRepo into UserManager.
- **7.7 Programming to an Interface** ([`ProgramToInterface.java`](Topic_Practice/ProgramToInterface.java)): Write a method void printAll(Collection<String> items) using the Collection interface rather than ArrayList.
- **7.8 Separation of Concerns** ([`SocDemo.java`](Topic_Practice/SocDemo.java)): Separate Model (Book), Service (LibraryService validation), and Repository (BookStore) layers.
- **7.9 Encapsulation and Information Hiding in Design** ([`TellDontAsk.java`](Topic_Practice/TellDontAsk.java)): Follow 'Tell, don't ask' by giving Wallet a debit(double) method instead of getBalance()/setBalance().
- **7.10 UML Class Diagrams** ([`UmlToCode.java`](Topic_Practice/UmlToCode.java)): Translate a simple UML class box (Account: -balance:double, +deposit(amt), +getBalance()) into Java.
- **7.11 Object Relationships and Multiplicity** ([`MultiplicityDemo.java`](Topic_Practice/MultiplicityDemo.java)): Model a 1-to-many Customer -> List<Order> relationship with an unmodifiable getter.
- **7.12 Introduction to Low-Level Design (LLD)** ([`MiniLld.java`](Topic_Practice/MiniLld.java)): Sketch core Elevator entities (Direction enum, Request record, Elevator class) with a moveTo() method.
- **7.13 Refactoring and Code Smells** ([`SmellRefactor.java`](Topic_Practice/SmellRefactor.java)): Eliminate a switch-on-type smell using a Map<String, Discount> strategy lookup.
- **7.14 Unit Testing Fundamentals Using JUnit 5** ([`UnitTestMini.java`](Topic_Practice/UnitTestMini.java)): Write a standalone Arrange-Act-Assert unit test verifying a Calculator.divide(10, 0) throws ArithmeticException.

**Module 7 Bulk MCQs CSV:** [`Module_07_MCQs.csv`](Module_07_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [Coding - Refactor Online Order System](https://www.codechef.com/practice/course/lld/LLDFND/problems/LLDPROB10)** — Solution: [`Class_Lab_Practice/L01_OnlineOrderSystemLLD.java`](Class_Lab_Practice/L01_OnlineOrderSystemLLD.java)
- **Lab Q2. [Coding - Design a Storage Management System](https://www.codechef.com/practice/course/lld/LLDCLEANCD2/problems/CNCDTWO11)** — Solution: [`Class_Lab_Practice/L02_StorageManagementSystemLLD.java`](Class_Lab_Practice/L02_StorageManagementSystemLLD.java)
- **Lab Q3. [Coding - Design a Library Management System](https://www.codechef.com/practice/course/lld/LLDFND/problems/LLDPROB12)** — Solution: [`Class_Lab_Practice/L03_LibraryManagementSystemLLD.java`](Class_Lab_Practice/L03_LibraryManagementSystemLLD.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [Employee Payroll Management System](https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO10)** — Solution: [`Home_Practice/Q01_EmployeePayrollSystem.java`](Home_Practice/Q01_EmployeePayrollSystem.java)
- **Q2. [Smart Restaurant Management System](https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO11)** — Solution: [`Home_Practice/Q02_SmartRestaurantSystem.java`](Home_Practice/Q02_SmartRestaurantSystem.java)
- **Q3. [Transportation Dispatch System](https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO13)** — Solution: [`Home_Practice/Q03_TransportationDispatchSystem.java`](Home_Practice/Q03_TransportationDispatchSystem.java)
- **Q4. [Credit score](https://www.codechef.com/LTIME106C/problems/CREDSCORE)** — Solution: [`Home_Practice/Q04_CreditScore.java`](Home_Practice/Q04_CreditScore.java)
- **Q5. [Energy Device Billing](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND13)** — Solution: [`Home_Practice/Q05_EnergyDeviceBilling.java`](Home_Practice/Q05_EnergyDeviceBilling.java)
