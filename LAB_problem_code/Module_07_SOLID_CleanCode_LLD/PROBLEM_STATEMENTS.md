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

