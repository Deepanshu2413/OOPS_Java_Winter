# Module 4 — Topic-Wise Practice Code (4.1 – 4.18)

| Problem | Topic | File | Problem Statement |
|---|---|---|---|
| 4.1 | Exception Hierarchy: Throwable, Error and Exception | [ExHierarchy.java](ExHierarchy.java) | Write a method that prints the superclass chain of NullPointerException up to Throwable. |
| 4.2 | Checked vs Unchecked Exceptions | [CheckedVsUnchecked.java](CheckedVsUnchecked.java) | Create one method throwing an unchecked IllegalArgumentException and another declaring checked IOException with throws. |
| 4.3 | try, catch and finally | [TryFinallyReturn.java](TryFinallyReturn.java) | Show that when try returns 10 and finally prints a log message without returning, the caller still receives 10. |
| 4.4 | Multiple Catch Blocks and Nested try | [NestedMultiCatch.java](NestedMultiCatch.java) | Write a nested try block where an inner NumberFormatException propagates to an outer multi-catch block. |
| 4.5 | throw vs throws | [ThrowVsThrows.java](ThrowVsThrows.java) | Write validateAge(int age) declaring throws Exception and using throw new Exception(...) inside its body. |
| 4.6 | Custom Exceptions | [CustomExDemo.java](CustomExDemo.java) | Create a checked InvalidMarksException storing the invalid score and catch it in main. |
| 4.7 | Try-with-Resources | [TwrDemo.java](TwrDemo.java) | Implement AutoCloseable on a DbConn class and verify close() runs automatically even when an exception occurs inside try. |
| 4.8 | Exception Propagation and Best Practices | [ChainingDemo.java](ChainingDemo.java) | Wrap a low-level parse error in a domain ServiceException preserving the original cause via super(msg, cause). |
| 4.9 | Collection vs Collections | [CollectionsUtilDemo.java](CollectionsUtilDemo.java) | Use Collections.sort, Collections.reverse, and Collections.max on a List<Integer> (Collection interface). |
| 4.10 | Iterable and Iterator | [IteratorSafeRemove.java](IteratorSafeRemove.java) | Safely remove all strings starting with "T" from an ArrayList using Iterator.remove(). |
| 4.11 | List: ArrayList, LinkedList, Vector and Stack | [ListsDemo.java](ListsDemo.java) | Use ArrayList for indexed lookup and LinkedList for O(1) addFirst/removeLast operations. |
| 4.12 | Set: HashSet, LinkedHashSet and TreeSet | [SetsDemo.java](SetsDemo.java) | Insert [5, 1, 3, 1] into LinkedHashSet (keeps insertion order) and TreeSet (sorted) and compare outputs. |
| 4.13 | Queue and Deque: PriorityQueue and ArrayDeque | [QueueDequeDemo.java](QueueDequeDemo.java) | Use a max-heap PriorityQueue to poll the largest number and an ArrayDeque as a LIFO stack. |
| 4.14 | Map: HashMap, LinkedHashMap, TreeMap and Hashtable | [MapFreqDemo.java](MapFreqDemo.java) | Count character frequencies of "banana" in a TreeMap using merge(ch, 1, Integer::sum). |
| 4.15 | Comparable vs Comparator | [CompDemo.java](CompDemo.java) | Sort a list of Score(name, pts) objects by pts descending, then name ascending using Comparator chaining. |
| 4.16 | Fail-Fast vs Fail-Safe (Weakly Consistent) Iterators | [WeaklyConsistentDemo.java](WeaklyConsistentDemo.java) | Iterate a CopyOnWriteArrayList while removing an element without triggering ConcurrentModificationException. |
| 4.17 | Internal Working of HashMap | [BucketIndexDemo.java](BucketIndexDemo.java) | Compute a HashMap's Java-style spread hash and bucket index (n - 1) & hash for capacity 16. |
| 4.18 | Time Complexity of Common Collection Operations | [ComplexityCompare.java](ComplexityCompare.java) | Store and print a quick O(1)/O(log n) lookup comparison using HashSet (O(1) avg) vs TreeSet (O(log n)). |
