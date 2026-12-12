import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Lab01_ThreadsSyncAndProducerConsumer {

    static class UnsafeCounter {
        int count = 0;
        void inc() { count++; }
    }

    static class SyncCounter {
        private int count = 0;
        private final Object lock = new Object();
        void inc() { synchronized (lock) { count++; } }
        int get() { synchronized (lock) { return count; } }
    }

    static class VolatileWorker implements Runnable {
        private volatile boolean running = true;
        long cycles = 0;

        void stop() { running = false; }

        @Override
        public void run() {
            while (running) {
                cycles++;
            }
        }
    }

    static class WaitNotifyBuffer {
        private int value;
        private boolean hasValue = false;

        synchronized void put(int v) throws InterruptedException {
            while (hasValue) {
                wait();
            }
            value = v;
            hasValue = true;
            notifyAll();
        }

        synchronized int take() throws InterruptedException {
            while (!hasValue) {
                wait();
            }
            hasValue = false;
            notifyAll();
            return value;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Thread Lifecycle States ===");
        Thread lifeThread = new Thread(() -> {
            try { Thread.sleep(30); } catch (InterruptedException ignored) {}
        }, "lifecycle-worker");
        System.out.println("Before start: " + lifeThread.getState());
        lifeThread.start();
        System.out.println("After start : " + lifeThread.getState());
        lifeThread.join();
        System.out.println("After join  : " + lifeThread.getState());

        System.out.println("\n=== 2. Race Condition vs Synchronized vs AtomicInteger ===");
        UnsafeCounter unsafe = new UnsafeCounter();
        SyncCounter sync = new SyncCounter();
        AtomicInteger atomic = new AtomicInteger(0);

        Thread[] workers = new Thread[4];
        for (int t = 0; t < workers.length; t++) {
            workers[t] = new Thread(() -> {
                for (int i = 0; i < 25_000; i++) {
                    unsafe.inc();
                    sync.inc();
                    atomic.incrementAndGet();
                }
            });
            workers[t].start();
        }
        for (Thread w : workers) w.join();

        System.out.println("Expected     : 100000");
        System.out.println("Unsafe count : " + unsafe.count + " (race condition)");
        System.out.println("Sync count   : " + sync.get());
        System.out.println("Atomic count : " + atomic.get());

        System.out.println("\n=== 3. volatile Visibility Flag ===");
        VolatileWorker vw = new VolatileWorker();
        Thread vt = new Thread(vw);
        vt.start();
        Thread.sleep(15);
        vw.stop();
        vt.join();
        System.out.println("VolatileWorker stopped cleanly after cycles=" + vw.cycles);

        System.out.println("\n=== 4. Producer-Consumer (wait/notifyAll & BlockingQueue) ===");
        WaitNotifyBuffer wnBuf = new WaitNotifyBuffer();
        Thread p1 = new Thread(() -> {
            try { for (int i = 1; i <= 5; i++) wnBuf.put(i); } catch (InterruptedException ignored) {}
        });
        Thread c1 = new Thread(() -> {
            try {
                StringBuilder sb = new StringBuilder("wait/notify consumed: ");
                for (int i = 1; i <= 5; i++) sb.append(wnBuf.take()).append(" ");
                System.out.println(sb);
            } catch (InterruptedException ignored) {}
        });
        p1.start(); c1.start(); p1.join(); c1.join();

        BlockingQueue<Integer> bq = new ArrayBlockingQueue<>(3);
        Thread p2 = new Thread(() -> {
            try { for (int i = 10; i <= 50; i += 10) bq.put(i); } catch (InterruptedException ignored) {}
        });
        Thread c2 = new Thread(() -> {
            try {
                StringBuilder sb = new StringBuilder("BlockingQueue consumed: ");
                for (int i = 0; i < 5; i++) sb.append(bq.take()).append(" ");
                System.out.println(sb);
            } catch (InterruptedException ignored) {}
        });
        p2.start(); c2.start(); p2.join(); c2.join();
    }
}

