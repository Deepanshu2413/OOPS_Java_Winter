// Problem 6.14: Executor Framework
// Submit two Runnable jobs to an ExecutorService and shut it down cleanly with awaitTermination.

import java.util.concurrent.*;
public class ExecutorIntro {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService ex = Executors.newSingleThreadExecutor();
        ex.execute(() -> System.out.println("Task 1"));
        ex.execute(() -> System.out.println("Task 2"));
        ex.shutdown(); ex.awaitTermination(5, TimeUnit.SECONDS);
    }
}
