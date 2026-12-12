// Problem 6.8: synchronized Methods and Blocks
// Use a small synchronized (this) block only around the critical counter update rather than the whole method.

public class SyncBlockDemo {
    private int count = 0;
    void processAndCount() {
        int work = 10 * 2; // unsynchronized local work
        synchronized (this) { count += work; } // minimal critical section
    }
    public static void main(String[] args) {
        SyncBlockDemo s = new SyncBlockDemo(); s.processAndCount();
        System.out.println("Count: " + s.count);
    }
}
