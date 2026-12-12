# Module 6 — Topic-Wise Practice Code (6.1 – 6.21)

| Problem | Topic | File | Problem Statement |
|---|---|---|---|
| 6.1 | Process vs Thread | [ProcessThreadInfo.java](ProcessThreadInfo.java) | Print the current JVM process PID alongside the active main thread name and thread group. |
| 6.2 | Java Thread Lifecycle and States | [ThreadStates.java](ThreadStates.java) | Observe and print Thread.State values NEW, RUNNABLE, and TERMINATED on a single worker thread. |
| 6.3 | Creating Threads | [CreateThreads.java](CreateThreads.java) | Create and run two threads: one implementing Runnable and one via a lambda expression, joining both. |
| 6.4 | Thread Scheduling and Context Switching | [JoinOrder.java](JoinOrder.java) | Demonstrate non-deterministic scheduling vs explicit ordering enforced with join(). |
| 6.5 | Thread Priorities | [PriorityDemo.java](PriorityDemo.java) | Set MIN_PRIORITY and MAX_PRIORITY on two threads and inspect their configured priority values. |
| 6.6 | Synchronization and Shared Resources | [SharedSync.java](SharedSync.java) | Protect a shared BankVault balance variable using a private lock object across two deposit threads. |
| 6.7 | Race Conditions | [RaceDemo.java](RaceDemo.java) | Show a race condition when two threads increment an unsynchronized counter 50,000 times each. |
| 6.8 | synchronized Methods and Blocks | [SyncBlockDemo.java](SyncBlockDemo.java) | Use a small synchronized (this) block only around the critical counter update rather than the whole method. |
| 6.9 | Intrinsic Locks and Monitors | [ReentrantMonitor.java](ReentrantMonitor.java) | Demonstrate re-entrant monitor locking: a synchronized method calling another synchronized method on the same object. |
| 6.10 | volatile Keyword and Visibility | [VolatileStop.java](VolatileStop.java) | Use a volatile boolean active flag so a main-thread update stops a background worker loop immediately. |
| 6.11 | Atomic Classes | [AtomicDemo.java](AtomicDemo.java) | Use AtomicInteger.compareAndSet and incrementAndGet for lock-free thread-safe updates. |
| 6.12 | wait(), notify() and notifyAll() | [SignalBox.java](SignalBox.java) | Implement a one-message SignalBox where a consumer waits using while (!ready) wait() until producer calls notifyAll(). |
| 6.13 | Deadlocks and Thread Starvation | [LockOrdering.java](LockOrdering.java) | Prevent circular-wait deadlock between two resource objects by always locking in ascending hash/ID order. |
| 6.14 | Executor Framework | [ExecutorIntro.java](ExecutorIntro.java) | Submit two Runnable jobs to an ExecutorService and shut it down cleanly with awaitTermination. |
| 6.15 | Thread Pools and ExecutorService | [FixedPoolDemo.java](FixedPoolDemo.java) | Run 6 tasks across a fixed thread pool of size 2 and print which pool thread executes each task. |
| 6.16 | Future and Callable | [FutureCallableDemo.java](FutureCallableDemo.java) | Submit a Callable<Integer> returning 21 * 2 and retrieve the result with Future.get(). |
| 6.17 | CompletableFuture Fundamentals | [CfDemo.java](CfDemo.java) | Chain supplyAsync -> thenApply -> exceptionally in a non-blocking CompletableFuture pipeline. |
| 6.18 | Concurrent Collections | [ConcurrentCollDemo.java](ConcurrentCollDemo.java) | Atomically update word counts in a ConcurrentHashMap using merge() and consume items with ArrayBlockingQueue. |
| 6.19 | Locks and ReentrantLock | [TryLockDemo.java](TryLockDemo.java) | Use ReentrantLock.tryLock() with a try-finally block to guarantee the lock is always released. |
| 6.20 | Java Memory Model and Happens-Before | [HappensBeforeJoin.java](HappensBeforeJoin.java) | Demonstrate the Thread.join() happens-before rule guaranteeing main sees writes performed inside the worker thread. |
| 6.21 | Virtual Threads (Java 21) | [VirtualThreadMini.java](VirtualThreadMini.java) | Spawn 100 Java 21 virtual threads using Executors.newVirtualThreadPerTaskExecutor(). |
