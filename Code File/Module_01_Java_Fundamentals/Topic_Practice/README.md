# Module 1 — Topic-Wise Practice Code (1.1 – 1.16)

| Problem | Topic | File | Problem Statement |
|---|---|---|---|
| 1.1 | Introduction to Java and Its Features | [IntroDemo.java](IntroDemo.java) | Write a Java program that prints your name, course title, and Java's WORA motto on separate lines without using pointers. |
| 1.2 | Java Architecture: JDK, JRE and JVM | [JvmInfo.java](JvmInfo.java) | Write a program that queries System properties to print the running JVM vendor, Java runtime version, and OS architecture. |
| 1.3 | Java Compilation and Execution Process | [Greeting.java](Greeting.java) | Create a class Greeting that accepts command-line arguments (args) and prints a greeting or a fallback message if none are passed. |
| 1.4 | Bytecode and Platform Independence | [BytecodeSample.java](BytecodeSample.java) | Write a small class with an add(int a, int b) method so its bytecode instructions (iload, iadd, ireturn) can be inspected with javap -c. |
| 1.5 | Primitive and Non-Primitive Data Types | [DataTypesDemo.java](DataTypesDemo.java) | Declare variables for a student's age (byte), roll number (int), GPA (double), grade (char), pass status (boolean), and name (String), then print them. |
| 1.6 | Variables, Operators and Type Casting | [OperatorsCasting.java](OperatorsCasting.java) | Given two integers a = 15 and b = 4, compute integer division, exact double division (widening), and narrow 99.85 to an int, plus show byte overflow of 130. |
| 1.7 | Control Statements and Loops | [ControlAndLoops.java](ControlAndLoops.java) | Write a program using a switch expression to return the day type (Weekday/Weekend) and a for loop to print the sum of even numbers from 1 to 20. |
| 1.8 | Arrays and Multidimensional Arrays | [JaggedArraysDemo.java](JaggedArraysDemo.java) | Create a 2D jagged array representing 2 batches with 3 and 2 scores respectively, sort a copy of batch 1, and print both. |
| 1.9 | Classes and Objects | [BookMain.java](BookMain.java) | Define a Book class with title and pages fields and a display() method, then instantiate two Book objects in main. |
| 1.10 | Instance, Static and Local Variables | [TicketCounter.java](TicketCounter.java) | Create a TicketCounter class with a static totalSold counter shared across objects and an instance ticketId, using a local variable for discount. |
| 1.11 | Methods, Parameters and Return Types | [MethodVarargs.java](MethodVarargs.java) | Write an overloaded average method: one taking two ints and another taking varargs (double... vals) returning their mean. |
| 1.12 | Constructors and Constructor Overloading | [Laptop.java](Laptop.java) | Build a Laptop class with 3 overloaded constructors (default, brand-only, brand+ramGB) chained using this(...). |
| 1.13 | this and static Keywords | [FluentDemo.java](FluentDemo.java) | Create a fluent UserBuilder using 'return this;' for method chaining and a static block to print startup configuration. |
| 1.14 | Access Modifiers | [PinLocker.java](PinLocker.java) | Create a PinLocker class with a private pin field and public methods verifyPin(int) and changePin(int oldPin, int newPin). |
| 1.15 | Packages and Imports | [ImportsDemo.java](ImportsDemo.java) | Demonstrate using explicit class import (java.time.LocalDate) and static import (java.lang.Math.*) to compute a circle area and today's date. |
| 1.16 | Object Creation and Object Lifecycle | [LifecycleDemo.java](LifecycleDemo.java) | Create an object inside a helper method and another via Class.forName reflection, then make a reference null so it becomes eligible for GC. |
