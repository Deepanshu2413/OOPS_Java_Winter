// Problem 6.3: Creating Threads
// Create and run two threads: one implementing Runnable and one via a lambda expression, joining both.

class PrintTask implements Runnable {
    @Override public void run() { System.out.println("Runnable: " + Thread.currentThread().getName()); }
}
public class CreateThreads {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new PrintTask(), "worker-1");
        Thread t2 = new Thread(() -> System.out.println("Lambda: " + Thread.currentThread().getName()), "worker-2");
        t1.start(); t2.start(); t1.join(); t2.join();
    }
}
