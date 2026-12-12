// Problem 6.4: Thread Scheduling and Context Switching
// Demonstrate non-deterministic scheduling vs explicit ordering enforced with join().

public class JoinOrder {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> System.out.println("Step 1 (child)"));
        t.start();
        t.join(); // ensures Step 1 completes before Step 2
        System.out.println("Step 2 (main)");
    }
}
