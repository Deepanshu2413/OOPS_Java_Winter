// Problem 6.10: volatile Keyword and Visibility
// Use a volatile boolean active flag so a main-thread update stops a background worker loop immediately.

public class VolatileStop {
    private static volatile boolean active = true;
    public static void main(String[] args) throws InterruptedException {
        Thread w = new Thread(() -> { while (active) {} System.out.println("Stopped!"); });
        w.start(); Thread.sleep(20); active = false; w.join();
    }
}
