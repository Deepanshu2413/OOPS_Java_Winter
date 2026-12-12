# Module 2 — Topic-Wise Practice Code (2.1 – 2.9)

| Problem | Topic | File | Problem Statement |
|---|---|---|---|
| 2.1 | Introduction to the Four Pillars of OOP | [PillarsDemo.java](PillarsDemo.java) | Model a small Notification abstraction demonstrating Encapsulation (private message), Inheritance (Email extends Notification), and Polymorphism (send()). |
| 2.2 | Encapsulation | [Thermostat.java](Thermostat.java) | Create a Thermostat class keeping temperatureCelsius private with a setter rejecting values below -50 or above 100. |
| 2.3 | Inheritance | [InheritanceChain.java](InheritanceChain.java) | Create a Vehicle -> Car -> ElectricCar multilevel hierarchy where each constructor prints its class name via super() chaining. |
| 2.4 | Polymorphism | [PolyDemo.java](PolyDemo.java) | Demonstrate compile-time polymorphism (overloaded area(side) and area(w, h)) and runtime polymorphism (Shape s = new Triangle()). |
| 2.5 | Abstraction | [AbstractionDemo.java](AbstractionDemo.java) | Define an abstract class Appliance with abstract void turnOn() and concrete void status(), plus a Printable interface with a default method. |
| 2.6 | Association, Aggregation and Composition | [RelDemo.java](RelDemo.java) | Model Composition (House owns Room created internally) vs Aggregation (Library accepts existing List<String> books). |
| 2.7 | IS-A and HAS-A Relationships | [IsAHasADemo.java](IsAHasADemo.java) | Demonstrate preferring HAS-A (Printer holding a Formatter) over fragile inheritance, while using IS-A for LaserPrinter extends Printer. |
| 2.8 | Covariant Return Types | [CovariantDemo.java](CovariantDemo.java) | Override a getInstance() method in DogFactory to return Dog instead of Animal without forcing the caller to cast. |
| 2.9 | The final Keyword | [FinalDemo.java](FinalDemo.java) | Show a final class Constants, a final method rules(), and a final List reference whose elements can still be added. |
