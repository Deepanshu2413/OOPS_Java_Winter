// Problem 6.9: Intrinsic Locks and Monitors
// Demonstrate re-entrant monitor locking: a synchronized method calling another synchronized method on the same object.

public class ReentrantMonitor {
    synchronized void outer() { inner(); }
    synchronized void inner() { System.out.println("Re-entered own monitor lock cleanly!"); }
    public static void main(String[] args) { new ReentrantMonitor().outer(); }
}
