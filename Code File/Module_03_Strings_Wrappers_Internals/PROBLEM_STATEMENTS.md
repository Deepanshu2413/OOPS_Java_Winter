# Module 3: Strings, Wrapper Classes and Java Object Internals — Lab Problem Statements

---

## Lab 1: String Constant Pool, Immutability & Log Formatter
**File:** `Lab01_StringPoolAndBuilder.java`  
**Topics Covered:** `String` immutability, String Constant Pool (`==` vs `equals()`), compile-time constant folding, `intern()`, null-safe comparisons, `StringBuilder` vs `StringBuffer` vs `+` concatenation.

### Problem Statement
Develop a String Diagnostics & Log Formatter utility that verifies JVM String Constant Pool behavior and builds high-throughput formatted audit logs.

### Requirements
1. Demonstrate `String` immutability (`s.concat(...)` ignored unless reassigned).
2. Compare references (`==`) and contents (`equals()`) across:
   - Two literals (`"java"`)
   - `new String("java")`
   - Compile-time constant concatenation (`"ja" + "va"` and `final String` folding)
   - Runtime concatenation (`prefix + suffix`)
   - Pooled reference obtained via `.intern()`
3. Implement a null-safe credential validator using `"ADMIN".equalsIgnoreCase(role)` and `Objects.equals(a, b)` so `null` inputs never throw `NullPointerException`.
4. Build a structured CSV log string of `1,000` records using `StringBuilder` (single-threaded) and compare its timing against naive `+` concatenation in a loop, plus demonstrate `StringBuilder` mutating methods (`append`, `insert`, `deleteCharAt`, `reverse`).

### Expected Output
Prints pool comparison results (`true`/`false`), null-safe validation outputs, timing comparison between `+` and `StringBuilder`, and sample manipulated `StringBuilder` output.

---

## Lab 2: Wrapper Caching, Autoboxing Pitfalls & Deep-Copy Course Catalog
**File:** `Lab02_WrappersAndDeepCopy.java`  
**Topics Covered:** Wrapper classes, `Integer` cache (`-128` to `127`), autoboxing/unboxing `NullPointerException`, `List.remove(int)` vs `List.remove(Object)`, shallow copy (`clone()`) vs deep copy (copy constructor), immutable class with `Collections.unmodifiableList`.

### Problem Statement
Create an academic profile and catalog demo that exposes common wrapper-class bugs and fixes shallow-copy corruption using deep copy constructors and immutable views.

### Requirements
1. **Wrapper Cache & Unboxing Traps:**
   - Compare `Integer a = 127, b = 127` (`==` is `true`) vs `Integer c = 128, d = 128` (`==` is `false`, `.equals()` is `true`).
   - Safely guard against `NullPointerException` when unboxing a nullable `Integer`.
   - Demonstrate removing value `5` vs index `5` from `List<Integer>` using `list.remove(Integer.valueOf(5))` vs `list.remove(0)`.
2. **Shallow vs Deep Copy:**
   - Model `Address` (`city`) and `StudentProfile` (`name`, `Address`, `List<String> skills`) implementing `Cloneable`.
   - Implement a shallow `clone()` and prove mutating `copy.address.city` corrupts the original object.
   - Implement a **deep copy constructor** `StudentProfile(StudentProfile other)` that copies `Address` and `new ArrayList<>(other.skills)`, proving complete independence.
3. **Immutable `Course`:**
   - Expose `getTopics()` as `Collections.unmodifiableList(...)` so callers cannot mutate internal state.

### Expected Output
Prints wrapper equality checks, safe unboxing output, `List<Integer>` removal behavior, shallow-copy mutation bug vs deep-copy isolation, and `UnsupportedOperationException` when attempting to mutate an immutable course's topic list.

---

## Lab 3: `equals()`/`hashCode()` Contract, WeakReference Cache & `AutoCloseable`
**File:** `Lab03_EqualsHashCodeAndReferences.java`  
**Topics Covered:** `Object` methods (`toString`, `equals`, `hashCode`, `getClass`), `equals`/`hashCode` contract in `HashSet`/`HashMap`, mutable key bug, `Strong`/`WeakReference`/`SoftReference`, `try-with-resources` (`AutoCloseable`) vs deprecated `finalize()`.

### Problem Statement
Build a Library ISBN Cache diagnostic tool that proves the `equals()`/`hashCode()` contract, demonstrates why mutable keys break hash-based collections, and implements a GC-friendly reference cache.

### Requirements
1. Create a `BrokenBookKey` (overrides `equals()` only, omits `hashCode()`) and a `ValidBookKey` (overrides both `equals()` and `hashCode()` using `Objects.hash(...)`), and test both inside a `HashSet`.
2. Create a `MutableTag` key, insert it into a `HashMap`, mutate the key's field, and demonstrate how `map.containsKey(tag)` becomes `false` (simulating a silent memory leak).
3. Demonstrate `WeakReference<byte[]>` and `SoftReference<byte[]>` lifecycle: clear the strong reference, invoke `System.gc()`, and inspect `.get()`.
4. Implement a `ManagedResource implements AutoCloseable` used inside `try-with-resources` as the modern replacement for `finalize()`.

### Expected Output
Shows `HashSet.contains()` failing for `BrokenBookKey` and succeeding for `ValidBookKey`, confirms lost lookup on mutated `HashMap` key, prints `WeakReference` state after GC request, and prints automatic resource closure trace.


---

---

## Topic-Wise Mini Practice Problems (3.1 – 3.17)

- **3.1 Java String and Immutability** ([`StrImmut.java`](Topic_Practice/StrImmut.java)): Prove String immutability by calling toUpperCase() and replace() on "java" without and with reassignment.
- **3.2 String Pool and String Constant Pool** ([`PoolCheck.java`](Topic_Practice/PoolCheck.java)): Compare == across two identical literals, a compile-time folded literal, and new String("abc").
- **3.3 String, StringBuilder and StringBuffer** ([`BuildersDemo.java`](Topic_Practice/BuildersDemo.java)): Build the string "[1-2-3-4-5]" efficiently using StringBuilder and reverse a copy using StringBuffer.
- **3.4 String Comparison Using == and equals()** ([`StrCompare.java`](Topic_Practice/StrCompare.java)): Safely check if an unknown nullable input equals "admin" (case-insensitive) and compare "apple" vs "banana" lexicographically.
- **3.5 The intern() Method** ([`InternDemo.java`](Topic_Practice/InternDemo.java)): Create a runtime string via new StringBuilder("code").toString(), intern it, and verify == matches the pooled literal "code".
- **3.6 Wrapper Classes** ([`WrapperDemo.java`](Topic_Practice/WrapperDemo.java)): Parse "250" into an int, check Integer.compare(10, 25), and verify Character.isDigit('7').
- **3.7 Autoboxing and Unboxing** ([`BoxingDemo.java`](Topic_Practice/BoxingDemo.java)): Show Integer cache equality at 127 vs 128 and safely unbox a nullable Integer without throwing NullPointerException.
- **3.8 The Object Class and Its Important Methods** ([`ObjectMethodsDemo.java`](Topic_Practice/ObjectMethodsDemo.java)): Override toString() and inspect getClass().getSimpleName() on a custom Product class.
- **3.9 Contract Between equals() and hashCode()** ([`HashContractDemo.java`](Topic_Practice/HashContractDemo.java)): Implement a Point2D class overriding both equals() and hashCode() and verify HashSet.contains(new Point2D(3, 4)) returns true.
- **3.10 Shallow Copy vs Deep Copy** ([`CopyCompare.java`](Topic_Practice/CopyCompare.java)): Demonstrate how modifying a nested Tag object in a shallow copy affects the original, whereas a deep copy remains isolated.
- **3.11 Object Cloning and Copy Constructors** ([`CopyCtorDemo.java`](Topic_Practice/CopyCtorDemo.java)): Write a safe copy constructor for a Team class containing a List<String> members field.
- **3.12 Immutable Object Design** ([`ImmutableEvent.java`](Topic_Practice/ImmutableEvent.java)): Create an immutable EventRecord class with a private final Date field protected by defensive copies in constructor and getter.
- **3.13 Stack and Heap Memory** ([`StackHeapDemo.java`](Topic_Practice/StackHeapDemo.java)): Write a method allocating a local primitive (stack) and an array object (heap), and show recursive stack limit awareness.
- **3.14 Garbage Collection Fundamentals** ([`IslandGC.java`](Topic_Practice/IslandGC.java)): Create an 'island of isolation' between two Node objects referencing each other, null external pointers, and invoke System.gc().
- **3.15 Strong, Weak and Soft References** ([`RefTypesDemo.java`](Topic_Practice/RefTypesDemo.java)): Wrap an object in a WeakReference, clear the strong reference, request GC, and print whether weak.get() became null.
- **3.16 Memory Leaks in Java Applications** ([`BoundedCacheFix.java`](Topic_Practice/BoundedCacheFix.java)): Fix an unbounded static Map cache leak by using a bounded LinkedHashMap (capacity 3) that evicts the oldest entry automatically.
- **3.17 final, finally and finalize() Differences** ([`FinalFinallyDemo.java`](Topic_Practice/FinalFinallyDemo.java)): Demonstrate final (constant), finally (guaranteed cleanup block), and AutoCloseable try-with-resources instead of deprecated finalize().

**Module 3 Bulk MCQs CSV:** [`Module_03_MCQs.csv`](Module_03_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [Longest Palindromic Substring](https://www.codechef.com/practice/course/arrays-strings-advanced/STRINGSP06/problems/LONGESTPALIN)** — Solution: [`Class_Lab_Practice/L01_LongestPalindromicSubstring.java`](Class_Lab_Practice/L01_LongestPalindromicSubstring.java)
- **Lab Q2. [Chef and Character Frequency Sort](https://www.codechef.com/practice/course/strings-intermediate/STRINGSP02/problems/FREQUENCYSOR)** — Solution: [`Class_Lab_Practice/L02_CharacterFrequencySort.java`](Class_Lab_Practice/L02_CharacterFrequencySort.java)
- **Lab Q3. [Sum of Beauty of All Substrings](https://www.codechef.com/practice/course/arrays-strings-advanced/STRINGSP06/problems/SUBSTRINGSUM)** — Solution: [`Class_Lab_Practice/L03_SumOfBeautyOfSubstrings.java`](Class_Lab_Practice/L03_SumOfBeautyOfSubstrings.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [Lapindromes](https://www.codechef.com/problems/LAPIN)** — Solution: [`Home_Practice/Q01_Lapindromes.java`](Home_Practice/Q01_Lapindromes.java)
- **Q2. [Chef and String](https://www.codechef.com/problems/CHEFSTLT)** — Solution: [`Home_Practice/Q02_ChefAndTwoStrings.java`](Home_Practice/Q02_ChefAndTwoStrings.java)
- **Q3. [Two Strings](https://www.codechef.com/problems/TWOSTR)** — Solution: [`Home_Practice/Q03_TwoStrings.java`](Home_Practice/Q03_TwoStrings.java)
- **Q4. [String Palindromes](https://www.codechef.com/problems/STRPALIN)** — Solution: [`Home_Practice/Q04_PalindromicSubstrings.java`](Home_Practice/Q04_PalindromicSubstrings.java)
- **Q5. [Alternating String](https://www.codechef.com/START31C/problems/ALTSTR)** — Solution: [`Home_Practice/Q05_AlternatingString.java`](Home_Practice/Q05_AlternatingString.java)
