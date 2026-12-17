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


---

---

## Topic-Wise Mini Practice Problems (6.1 – 6.21)

- **6.1 Process vs Thread** ([`ProcessThreadInfo.java`](Topic_Practice/ProcessThreadInfo.java)): Print the current JVM process PID alongside the active main thread name and thread group.
- **6.2 Java Thread Lifecycle and States** ([`ThreadStates.java`](Topic_Practice/ThreadStates.java)): Observe and print Thread.State values NEW, RUNNABLE, and TERMINATED on a single worker thread.
- **6.3 Creating Threads** ([`CreateThreads.java`](Topic_Practice/CreateThreads.java)): Create and run two threads: one implementing Runnable and one via a lambda expression, joining both.
- **6.4 Thread Scheduling and Context Switching** ([`JoinOrder.java`](Topic_Practice/JoinOrder.java)): Demonstrate non-deterministic scheduling vs explicit ordering enforced with join().
- **6.5 Thread Priorities** ([`PriorityDemo.java`](Topic_Practice/PriorityDemo.java)): Set MIN_PRIORITY and MAX_PRIORITY on two threads and inspect their configured priority values.
- **6.6 Synchronization and Shared Resources** ([`SharedSync.java`](Topic_Practice/SharedSync.java)): Protect a shared BankVault balance variable using a private lock object across two deposit threads.
- **6.7 Race Conditions** ([`RaceDemo.java`](Topic_Practice/RaceDemo.java)): Show a race condition when two threads increment an unsynchronized counter 50,000 times each.
- **6.8 synchronized Methods and Blocks** ([`SyncBlockDemo.java`](Topic_Practice/SyncBlockDemo.java)): Use a small synchronized (this) block only around the critical counter update rather than the whole method.
- **6.9 Intrinsic Locks and Monitors** ([`ReentrantMonitor.java`](Topic_Practice/ReentrantMonitor.java)): Demonstrate re-entrant monitor locking: a synchronized method calling another synchronized method on the same object.
- **6.10 volatile Keyword and Visibility** ([`VolatileStop.java`](Topic_Practice/VolatileStop.java)): Use a volatile boolean active flag so a main-thread update stops a background worker loop immediately.
- **6.11 Atomic Classes** ([`AtomicDemo.java`](Topic_Practice/AtomicDemo.java)): Use AtomicInteger.compareAndSet and incrementAndGet for lock-free thread-safe updates.
- **6.12 wait(), notify() and notifyAll()** ([`SignalBox.java`](Topic_Practice/SignalBox.java)): Implement a one-message SignalBox where a consumer waits using while (!ready) wait() until producer calls notifyAll().
- **6.13 Deadlocks and Thread Starvation** ([`LockOrdering.java`](Topic_Practice/LockOrdering.java)): Prevent circular-wait deadlock between two resource objects by always locking in ascending hash/ID order.
- **6.14 Executor Framework** ([`ExecutorIntro.java`](Topic_Practice/ExecutorIntro.java)): Submit two Runnable jobs to an ExecutorService and shut it down cleanly with awaitTermination.
- **6.15 Thread Pools and ExecutorService** ([`FixedPoolDemo.java`](Topic_Practice/FixedPoolDemo.java)): Run 6 tasks across a fixed thread pool of size 2 and print which pool thread executes each task.
- **6.16 Future and Callable** ([`FutureCallableDemo.java`](Topic_Practice/FutureCallableDemo.java)): Submit a Callable<Integer> returning 21 * 2 and retrieve the result with Future.get().
- **6.17 CompletableFuture Fundamentals** ([`CfDemo.java`](Topic_Practice/CfDemo.java)): Chain supplyAsync -> thenApply -> exceptionally in a non-blocking CompletableFuture pipeline.
- **6.18 Concurrent Collections** ([`ConcurrentCollDemo.java`](Topic_Practice/ConcurrentCollDemo.java)): Atomically update word counts in a ConcurrentHashMap using merge() and consume items with ArrayBlockingQueue.
- **6.19 Locks and ReentrantLock** ([`TryLockDemo.java`](Topic_Practice/TryLockDemo.java)): Use ReentrantLock.tryLock() with a try-finally block to guarantee the lock is always released.
- **6.20 Java Memory Model and Happens-Before** ([`HappensBeforeJoin.java`](Topic_Practice/HappensBeforeJoin.java)): Demonstrate the Thread.join() happens-before rule guaranteeing main sees writes performed inside the worker thread.
- **6.21 Virtual Threads (Java 21)** ([`VirtualThreadMini.java`](Topic_Practice/VirtualThreadMini.java)): Spawn 100 Java 21 virtual threads using Executors.newVirtualThreadPerTaskExecutor().

**Module 6 Bulk MCQs CSV:** [`Module_06_MCQs.csv`](Module_06_MCQs.csv)

---

## Class Lab Practice Problems (CodeChef — 3 Problems)

- **Lab Q1. [Bounded Producer-Consumer System](https://www.codechef.com/practice/course/advanced-java/MULTTHREAD/problems/PRODCONS)** — Solution: [`Class_Lab_Practice/L01_BoundedProducerConsumer.java`](Class_Lab_Practice/L01_BoundedProducerConsumer.java)
- **Lab Q2. [Concurrent Ticket Booking](https://www.codechef.com/practice/course/advanced-java/MULTTHREAD/problems/RACECOND)** — Solution: [`Class_Lab_Practice/L02_ConcurrentTicketBooking.java`](Class_Lab_Practice/L02_ConcurrentTicketBooking.java)
- **Lab Q3. [Coordinated Odd-Even Number Printing](https://www.codechef.com/practice/course/advanced-java/MULTTHREAD/problems/RACECONDLAB2)** — Solution: [`Class_Lab_Practice/L03_CoordinatedOddEvenPrinting.java`](Class_Lab_Practice/L03_CoordinatedOddEvenPrinting.java)

---

## Home Practice Coding Problems (CodeChef — 5 Problems)

- **Q1. [Drone Fleet Energy Management](https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND02J)** — Solution: [`Home_Practice/Q01_DroneFleetEnergy.java`](Home_Practice/Q01_DroneFleetEnergy.java)
- **Q2. [Employee Payroll Management System](https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO10)** — Solution: [`Home_Practice/Q02_EmployeePayrollSystem.java`](Home_Practice/Q02_EmployeePayrollSystem.java)
- **Q3. [Transportation Dispatch System](https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO13)** — Solution: [`Home_Practice/Q03_TransportationDispatchSystem.java`](Home_Practice/Q03_TransportationDispatchSystem.java)
- **Q4. [Chef and Dine](https://www.codechef.com/problems/CHEFDINE)** — Solution: [`Home_Practice/Q04_ChefAndDine.java`](Home_Practice/Q04_ChefAndDine.java)
- **Q5. [Chef and String](https://www.codechef.com/problems/CHEFSTLT)** — Solution: [`Home_Practice/Q05_ChefAndTwoStrings.java`](Home_Practice/Q05_ChefAndTwoStrings.java)
