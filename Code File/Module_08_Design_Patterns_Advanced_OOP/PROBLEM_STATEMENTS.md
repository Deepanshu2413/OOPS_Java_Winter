# Module 8: Design Patterns and Advanced OOP Concepts — Lab Problem Statements

---

## Lab 1: Creational Patterns Suite (Thread-Safe Singleton, Factory Method, Abstract Factory & Builder)
**File:** `Lab01_CreationalPatternsSuite.java`  
**Topics Covered:** Thread-safe Singleton (Bill Pugh Holder idiom & Enum Singleton), Factory Method, Abstract Factory, Builder pattern for immutable objects with validation.

### Problem Statement
Build an application bootstrapper showcasing all major GoF Creational patterns cleanly without telescoping constructors or unsafe lazy singletons.

### Requirements
1. **Thread-Safe Singletons:**
   - Implement `AppConfig` using the **Bill Pugh static holder idiom** (`Holder.INSTANCE`).
   - Implement `MetricsRegistry` using an **Enum Singleton** (safe against reflection and serialization).
2. **Factory Method:** Implement `NotificationFactory.create(String channel)` returning `Notification` (`EMAIL`, `SMS`, `PUSH`) via a `switch` expression.
3. **Abstract Factory:** Implement `UiFactory` with `DarkThemeFactory` and `LightThemeFactory` producing matching `Button` + `Checkbox` component families.
4. **Builder Pattern:** Build an immutable `HttpRequestSpec` (`method`, `url`, `timeoutMs`, `keepAlive`, `authToken`) with fluent chaining and `build()` validation ensuring `url` is non-blank.

### Expected Output
Verifies singleton identity (`==` across calls), dispatches Factory Method notifications, renders themed UI families from Abstract Factory, and builds validated `HttpRequestSpec` objects.

---

## Lab 2: Structural Patterns Suite (Adapter, Decorator, Proxy, Facade & Composite)
**File:** `Lab02_StructuralPatternsSuite.java`  
**Topics Covered:** Adapter, Decorator (dynamic wrapping vs inheritance explosion), Proxy (lazy loading & access control), Facade, and Composite (uniform tree traversal).

### Problem Statement
Implement a modular Document & Beverage Studio combining five GoF Structural patterns to integrate legacy code, compose runtime features, guard expensive resources, simplify subsystems, and traverse hierarchical trees.

### Requirements
1. **Adapter:** Wrap a `LegacyWavPlayer` (`playWavFile(String)`) behind a modern `MediaPlayer` (`play(String)`) interface using `WavPlayerAdapter`.
2. **Decorator:** Model `Beverage` (`cost()`, `description()`) with `Espresso` base and decorators `SteamedMilk` (+20) and `CaramelSyrup` (+15), wrapping dynamically at runtime.
3. **Proxy:** Implement `ReportProxy` for `HeavyReport` (`loadFromDisk` lazily on first `render()`, and block non-`"ADMIN"` roles).
4. **Facade:** Implement `DeploymentFacade.deploy(String service)` orchestrating `BuildSystem`, `TestRunner`, and `ArtifactUploader` behind one method.
5. **Composite:** Model `StorageNode` (`int sizeKb()`) with `FileLeaf` and `DirectoryComposite` holding child `StorageNode`s and recursively summing sizes.

### Expected Output
Prints adapted audio playback, stacked decorator beverage price/description, lazy + access-controlled proxy output, facade deployment steps, and recursive directory size.

---

## Lab 3: Behavioral Patterns (Command, Observer, State, Template Method) & Reflection/Annotations/Enums
**File:** `Lab03_BehavioralPatternsAndReflection.java`  
**Topics Covered:** Command (with undo stack), Observer, State (workflow transitions), Template Method, custom `@Retention(RUNTIME)` annotations + `java.lang.reflect`, advanced `Enum` with constant-specific behavior.

### Problem Statement
Build an interactive Workflow & Audit Engine demonstrating key GoF Behavioral patterns alongside Java Reflection, custom runtime annotations, and polymorphic Enums.

### Requirements
1. **Command (with Undo):** Build a `TextBuffer` with `AppendCommand` and `CommandManager` maintaining a `Deque<Command>` history stack supporting `execute()` and `undo()`.
2. **Observer + State:** Build a `PackageOrder` using the `State` pattern (`OrderedState` -> `ShippedState` -> `DeliveredState`) that automatically notifies registered `OrderObserver` listeners on every state transition.
3. **Template Method:** Implement `abstract class DataPipeline` with `final void run()` executing `extract()`, `transform()`, and hook `load()`.
4. **Advanced Enum:** Implement `MathOp implements IntBinaryOperator` with constant-specific `applyAsInt` implementations (`ADD`, `SUB`, `MUL`).
5. **Custom Annotation & Reflection:** Define `@Retention(RetentionPolicy.RUNTIME) @Target(ElementType.METHOD) @interface Audited(String action)` and inspect a service class at runtime to list audited methods.

### Expected Output
Prints undoable text edits, automatic observer alerts on state transitions, template method execution trace, enum operations, and reflection scan of `@Audited` methods.


---

---

## Topic-Wise Mini Practice Problems (8.1 – 8.13)

- **8.1 Introduction to Design Patterns** ([`PatternIntro.java`](Topic_Practice/PatternIntro.java)): Identify and demonstrate a simple Strategy interface used to format log lines as plain text or JSON.
- **8.2 Creational Patterns** ([`BuilderMini.java`](Topic_Practice/BuilderMini.java)): Implement a fluent Builder for an immutable Meal(drink, mainDish) object.
- **8.3 Structural Patterns** ([`FacadeMini.java`](Topic_Practice/FacadeMini.java)): Implement a simple Facade class HomeTheater hiding Amplifier and Screen startup calls behind watchMovie().
- **8.4 Behavioral Patterns** ([`ObserverMini.java`](Topic_Practice/ObserverMini.java)): Implement an Observer PriceAlert subscribed to a StockTicker subject.
- **8.5 Thread-Safe Singleton Implementation** ([`SingletonHolder.java`](Topic_Practice/SingletonHolder.java)): Implement a lazy, lock-free thread-safe Singleton using the Bill Pugh static inner Holder class.
- **8.6 Factory vs Abstract Factory** ([`FactoryMini.java`](Topic_Practice/FactoryMini.java)): Write a Factory Method ShapeFactory.of("CIRCLE") returning a Shape instance.
- **8.7 Strategy vs State** ([`StateMini.java`](Topic_Practice/StateMini.java)): Model a TrafficSignal State transition (Red -> Green -> Red) where each state sets the next state.
- **8.8 Decorator vs Inheritance** ([`DecMini.java`](Topic_Practice/DecMini.java)): Wrap a PlainText message in a BracketDecorator dynamically at runtime to print "[Hello]".
- **8.9 Reflection and Annotations Fundamentals** ([`ReflMini.java`](Topic_Practice/ReflMini.java)): Declare a @Retention(RUNTIME) @Tag annotation and read its value from a method via Reflection.
- **8.10 Enums and Their Advanced Usage** ([`EnumMini.java`](Topic_Practice/EnumMini.java)): Create an Enum Role(int level) with a method boolean isAdmin() and EnumSet usage.
- **8.11 Records and Sealed Classes** ([`SealedMini.java`](Topic_Practice/SealedMini.java)): Create a sealed interface Result permits Success, Failure using records and handle both in switch.
- **8.12 Basic Introduction to Serialization** ([`SerMini.java`](Topic_Practice/SerMini.java)): Serialize and deserialize a Creds object with a transient token field to an in-memory byte array.
- **8.13 Design Patterns in Real-World Java Frameworks** ([`FrameworkPatternMini.java`](Topic_Practice/FrameworkPatternMini.java)): Demonstrate Java's built-in Decorator pattern using BufferedReader wrapping StringReader (or FileReader).

**Module 8 Bulk MCQs CSV:** [`Module_08_MCQs.csv`](Module_08_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [Application Configuration Manager](https://www.codechef.com/practice/course/advanced-java/DPATTERN/problems/DPATTERNLAB2)** — Solution: [`Class_Lab_Practice/L01_ApplicationConfigSingleton.java`](Class_Lab_Practice/L01_ApplicationConfigSingleton.java)
- **Lab Q2. [Observer Design Pattern - Lab](https://www.codechef.com/practice/course/advanced-java/DPATTERN/problems/DPATTERNLAB3)** — Solution: [`Class_Lab_Practice/L02_WeatherObserverPattern.java`](Class_Lab_Practice/L02_WeatherObserverPattern.java)
- **Lab Q3. [Implementation - Vending Machine Engine](https://www.codechef.com/practice/course/lld/LLDPROJ01/problems/LLDPROB012)** — Solution: [`Class_Lab_Practice/L03_VendingMachineStatePattern.java`](Class_Lab_Practice/L03_VendingMachineStatePattern.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [Smart Restaurant Management System](https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO11)** — Solution: [`Home_Practice/Q01_SmartRestaurantSystem.java`](Home_Practice/Q01_SmartRestaurantSystem.java)
- **Q2. [Transportation Dispatch System](https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO13)** — Solution: [`Home_Practice/Q02_TransportationDispatchSystem.java`](Home_Practice/Q02_TransportationDispatchSystem.java)
- **Q3. [Age Category](https://www.codechef.com/COMA2022/problems/AGECAT1)** — Solution: [`Home_Practice/Q03_AgeCategory.java`](Home_Practice/Q03_AgeCategory.java)
- **Q4. [Energy Device Billing](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND13)** — Solution: [`Home_Practice/Q04_EnergyDeviceBilling.java`](Home_Practice/Q04_EnergyDeviceBilling.java)
- **Q5. [Smart City Energy Grid Optimization](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND04)** — Solution: [`Home_Practice/Q05_SmartCityEnergyGrid.java`](Home_Practice/Q05_SmartCityEnergyGrid.java)
