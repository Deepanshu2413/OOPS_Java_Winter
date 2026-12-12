# Module 7 — Topic-Wise Practice Code (7.1 – 7.14)

| Problem | Topic | File | Problem Statement |
|---|---|---|---|
| 7.1 | Introduction to Clean Code and Maintainable Software | [CleanNaming.java](CleanNaming.java) | Refactor an unclear method double c(double p, int q) into a clean, named calculateTotalWithTax(double unitPrice, int quantity) method. |
| 7.2 | Tight Coupling vs Loose Coupling | [CouplingDemo.java](CouplingDemo.java) | Replace a hardcoded ConsoleLogger inside ReportJob with a Logger interface passed via constructor. |
| 7.3 | High Cohesion and Low Coupling | [CohesionDemo.java](CohesionDemo.java) | Keep TaxCalculator cohesive (only tax logic) separate from InvoicePrinter (only output formatting). |
| 7.4 | SOLID Principles | [SolidOcp.java](SolidOcp.java) | Apply Open/Closed Principle (OCP) using a FeeRule interface so new fee types do not edit Checkout. |
| 7.5 | Composition over Inheritance | [CompOverInh.java](CompOverInh.java) | Compose an EngineBehavior interface inside Vehicle instead of subclassing every engine combination. |
| 7.6 | Dependency Injection Fundamentals | [DiDemo.java](DiDemo.java) | Demonstrate constructor dependency injection wiring an InMemoryRepo into UserManager. |
| 7.7 | Programming to an Interface | [ProgramToInterface.java](ProgramToInterface.java) | Write a method void printAll(Collection<String> items) using the Collection interface rather than ArrayList. |
| 7.8 | Separation of Concerns | [SocDemo.java](SocDemo.java) | Separate Model (Book), Service (LibraryService validation), and Repository (BookStore) layers. |
| 7.9 | Encapsulation and Information Hiding in Design | [TellDontAsk.java](TellDontAsk.java) | Follow 'Tell, don't ask' by giving Wallet a debit(double) method instead of getBalance()/setBalance(). |
| 7.10 | UML Class Diagrams | [UmlToCode.java](UmlToCode.java) | Translate a simple UML class box (Account: -balance:double, +deposit(amt), +getBalance()) into Java. |
| 7.11 | Object Relationships and Multiplicity | [MultiplicityDemo.java](MultiplicityDemo.java) | Model a 1-to-many Customer -> List<Order> relationship with an unmodifiable getter. |
| 7.12 | Introduction to Low-Level Design (LLD) | [MiniLld.java](MiniLld.java) | Sketch core Elevator entities (Direction enum, Request record, Elevator class) with a moveTo() method. |
| 7.13 | Refactoring and Code Smells | [SmellRefactor.java](SmellRefactor.java) | Eliminate a switch-on-type smell using a Map<String, Discount> strategy lookup. |
| 7.14 | Unit Testing Fundamentals Using JUnit 5 | [UnitTestMini.java](UnitTestMini.java) | Write a standalone Arrange-Act-Assert unit test verifying a Calculator.divide(10, 0) throws ArithmeticException. |
