// Problem 6.5: Thread Priorities
// Set MIN_PRIORITY and MAX_PRIORITY on two threads and inspect their configured priority values.

public class PriorityDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread low = new Thread(() -> {}, "low"); low.setPriority(Thread.MIN_PRIORITY);
        Thread high = new Thread(() -> {}, "high"); high.setPriority(Thread.MAX_PRIORITY);
        System.out.println(low.getPriority() + " vs " + high.getPriority());
    }
}
