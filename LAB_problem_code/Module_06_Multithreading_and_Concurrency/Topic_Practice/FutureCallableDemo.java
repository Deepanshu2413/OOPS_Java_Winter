// Problem 6.16: Future and Callable
// Submit a Callable<Integer> returning 21 * 2 and retrieve the result with Future.get().

import java.util.concurrent.*;
public class FutureCallableDemo {
    public static void main(String[] args) throws Exception {
        ExecutorService ex = Executors.newSingleThreadExecutor();
        Future<Integer> f = ex.submit(() -> 21 * 2);
        System.out.println("Callable result: " + f.get());
        ex.shutdown();
    }
}
