# Module 3 — Topic-Wise Practice Code (3.1 – 3.17)

| Problem | Topic | File | Problem Statement |
|---|---|---|---|
| 3.1 | Java String and Immutability | [StrImmut.java](StrImmut.java) | Prove String immutability by calling toUpperCase() and replace() on "java" without and with reassignment. |
| 3.2 | String Pool and String Constant Pool | [PoolCheck.java](PoolCheck.java) | Compare == across two identical literals, a compile-time folded literal, and new String("abc"). |
| 3.3 | String, StringBuilder and StringBuffer | [BuildersDemo.java](BuildersDemo.java) | Build the string "[1-2-3-4-5]" efficiently using StringBuilder and reverse a copy using StringBuffer. |
| 3.4 | String Comparison Using == and equals() | [StrCompare.java](StrCompare.java) | Safely check if an unknown nullable input equals "admin" (case-insensitive) and compare "apple" vs "banana" lexicographically. |
| 3.5 | The intern() Method | [InternDemo.java](InternDemo.java) | Create a runtime string via new StringBuilder("code").toString(), intern it, and verify == matches the pooled literal "code". |
| 3.6 | Wrapper Classes | [WrapperDemo.java](WrapperDemo.java) | Parse "250" into an int, check Integer.compare(10, 25), and verify Character.isDigit('7'). |
| 3.7 | Autoboxing and Unboxing | [BoxingDemo.java](BoxingDemo.java) | Show Integer cache equality at 127 vs 128 and safely unbox a nullable Integer without throwing NullPointerException. |
| 3.8 | The Object Class and Its Important Methods | [ObjectMethodsDemo.java](ObjectMethodsDemo.java) | Override toString() and inspect getClass().getSimpleName() on a custom Product class. |
| 3.9 | Contract Between equals() and hashCode() | [HashContractDemo.java](HashContractDemo.java) | Implement a Point2D class overriding both equals() and hashCode() and verify HashSet.contains(new Point2D(3, 4)) returns true. |
| 3.10 | Shallow Copy vs Deep Copy | [CopyCompare.java](CopyCompare.java) | Demonstrate how modifying a nested Tag object in a shallow copy affects the original, whereas a deep copy remains isolated. |
| 3.11 | Object Cloning and Copy Constructors | [CopyCtorDemo.java](CopyCtorDemo.java) | Write a safe copy constructor for a Team class containing a List<String> members field. |
| 3.12 | Immutable Object Design | [ImmutableEvent.java](ImmutableEvent.java) | Create an immutable EventRecord class with a private final Date field protected by defensive copies in constructor and getter. |
| 3.13 | Stack and Heap Memory | [StackHeapDemo.java](StackHeapDemo.java) | Write a method allocating a local primitive (stack) and an array object (heap), and show recursive stack limit awareness. |
| 3.14 | Garbage Collection Fundamentals | [IslandGC.java](IslandGC.java) | Create an 'island of isolation' between two Node objects referencing each other, null external pointers, and invoke System.gc(). |
| 3.15 | Strong, Weak and Soft References | [RefTypesDemo.java](RefTypesDemo.java) | Wrap an object in a WeakReference, clear the strong reference, request GC, and print whether weak.get() became null. |
| 3.16 | Memory Leaks in Java Applications | [BoundedCacheFix.java](BoundedCacheFix.java) | Fix an unbounded static Map cache leak by using a bounded LinkedHashMap (capacity 3) that evicts the oldest entry automatically. |
| 3.17 | final, finally and finalize() Differences | [FinalFinallyDemo.java](FinalFinallyDemo.java) | Demonstrate final (constant), finally (guaranteed cleanup block), and AutoCloseable try-with-resources instead of deprecated finalize(). |
