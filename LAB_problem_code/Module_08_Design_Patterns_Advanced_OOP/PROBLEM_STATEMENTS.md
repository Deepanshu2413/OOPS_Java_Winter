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

