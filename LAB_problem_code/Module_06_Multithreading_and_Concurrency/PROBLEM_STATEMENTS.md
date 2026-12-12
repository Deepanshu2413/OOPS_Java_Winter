# Module 6: Multithreading and Concurrency in Java — Lab Problem Statements

---

## Lab 1: Thread Lifecycle, Race Condition Fixes & Producer-Consumer Buffer
**File:** `Lab01_ThreadsSyncAndProducerConsumer.java`  
**Topics Covered:** `Thread.State` (`NEW`, `RUNNABLE`, `TERMINATED`), `Runnable` vs `Thread`, `join()`, race condition (`count++`), fixes using `synchronized`, `AtomicInteger`, `volatile` stop flag, and Producer-Consumer via `wait()`/`notifyAll()` + `BlockingQueue`.

### Problem Statement
Build a concurrency lab suite that observes Java thread states, exposes a classic `count++` race condition, fixes it using synchronization and CAS atomics, and implements a bounded Producer-Consumer pipeline.

### Requirements
1. **Thread States:** Create a `Thread`, print `getState()` (`NEW`), start it (`RUNNABLE`), join it, and print `getState()` (`TERMINATED`).
2. **Race Condition & Fixes:**
   - Run 4 threads each incrementing an unsynchronized `int` counter `25,000` times (expected `100,000`, often less).
   - Repeat with a `synchronized` counter and an `AtomicInteger` counter, verifying both yield exact `100,000`.
3. **`volatile` Visibility Flag:** Run a background worker loop controlled by a `private volatile boolean running = true` flag and cleanly stop it from `main`.
4. **Producer-Consumer:**
   - Implement a single-slot or bounded buffer using `synchronized`, `while (condition) wait()`, and `notifyAll()` (as well as `ArrayBlockingQueue` for modern usage) to transfer 10 items between a Producer and Consumer thread without loss.

### Expected Output
Displays `NEW -> RUNNABLE -> TERMINATED` state transitions, unsafe vs safe counter totals (`100000`), clean `volatile` worker stop, and ordered Producer-Consumer logs.

---

## Lab 2: Deadlock Prevention & `ReentrantLock` Bank Transfer Engine
**File:** `Lab02_DeadlockPreventionAndReentrantLock.java`  
**Topics Covered:** Coffman deadlock conditions, global lock ordering prevention, `ReentrantLock` (`lock()`, `tryLock(timeout, unit)`, `finally { unlock(); }`), and `ConcurrentHashMap` atomic updates (`merge`).

### Problem Statement
Design a high-concurrency Bank Transfer engine where multiple worker threads transfer funds simultaneously between shared accounts without deadlocking or corrupting balances.

### Requirements
1. Model `Account` with `id`, `balance`, and a `ReentrantLock`.
2. **Strategy A — Global Lock Ordering:** Acquire account locks in ascending `id` order (`first = a.id < b.id ? a : b`) so circular wait is impossible.
3. **Strategy B — `ReentrantLock.tryLock(timeout)`:** Attempt to acquire both locks with a short timeout; if the second lock fails, release the first lock in `finally` and retry cleanly.
4. Track completed transfer counts per account using `ConcurrentHashMap<Integer, Integer>` and atomic `merge(id, 1, Integer::sum)`.
5. Run 100 concurrent transfers in opposite directions (`A -> B` and `B -> A`) and verify **conservation of total money** (`totalBefore == totalAfter`).

### Expected Output
Confirms all transfers complete with zero deadlocks, prints per-account transfer counts from `ConcurrentHashMap`, and verifies total bank balance invariance.

---

## Lab 3: `ExecutorService`, `CompletableFuture` Pipeline & Java 21 Virtual Threads
**File:** `Lab03_ExecutorsCompletableFutureAndVirtualThreads.java`  
**Topics Covered:** `ExecutorService` (`newFixedThreadPool`, `shutdown`, `awaitTermination`), `Callable` & `Future` (`invokeAll`), `CompletableFuture` (`supplyAsync`, `thenApply`, `thenCombine`, `exceptionally`), and Java 21 Virtual Threads (`Executors.newVirtualThreadPerTaskExecutor()`).

### Problem Statement
Implement an asynchronous E-Commerce Order Enrichment & Batch Compute service combining classic thread pools, non-blocking `CompletableFuture` composition, and Java 21 Virtual Threads.

### Requirements
1. **Parallel Array Sum (`ExecutorService` + `Callable` + `Future`):**
   - Split `1..10_000` into 4 chunks, submit `Callable<Long>` tasks via `invokeAll()`, aggregate `Future.get()`, and shut down the pool cleanly.
2. **Non-Blocking Async Pipeline (`CompletableFuture`):**
   - Run `fetchBasePriceAsync` and `fetchDiscountRateAsync` concurrently using `supplyAsync` on a custom `ExecutorService`.
   - Combine them via `thenCombine`, format via `thenApply`, and handle simulated failure gracefully using `.exceptionally(...)`.
3. **Virtual Threads (Java 21):**
   - Launch `1,000` lightweight I/O tasks (`Thread.sleep(20)`) using `Executors.newVirtualThreadPerTaskExecutor()` inside `try-with-resources`, summing completed task counts via `AtomicInteger`.

### Expected Output
Prints parallel `Callable` sum (`50005000`), `CompletableFuture` enriched order summary + fallback error handling, and completion stats for `1,000` virtual threads.

