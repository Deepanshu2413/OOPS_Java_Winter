import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class Lab03_ExecutorsCompletableFutureAndVirtualThreads {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("=== 1. Parallel Sum via ExecutorService + Callable + Future ===");
        int[] data = IntStream.rangeClosed(1, 10_000).toArray();
        ExecutorService pool = Executors.newFixedThreadPool(4);

        List<Callable<Long>> tasks = new ArrayList<>();
        int chunk = 2500;
        for (int i = 0; i < 4; i++) {
            final int from = i * chunk;
            final int to = from + chunk;
            tasks.add(() -> {
                long sum = 0;
                for (int k = from; k < to; k++) sum += data[k];
                return sum;
            });
        }

        long total = 0;
        for (Future<Long> f : pool.invokeAll(tasks)) {
            total += f.get();
        }
        System.out.println("Parallel sum 1..10000 = " + total);

        System.out.println("\n=== 2. CompletableFuture Async Enrichment Pipeline ===");
        CompletableFuture<Double> priceFuture = CompletableFuture.supplyAsync(() -> 2000.0, pool);
        CompletableFuture<Double> discountFuture = CompletableFuture.supplyAsync(() -> 0.15, pool);

        CompletableFuture<String> invoiceFuture = priceFuture
                .thenCombine(discountFuture, (price, disc) -> price * (1.0 - disc))
                .thenApply(finalAmt -> String.format("Final Payable: INR %.2f", finalAmt));
        System.out.println(invoiceFuture.join());

        CompletableFuture<String> faultTolerant = CompletableFuture
                .<String>supplyAsync(() -> { throw new IllegalStateException("Pricing service timeout"); }, pool)
                .exceptionally(ex -> "Fallback price applied due to: " + ex.getCause().getMessage());
        System.out.println(faultTolerant.join());

        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("\n=== 3. Java 21 Virtual Threads ===");
        AtomicInteger completed = new AtomicInteger();
        long start = System.currentTimeMillis();
        try (var vtExecutor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 1000; i++) {
                vtExecutor.submit(() -> {
                    Thread.sleep(20);
                    completed.incrementAndGet();
                    return null;
                });
            }
        } // auto-closes and awaits all virtual threads
        long elapsed = System.currentTimeMillis() - start;
        System.out.printf("Completed %d virtual-thread I/O tasks in %d ms%n", completed.get(), elapsed);
    }
}

