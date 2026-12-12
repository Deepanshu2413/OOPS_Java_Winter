// Problem 10.7: Multithreading Coding Problems
// Increment a shared AtomicInteger counter across 100 submitted tasks in a fixed thread pool.

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
public class ThreadPoolCounter {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger cnt = new AtomicInteger();
        ExecutorService ex = Executors.newFixedThreadPool(4);
        for (int i = 0; i < 100; i++) ex.submit(cnt::incrementAndGet);
        ex.shutdown(); ex.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("Final count: " + cnt.get());
    }
}
