// Problem 6.15: Thread Pools and ExecutorService
// Run 6 tasks across a fixed thread pool of size 2 and print which pool thread executes each task.

import java.util.concurrent.*;
public class FixedPoolDemo {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        for (int i = 1; i <= 6; i++) {
            int id = i;
            pool.submit(() -> System.out.println("Job " + id + " on " + Thread.currentThread().getName()));
        }
        pool.shutdown(); pool.awaitTermination(5, TimeUnit.SECONDS);
    }
}
