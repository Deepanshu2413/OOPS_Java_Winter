// Problem 6.19: Locks and ReentrantLock
// Use ReentrantLock.tryLock() with a try-finally block to guarantee the lock is always released.

import java.util.concurrent.locks.ReentrantLock;
public class TryLockDemo {
    private static final ReentrantLock lock = new ReentrantLock();
    public static void main(String[] args) {
        if (lock.tryLock()) {
            try { System.out.println("Lock acquired cleanly"); }
            finally { lock.unlock(); }
        }
    }
}
