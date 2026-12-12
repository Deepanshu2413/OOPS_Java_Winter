// Problem 6.20: Java Memory Model and Happens-Before
// Demonstrate the Thread.join() happens-before rule guaranteeing main sees writes performed inside the worker thread.

public class HappensBeforeJoin {
    static int sharedResult = 0;
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> sharedResult = 42);
        t.start();
        t.join(); // establishes happens-before edge
        System.out.println("Visible after join: " + sharedResult);
    }
}
