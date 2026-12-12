// Problem 6.6: Synchronization and Shared Resources
// Protect a shared BankVault balance variable using a private lock object across two deposit threads.

class BankVault {
    private int balance = 0;
    private final Object lock = new Object();
    void add(int amt) { synchronized (lock) { balance += amt; } }
    int get() { synchronized (lock) { return balance; } }
}
public class SharedSync {
    public static void main(String[] args) throws InterruptedException {
        BankVault v = new BankVault();
        Thread a = new Thread(() -> { for (int i = 0; i < 1000; i++) v.add(1); });
        Thread b = new Thread(() -> { for (int i = 0; i < 1000; i++) v.add(1); });
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Exact balance: " + v.get());
    }
}
