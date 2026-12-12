// Problem 6.17: CompletableFuture Fundamentals
// Chain supplyAsync -> thenApply -> exceptionally in a non-blocking CompletableFuture pipeline.

import java.util.concurrent.CompletableFuture;
public class CfDemo {
    public static void main(String[] args) {
        String out = CompletableFuture.supplyAsync(() -> "Java")
                .thenApply(s -> s + " 21")
                .exceptionally(e -> "Fallback")
                .join();
        System.out.println(out);
    }
}
