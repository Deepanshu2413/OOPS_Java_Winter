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

