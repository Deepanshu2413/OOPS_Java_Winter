// Problem 6.7: Race Conditions
// Show a race condition when two threads increment an unsynchronized counter 50,000 times each.

public class RaceDemo {
    static int count = 0;
    public static void main(String[] args) throws InterruptedException {
        Runnable r = () -> { for (int i = 0; i < 50_000; i++) count++; };
        Thread t1 = new Thread(r), t2 = new Thread(r);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Expected 100000, observed (often <100000): " + count);
    }
}
