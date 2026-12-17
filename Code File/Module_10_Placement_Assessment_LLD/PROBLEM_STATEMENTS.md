# Module 10: Advanced Java Coding, LLD and Placement Assessment — Lab Problem Statements

---

## Lab 1: Placement Collections & Algorithmic Coding Suite
**File:** `Lab01_PlacementCollectionsProblems.java`  
**Topics Covered:** Two Sum (`O(n)` `HashMap`), Group Anagrams, Top-K Frequent Elements (`HashMap` + min-heap `PriorityQueue`), First Non-Repeating Character (`LinkedHashMap`), and `LRUCache` (`LinkedHashMap` access-order).

### Problem Statement
Implement and verify five high-frequency Java Collections placement coding problems with edge-case test coverage.

### Requirements
1. **`twoSum(int[] nums, int target)`:** Return indices `[i, j]` in `O(n)` time using a `HashMap<Integer, Integer>` (return empty array if none).
2. **`groupAnagrams(String[] words)`:** Group anagram strings together using sorted character signatures as `HashMap` keys.
3. **`topKFrequent(int[] nums, int k)`:** Count frequencies via `HashMap.merge` and maintain a size-`k` min-heap `PriorityQueue<Map.Entry<Integer, Integer>>` returning top `k` in descending frequency order.
4. **`firstUniqueChar(String s)`:** Use `LinkedHashMap<Character, Integer>` to return the first character with frequency `1` (or `'\0'` if none).
5. **`LRUCache<K, V>`:** Extend `LinkedHashMap` with access-order `true` and override `removeEldestEntry`, verifying eviction behavior on capacity `2`.

### Expected Output
Prints verified solutions for all 5 algorithmic problems including edge cases (`null`/empty/no-match/eviction order).

---

## Lab 2: Placement String Manipulation, Object Comparison & Multithreading Suite
**File:** `Lab02_StringsComparisonAndConcurrency.java`  
**Topics Covered:** Alphanumeric palindrome check, reverse words, anagram frequency check, run-length string compression, `Student` `Comparable` + `equals`/`hashCode` consistency, alternating Odd-Even 2-thread printer (`wait`/`notifyAll`), and parallel sum with `Callable`/`Future`.

### Problem Statement
Solve a combined placement coding assessment covering String algorithms, consistent object comparison contracts, and classic multithreading problems.

### Requirements
1. **String Algorithms:**
   - `isPalindrome(String s)`: Two-pointer check ignoring case and non-alphanumeric characters.
   - `reverseWords(String s)`: Trim, split on `\\s+`, reverse word order, and rejoin with single spaces.
   - `isAnagram(String a, String b)`: `O(n)` character frequency check (lowercase letters).
   - `compress(String s)`: Run-length encoding (e.g., `"aaabcc"` -> `"a3b1c2"`).
2. **Object Comparison Consistency:**
   - Implement `Student implements Comparable<Student>` (`roll`, `name`, `marks`) using `Double.compare` (never `==` on doubles) and consistent `equals` + `hashCode` (`Objects.hash(roll, name)`).
   - Verify `HashSet` lookup and `Comparator` multi-key sorting.
3. **Multithreading Assessment:**
   - **Odd-Even Printer:** Two threads (`odd`, `even`) printing `1..10` in strict alternating order using `synchronized`, `wait()`, and `notifyAll()`.
   - **Parallel Sum (`Callable` + `Future`):** Compute sum `1..1000` (`500500`) across 4 threads.

### Expected Output
Prints outputs of all 4 string algorithms, sorted `Student` leaderboard + `HashSet` match, alternating `odd 1, even 2 ...` sequence, and parallel sum `500500`.

---

## Lab 3: End-to-End Mini LLD — Vending Machine (State + Strategy + Custom Exceptions)
**File:** `Lab03_VendingMachineLLD.java`  
**Topics Covered:** Full placement Low-Level Design synthesis: entities (`Item`, `Slot`, `Coin`), `State` pattern (`IdleState`, `HasMoneyState`, `DispensingState`), `Strategy` pattern (pricing/discount), custom checked exceptions (`InsufficientFundsException`, `OutOfStockException`), and thread-safe state transitions.

### Problem Statement
Design and implement an extensible, thread-safe **Vending Machine Low-Level Design** suitable for a placement LLD interview.

### Requirements
1. **Entities & Enums:**
   - `Coin` enum (`FIVE(5)`, `TEN(10)`, `TWENTY(20)`, `FIFTY(50)`).
   - `Item` record (`code`, `name`, `price`) and `Slot` class managing stock count.
2. **Custom Checked Exceptions:**
   - `OutOfStockException` and `InsufficientFundsException` (reporting shortfall).
3. **Strategy Pattern (Pricing):**
   - `PricingStrategy` interface with `RegularPricing` and `HappyHourDiscountPricing` (20% off).
4. **State Pattern (`VendingState`):**
   - `IdleState` (must select item first; rejects dispensing).
   - `HasMoneyState` (accepts coins, checks funds against `PricingStrategy`, transitions to `DispensingState`, or supports `cancelAndRefund()`).
   - `DispensingState` (decrements stock, returns exact change, transitions back to `IdleState`).
5. Execute a scripted end-to-end simulation covering normal purchase with change, out-of-stock handling, insufficient funds error, happy-hour discount switch, and refund cancellation.

### Expected Output
Prints clean step-by-step Vending Machine state transitions, change returned, caught checked exceptions, and updated inventory counts.


---

---

## Topic-Wise Mini Practice Problems (10.1 – 10.9)

- **10.1 Advanced Java MCQ Assessment** ([`McqVerify.java`](Topic_Practice/McqVerify.java)): Write a snippet verifying Integer cache (127 == 127 vs 128 == 128) and compile-time String constant folding.
- **10.2 Output Prediction Questions** ([`OutputVerify.java`](Topic_Practice/OutputVerify.java)): Trace and verify the output of post-increment, pre-increment, and field-hiding vs method-overriding.
- **10.3 Debugging Questions** ([`DebugFix.java`](Topic_Practice/DebugFix.java)): Fix a ConcurrentModificationException bug when removing strings starting with "a" from a List.
- **10.4 OOP Scenario-Based Interview Questions** ([`ScenarioDemo.java`](Topic_Practice/ScenarioDemo.java)): Design a flexible PaymentSystem using PaymentMethod interface + constructor injection (Strategy + DIP).
- **10.5 Collections and HashMap Coding Problems** ([`TwoSumMini.java`](Topic_Practice/TwoSumMini.java)): Solve Two Sum in O(n) time using a single-pass HashMap<Integer, Integer>.
- **10.6 String Manipulation and Object Comparison Problems** ([`CompressMini.java`](Topic_Practice/CompressMini.java)): Implement run-length string compression ("aaabcc" -> "a3b1c2") using StringBuilder.
- **10.7 Multithreading Coding Problems** ([`ThreadPoolCounter.java`](Topic_Practice/ThreadPoolCounter.java)): Increment a shared AtomicInteger counter across 100 submitted tasks in a fixed thread pool.
- **10.8 SOLID and Design Pattern Implementation Questions** ([`ObserverPatternMini.java`](Topic_Practice/ObserverPatternMini.java)): Implement an order status notification publisher using the Observer pattern.
- **10.9 Assessment Strategy and Tips** ([`EdgeCaseSafe.java`](Topic_Practice/EdgeCaseSafe.java)): Demonstrate defensive edge-case handling (null, empty array, single element) in a findMax helper.

**Module 10 Bulk MCQs CSV:** [`Module_10_MCQs.csv`](Module_10_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [Group Anagrams](https://www.codechef.com/practice/course/advanced-java/MAPCOLL/problems/HASHMAP04)** — Solution: [`Class_Lab_Practice/L01_GroupAnagrams.java`](Class_Lab_Practice/L01_GroupAnagrams.java)
- **Lab Q2. [Category Sales Summary](https://www.codechef.com/practice/course/advanced-java/JAVACOLLMIS/problems/CATEGORYSALE)** — Solution: [`Class_Lab_Practice/L02_CategorySalesSummary.java`](Class_Lab_Practice/L02_CategorySalesSummary.java)
- **Lab Q3. [Implementation - Parking Lot System](https://www.codechef.com/practice/course/lld/LLDPROJ01/problems/LLDPROB016)** — Solution: [`Class_Lab_Practice/L03_ParkingLotSystemLLD.java`](Class_Lab_Practice/L03_ParkingLotSystemLLD.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [Longest Palindrome](https://www.codechef.com/IARCSJUD/problems/LONGPALI)** — Solution: [`Home_Practice/Q01_LongestPalindrome.java`](Home_Practice/Q01_LongestPalindrome.java)
- **Q2. [Movie Hype](https://www.codechef.com/problems/MOVHYPE)** — Solution: [`Home_Practice/Q02_MovieHype.java`](Home_Practice/Q02_MovieHype.java)
- **Q3. [Empty Intersection](https://www.codechef.com/problems/EMPTYINT)** — Solution: [`Home_Practice/Q03_EmptyIntersection.java`](Home_Practice/Q03_EmptyIntersection.java)
- **Q4. [Drone Fleet Energy Management](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND02J)** — Solution: [`Home_Practice/Q04_DroneFleetEnergy.java`](Home_Practice/Q04_DroneFleetEnergy.java)
- **Q5. [Energy Device Billing](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND13)** — Solution: [`Home_Practice/Q05_EnergyDeviceBilling.java`](Home_Practice/Q05_EnergyDeviceBilling.java)
