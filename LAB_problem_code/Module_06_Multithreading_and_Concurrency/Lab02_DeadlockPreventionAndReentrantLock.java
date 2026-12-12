import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class Lab02_DeadlockPreventionAndReentrantLock {

    static class Account {
        final int id;
        double balance;
        final ReentrantLock lock = new ReentrantLock();

        Account(int id, double balance) {
            this.id = id;
            this.balance = balance;
        }
    }

    static boolean transferOrdered(Account from, Account to, double amount,
                                   ConcurrentHashMap<Integer, Integer> txCounts) {
        if (from.id == to.id) return false;
        Account first = from.id < to.id ? from : to;
        Account second = from.id < to.id ? to : from;

        first.lock.lock();
        try {
            second.lock.lock();
            try {
                if (from.balance < amount) return false;
                from.balance -= amount;
                to.balance += amount;
                txCounts.merge(from.id, 1, Integer::sum);
                txCounts.merge(to.id, 1, Integer::sum);
                return true;
            } finally {
                second.lock.unlock();
            }
        } finally {
            first.lock.unlock();
        }
    }

    static boolean transferWithTryLock(Account from, Account to, double amount,
                                       ConcurrentHashMap<Integer, Integer> txCounts) throws InterruptedException {
        for (int attempt = 0; attempt < 10; attempt++) {
            if (from.lock.tryLock(5, TimeUnit.MILLISECONDS)) {
                try {
                    if (to.lock.tryLock(5, TimeUnit.MILLISECONDS)) {
                        try {
                            if (from.balance < amount) return false;
                            from.balance -= amount;
                            to.balance += amount;
                            txCounts.merge(from.id, 1, Integer::sum);
                            txCounts.merge(to.id, 1, Integer::sum);
                            return true;
                        } finally {
                            to.lock.unlock();
                        }
                    }
                } finally {
                    from.lock.unlock();
                }
            }
            Thread.sleep(1);
        }
        return false;
    }

    public static void main(String[] args) throws InterruptedException {
        Account accA = new Account(1, 50_000.0);
        Account accB = new Account(2, 50_000.0);
        double totalBefore = accA.balance + accB.balance;

        ConcurrentHashMap<Integer, Integer> txCounts = new ConcurrentHashMap<>();
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 50; i++) {
            final boolean useTryLock = (i % 2 == 0);
            threads.add(new Thread(() -> {
                try {
                    if (useTryLock) transferWithTryLock(accA, accB, 100.0, txCounts);
                    else transferOrdered(accA, accB, 100.0, txCounts);
                } catch (InterruptedException ignored) {}
            }));
            threads.add(new Thread(() -> {
                try {
                    if (useTryLock) transferWithTryLock(accB, accA, 100.0, txCounts);
                    else transferOrdered(accB, accA, 100.0, txCounts);
                } catch (InterruptedException ignored) {}
            }));
        }

        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();

        double totalAfter = accA.balance + accB.balance;
        System.out.println("=== Deadlock-Free Bank Transfers ===");
        System.out.printf("Account 1 balance: %.2f | Account 2 balance: %.2f%n", accA.balance, accB.balance);
        System.out.printf("Total before: %.2f | Total after: %.2f (Invariant preserved: %s)%n",
                totalBefore, totalAfter, totalBefore == totalAfter);
        System.out.println("Transfer participation counts (ConcurrentHashMap): " + txCounts);
    }
}

