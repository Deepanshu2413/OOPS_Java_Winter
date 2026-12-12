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

