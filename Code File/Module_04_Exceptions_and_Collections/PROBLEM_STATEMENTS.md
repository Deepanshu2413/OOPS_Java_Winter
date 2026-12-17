# Module 4: Exception Handling and Java Collections Framework — Lab Problem Statements

---

## Lab 1: Banking Exception Hierarchy & Try-with-Resources Audit Logger
**File:** `Lab01_CustomExceptionsAndTryWithResources.java`  
**Topics Covered:** Checked vs unchecked custom exceptions, `throw` vs `throws`, multiple catch ordering, multi-catch (`|`), exception chaining (`super(msg, cause)`), `try-with-resources`, `AutoCloseable`, and `getSuppressed()`.

### Problem Statement
Design an exception-safe financial transfer module that distinguishes recoverable business errors (checked exceptions) from programming/input errors (unchecked exceptions) and captures suppressed exceptions during resource cleanup.

### Requirements
1. Define a custom **checked** exception `InsufficientBalanceException extends Exception` storing `private final double shortBy` and exposing `getShortBy()`.
2. Define a custom **checked** exception `TransactionFailedException extends Exception` with a `(String message, Throwable cause)` constructor for exception chaining.
3. Define a custom **unchecked** exception `InvalidAccountException extends RuntimeException` for invalid account IDs.
4. Implement an `AuditSession implements AutoCloseable` whose `close()` throws an `IOException` when `failOnClose` is true.
5. In `transfer(...)`:
   - Validate account IDs (throwing `InvalidAccountException`).
   - Attempt withdrawal inside `try (AuditSession session = ...)` and wrap any `InsufficientBalanceException` in `TransactionFailedException` (preserving original cause).
   - Inspect and print `e.getCause()` and `e.getSuppressed()` when both `try` body and `close()` throw exceptions.
6. Demonstrate multi-catch (`catch (NumberFormatException | IllegalStateException e)`) and `finally` behavior.

### Expected Output
Prints clean transaction completion, caught `InsufficientBalanceException` with exact shortfall, exception-chaining trace with `getCause()`, and suppressed `close()` exception output.

---

## Lab 2: University Course & Task Scheduler (List, Set, Queue, Deque, Comparable/Comparator)
**File:** `Lab02_CollectionsSuiteAndComparators.java`  
**Topics Covered:** `Iterable` & `Iterator` (`remove()` vs `ConcurrentModificationException`), `ArrayList` vs `LinkedList`, `HashSet` vs `LinkedHashSet` vs `TreeSet`, `PriorityQueue`, `ArrayDeque`, `Comparable` vs chained `Comparator`.

### Problem Statement
Build a university exam & lab-queue manager that uses the right Java Collection for each workflow: ordered deduplication, sorted ranking, top-K extraction, undo stack, and safe iteration removal.

### Requirements
1. Create a `Candidate implements Comparable<Candidate>` with `name`, `rollNo`, and `score`, whose natural ordering sorts by `rollNo` ascending.
2. **Deduplication & Ordering:**
   - Use `LinkedHashSet<String>` to preserve registration order while removing duplicates.
   - Use `TreeSet<Candidate>` to maintain sorted candidates and query `first()`, `last()`, and `headSet(...)`.
3. **Comparator Chaining:**
   - Sort a `List<Candidate>` by `score` descending, then `name` ascending using `Comparator.comparingDouble(...).reversed().thenComparing(...)`.
4. **Queue & Stack via `ArrayDeque` & `PriorityQueue`:**
   - Use `ArrayDeque` as both a FIFO waiting queue (`offer`/`poll`) and a LIFO undo stack (`push`/`pop`).
   - Use a min-heap `PriorityQueue` to extract the top 3 highest-scoring candidates.
5. **Safe Removal:**
   - Demonstrate safe removal of candidates with `score < 40` using `Iterator.remove()` (and contrast with `removeIf`), avoiding `ConcurrentModificationException`.

### Expected Output
Displays deduplicated registration order, `TreeSet` range queries, multi-key sorted leaderboard, top-3 scores from `PriorityQueue`, `ArrayDeque` undo trace, and filtered list after safe removal.

---

## Lab 3: Word Analytics, LRU Cache & HashMap Collision Explorer
**File:** `Lab03_MapsAndHashCollisions.java`  
**Topics Covered:** `HashMap`, `LinkedHashMap` (insertion vs access-order LRU), `TreeMap`, `merge()`, `computeIfAbsent()`, `getOrDefault()`, `CopyOnWriteArrayList` (weakly consistent iterator), and HashMap internal bucket collision resolution.

### Problem Statement
Implement a text analytics & caching toolkit that computes sorted word frequencies, builds an O(1) access-order LRU cache, compares fail-fast vs weakly consistent iterators, and demonstrates how `HashMap` resolves hash collisions.

### Requirements
1. **Sorted Word Frequency (`TreeMap` + `merge`):**
   - Given a paragraph string, normalize words to lowercase, count frequencies using `TreeMap.merge(word, 1, Integer::sum)`, and print alphabetically.
2. **Access-Order LRU Cache (`LinkedHashMap`):**
   - Subclass `LinkedHashMap<String, String>` with `accessOrder = true` and override `removeEldestEntry` with capacity `3`. Insert/access keys and show the least-recently-used key gets evicted.
3. **Intentional Hash Collision Test:**
   - Create a `CollidingKey` class whose `hashCode()` always returns `42` (forcing every key into the same bucket) while `equals()` compares the `id` field. Insert 10 keys into a `HashMap` and verify all 10 are accurately retrieved.
4. **Fail-Fast vs Fail-Safe (Weakly Consistent):**
   - Show `ArrayList` throwing `ConcurrentModificationException` when modified inside a for-each loop, and `CopyOnWriteArrayList` succeeding cleanly under structural modification during iteration.

### Expected Output
Prints sorted word counts, LRU eviction trace, collision-bucket retrieval verification, and iterator comparison output.


---

---

## Topic-Wise Mini Practice Problems (4.1 – 4.18)

- **4.1 Exception Hierarchy: Throwable, Error and Exception** ([`ExHierarchy.java`](Topic_Practice/ExHierarchy.java)): Write a method that prints the superclass chain of NullPointerException up to Throwable.
- **4.2 Checked vs Unchecked Exceptions** ([`CheckedVsUnchecked.java`](Topic_Practice/CheckedVsUnchecked.java)): Create one method throwing an unchecked IllegalArgumentException and another declaring checked IOException with throws.
- **4.3 try, catch and finally** ([`TryFinallyReturn.java`](Topic_Practice/TryFinallyReturn.java)): Show that when try returns 10 and finally prints a log message without returning, the caller still receives 10.
- **4.4 Multiple Catch Blocks and Nested try** ([`NestedMultiCatch.java`](Topic_Practice/NestedMultiCatch.java)): Write a nested try block where an inner NumberFormatException propagates to an outer multi-catch block.
- **4.5 throw vs throws** ([`ThrowVsThrows.java`](Topic_Practice/ThrowVsThrows.java)): Write validateAge(int age) declaring throws Exception and using throw new Exception(...) inside its body.
- **4.6 Custom Exceptions** ([`CustomExDemo.java`](Topic_Practice/CustomExDemo.java)): Create a checked InvalidMarksException storing the invalid score and catch it in main.
- **4.7 Try-with-Resources** ([`TwrDemo.java`](Topic_Practice/TwrDemo.java)): Implement AutoCloseable on a DbConn class and verify close() runs automatically even when an exception occurs inside try.
- **4.8 Exception Propagation and Best Practices** ([`ChainingDemo.java`](Topic_Practice/ChainingDemo.java)): Wrap a low-level parse error in a domain ServiceException preserving the original cause via super(msg, cause).
- **4.9 Collection vs Collections** ([`CollectionsUtilDemo.java`](Topic_Practice/CollectionsUtilDemo.java)): Use Collections.sort, Collections.reverse, and Collections.max on a List<Integer> (Collection interface).
- **4.10 Iterable and Iterator** ([`IteratorSafeRemove.java`](Topic_Practice/IteratorSafeRemove.java)): Safely remove all strings starting with "T" from an ArrayList using Iterator.remove().
- **4.11 List: ArrayList, LinkedList, Vector and Stack** ([`ListsDemo.java`](Topic_Practice/ListsDemo.java)): Use ArrayList for indexed lookup and LinkedList for O(1) addFirst/removeLast operations.
- **4.12 Set: HashSet, LinkedHashSet and TreeSet** ([`SetsDemo.java`](Topic_Practice/SetsDemo.java)): Insert [5, 1, 3, 1] into LinkedHashSet (keeps insertion order) and TreeSet (sorted) and compare outputs.
- **4.13 Queue and Deque: PriorityQueue and ArrayDeque** ([`QueueDequeDemo.java`](Topic_Practice/QueueDequeDemo.java)): Use a max-heap PriorityQueue to poll the largest number and an ArrayDeque as a LIFO stack.
- **4.14 Map: HashMap, LinkedHashMap, TreeMap and Hashtable** ([`MapFreqDemo.java`](Topic_Practice/MapFreqDemo.java)): Count character frequencies of "banana" in a TreeMap using merge(ch, 1, Integer::sum).
- **4.15 Comparable vs Comparator** ([`CompDemo.java`](Topic_Practice/CompDemo.java)): Sort a list of Score(name, pts) objects by pts descending, then name ascending using Comparator chaining.
- **4.16 Fail-Fast vs Fail-Safe (Weakly Consistent) Iterators** ([`WeaklyConsistentDemo.java`](Topic_Practice/WeaklyConsistentDemo.java)): Iterate a CopyOnWriteArrayList while removing an element without triggering ConcurrentModificationException.
- **4.17 Internal Working of HashMap** ([`BucketIndexDemo.java`](Topic_Practice/BucketIndexDemo.java)): Compute a HashMap's Java-style spread hash and bucket index (n - 1) & hash for capacity 16.
- **4.18 Time Complexity of Common Collection Operations** ([`ComplexityCompare.java`](Topic_Practice/ComplexityCompare.java)): Store and print a quick O(1)/O(log n) lookup comparison using HashSet (O(1) avg) vs TreeSet (O(log n)).

**Module 4 Bulk MCQs CSV:** [`Module_04_MCQs.csv`](Module_04_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [Banking Transaction with Nested Exception Handling](https://www.codechef.com/learn/course/advanced-java/AJPCBP/problems/MLRHZM20)** — Solution: [`Class_Lab_Practice/L01_BankingTransactionExceptions.java`](Class_Lab_Practice/L01_BankingTransactionExceptions.java)
- **Lab Q2. [Build Your Own ArrayList](https://www.codechef.com/practice/course/advanced-java/COLLECTIONFW/problems/LIST06)** — Solution: [`Class_Lab_Practice/L02_BuildYourOwnArrayList.java`](Class_Lab_Practice/L02_BuildYourOwnArrayList.java)
- **Lab Q3. [Second Most Frequent Word](https://www.codechef.com/practice/course/advanced-java/MAPCOLL/problems/HASHMAP06)** — Solution: [`Class_Lab_Practice/L03_SecondMostFrequentWord.java`](Class_Lab_Practice/L03_SecondMostFrequentWord.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [Discrepancies in the Voters List](https://www.codechef.com/IARCSJUD/problems/VOTERSDI)** — Solution: [`Home_Practice/Q01_DiscrepanciesInVotersList.java`](Home_Practice/Q01_DiscrepanciesInVotersList.java)
- **Q2. [Sorting Rows of Numbers](https://www.codechef.com/IARCSJUD/problems/SORTROWS)** — Solution: [`Home_Practice/Q02_SortingRowsOfNumbers.java`](Home_Practice/Q02_SortingRowsOfNumbers.java)
- **Q3. [Chef and Vote](https://www.codechef.com/problems/CVOTE)** — Solution: [`Home_Practice/Q03_ChefOfTheYearVote.java`](Home_Practice/Q03_ChefOfTheYearVote.java)
- **Q4. [Chef and Pairing](https://www.codechef.com/problems/CHFPLN)** — Solution: [`Home_Practice/Q04_ChefAndPairing.java`](Home_Practice/Q04_ChefAndPairing.java)
- **Q5. [Distinct Elements](https://www.codechef.com/problems/DISTELE)** — Solution: [`Home_Practice/Q05_DistinctElements.java`](Home_Practice/Q05_DistinctElements.java)
