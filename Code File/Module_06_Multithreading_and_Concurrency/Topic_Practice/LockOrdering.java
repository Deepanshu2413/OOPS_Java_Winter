// Problem 6.13: Deadlocks and Thread Starvation
// Prevent circular-wait deadlock between two resource objects by always locking in ascending hash/ID order.

public class LockOrdering {
    static void safeAcquire(Object a, Object b) {
        Object first = System.identityHashCode(a) <= System.identityHashCode(b) ? a : b;
        Object second = (first == a) ? b : a;
        synchronized (first) { synchronized (second) { System.out.println("Acquired both safely"); } }
    }
    public static void main(String[] args) { safeAcquire(new Object(), new Object()); }
}
