// Problem 6.11: Atomic Classes
// Use AtomicInteger.compareAndSet and incrementAndGet for lock-free thread-safe updates.

import java.util.concurrent.atomic.AtomicInteger;
public class AtomicDemo {
    public static void main(String[] args) {
        AtomicInteger ai = new AtomicInteger(5);
        boolean swapped = ai.compareAndSet(5, 10);
        System.out.println("CAS(5->10): " + swapped + ", next: " + ai.incrementAndGet());
    }
}
