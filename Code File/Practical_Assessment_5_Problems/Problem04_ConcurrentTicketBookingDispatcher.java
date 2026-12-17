import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Practical Problem 4: Concurrent Ticket Booking & Producer-Consumer Job Dispatcher
 * Modules Covered: 6, 9, 10 (Threads, Race Condition Fixes, BlockingQueue, Deadlock Prevention, ExecutorService, CompletableFuture)
 */
public class Problem04_ConcurrentTicketBookingDispatcher {

    public record BookingRequest(String requestId, String eventCode, int seats, boolean poisonPill) {
        static BookingRequest poison() {
            return new BookingRequest("POISON", "", 0, true);
        }
    }

    public static class WalletAccount {
        private final int id;
        private double balance;
        private final ReentrantLock lock = new ReentrantLock();

        public WalletAccount(int id, double initialBalance) {
            this.id = id;
            this.balance = initialBalance;
        }

        public int getId() { return id; }
        public double getBalance() { return balance; }
    }

    // Deadlock-free transfer using deterministic ascending lock ordering
    public static boolean transferSafely(WalletAccount from, WalletAccount to, double amount) {
        if (from.getId() == to.getId()) return false;
        WalletAccount first = from.getId() < to.getId() ? from : to;
        WalletAccount second = from.getId() < to.getId() ? to : from;

        first.lock.lock();
        try {
            second.lock.lock();
            try {
                if (from.balance < amount) return false;
                from.balance -= amount;
                to.balance += amount;
                return true;
            } finally {
                second.lock.unlock();
            }
        } finally {
            first.lock.unlock();
        }
    }

    public static class SeatInventory {
        private final ConcurrentHashMap<String, Integer> eventSeats = new ConcurrentHashMap<>();
        private final ReentrantLock bookingLock = new ReentrantLock();

        public SeatInventory(String eventCode, int totalSeats) {
            eventSeats.put(eventCode, totalSeats);
        }

        public boolean reserveSeats(String eventCode, int requested) {
            bookingLock.lock();
            try {
                int avail = eventSeats.getOrDefault(eventCode, 0);
                if (requested <= 0 || avail < requested) {
                    return false;
                }
                eventSeats.put(eventCode, avail - requested);
                return true;
            } finally {
                bookingLock.unlock();
            }
        }

        public int getRemainingSeats(String eventCode) {
            return eventSeats.getOrDefault(eventCode, 0);
        }
    }

    public static void main(String[] args) throws Exception {
        final int INITIAL_SEATS = 10;
        final String EVENT = "CONCERT_A";
        final int WORKERS = 4;
        final int TOTAL_REQUESTS = 25;

        SeatInventory inventory = new SeatInventory(EVENT, INITIAL_SEATS);
        BlockingQueue<BookingRequest> queue = new ArrayBlockingQueue<>(8);
        AtomicInteger confirmedSeats = new AtomicInteger(0);
        AtomicInteger rejectedRequests = new AtomicInteger(0);
        List<CompletableFuture<String>> notifications = new ArrayList<>();

        ExecutorService pool = Executors.newFixedThreadPool(WORKERS);
        for (int w = 0; w < WORKERS; w++) {
            pool.submit(() -> {
                try {
                    while (true) {
                        BookingRequest req = queue.take();
                        if (req.poisonPill()) break;
                        boolean ok = inventory.reserveSeats(req.eventCode(), req.seats());
                        if (ok) {
                            confirmedSeats.addAndGet(req.seats());
                            CompletableFuture<String> fut = CompletableFuture
                                    .supplyAsync(() -> "CONFIRMED:" + req.requestId() + "(" + req.seats() + ")")
                                    .thenApply(String::toUpperCase);
                            synchronized (notifications) {
                                notifications.add(fut);
                            }
                        } else {
                            rejectedRequests.incrementAndGet();
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // Producer thread enqueues 25 concurrent-sized booking requests + poison pills
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= TOTAL_REQUESTS; i++) {
                    int seatNeed = (i % 2 == 0) ? 2 : 1;
                    queue.put(new BookingRequest("REQ-" + i, EVENT, seatNeed, false));
                }
                for (int w = 0; w < WORKERS; w++) {
                    queue.put(BookingRequest.poison());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        producer.start();
        producer.join();

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        CompletableFuture.allOf(notifications.toArray(CompletableFuture[]::new)).join();

        // Deadlock-free concurrent wallet transfers preserving total balance invariant
        WalletAccount accA = new WalletAccount(1, 5000.0);
        WalletAccount accB = new WalletAccount(2, 5000.0);
        ExecutorService transferPool = Executors.newFixedThreadPool(4);
        for (int i = 0; i < 50; i++) {
            final boolean aToB = (i % 2 == 0);
            transferPool.submit(() -> transferSafely(aToB ? accA : accB, aToB ? accB : accA, 100.0));
        }
        transferPool.shutdown();
        transferPool.awaitTermination(5, TimeUnit.SECONDS);

        int remaining = inventory.getRemainingSeats(EVENT);
        double totalWalletBalance = accA.getBalance() + accB.getBalance();

        System.out.println("=== CONCURRENT BOOKING & TRANSFER SUMMARY ===");
        System.out.println("Initial Seats: " + INITIAL_SEATS + " | Confirmed Seats: " + confirmedSeats.get()
                + " | Remaining: " + remaining + " | Rejected Requests: " + rejectedRequests.get());
        System.out.println("Async Notifications Sent: " + notifications.size());
        System.out.printf("Wallet Invariant Total (expected 10000.00): %.2f%n", totalWalletBalance);

        assert confirmedSeats.get() + remaining == INITIAL_SEATS : "Seat invariant violated!";
        assert remaining >= 0 : "Oversold seats!";
        assert Math.abs(totalWalletBalance - 10000.0) < 0.01 : "Wallet invariant violated!";
        System.out.println("ALL ASSERTIONS PASSED.");
    }
}

