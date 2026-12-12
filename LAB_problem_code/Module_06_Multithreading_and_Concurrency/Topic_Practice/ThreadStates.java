// Problem 6.2: Java Thread Lifecycle and States
// Observe and print Thread.State values NEW, RUNNABLE, and TERMINATED on a single worker thread.

public class ThreadStates {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {});
        System.out.println("1. " + t.getState()); // NEW
        t.start();
        System.out.println("2. " + t.getState()); // RUNNABLE
        t.join();
        System.out.println("3. " + t.getState()); // TERMINATED
    }
}
