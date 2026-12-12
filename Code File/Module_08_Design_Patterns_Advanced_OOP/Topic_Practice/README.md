# Module 8 — Topic-Wise Practice Code (8.1 – 8.13)

| Problem | Topic | File | Problem Statement |
|---|---|---|---|
| 8.1 | Introduction to Design Patterns | [PatternIntro.java](PatternIntro.java) | Identify and demonstrate a simple Strategy interface used to format log lines as plain text or JSON. |
| 8.2 | Creational Patterns | [BuilderMini.java](BuilderMini.java) | Implement a fluent Builder for an immutable Meal(drink, mainDish) object. |
| 8.3 | Structural Patterns | [FacadeMini.java](FacadeMini.java) | Implement a simple Facade class HomeTheater hiding Amplifier and Screen startup calls behind watchMovie(). |
| 8.4 | Behavioral Patterns | [ObserverMini.java](ObserverMini.java) | Implement an Observer PriceAlert subscribed to a StockTicker subject. |
| 8.5 | Thread-Safe Singleton Implementation | [SingletonHolder.java](SingletonHolder.java) | Implement a lazy, lock-free thread-safe Singleton using the Bill Pugh static inner Holder class. |
| 8.6 | Factory vs Abstract Factory | [FactoryMini.java](FactoryMini.java) | Write a Factory Method ShapeFactory.of("CIRCLE") returning a Shape instance. |
| 8.7 | Strategy vs State | [StateMini.java](StateMini.java) | Model a TrafficSignal State transition (Red -> Green -> Red) where each state sets the next state. |
| 8.8 | Decorator vs Inheritance | [DecMini.java](DecMini.java) | Wrap a PlainText message in a BracketDecorator dynamically at runtime to print "[Hello]". |
| 8.9 | Reflection and Annotations Fundamentals | [ReflMini.java](ReflMini.java) | Declare a @Retention(RUNTIME) @Tag annotation and read its value from a method via Reflection. |
| 8.10 | Enums and Their Advanced Usage | [EnumMini.java](EnumMini.java) | Create an Enum Role(int level) with a method boolean isAdmin() and EnumSet usage. |
| 8.11 | Records and Sealed Classes | [SealedMini.java](SealedMini.java) | Create a sealed interface Result permits Success, Failure using records and handle both in switch. |
| 8.12 | Basic Introduction to Serialization | [SerMini.java](SerMini.java) | Serialize and deserialize a Creds object with a transient token field to an in-memory byte array. |
| 8.13 | Design Patterns in Real-World Java Frameworks | [FrameworkPatternMini.java](FrameworkPatternMini.java) | Demonstrate Java's built-in Decorator pattern using BufferedReader wrapping StringReader (or FileReader). |
