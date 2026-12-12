// Problem 6.21: Virtual Threads (Java 21)
// Spawn 100 Java 21 virtual threads using Executors.newVirtualThreadPerTaskExecutor().

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
public class VirtualThreadMini {
    public static void main(String[] args) {
        AtomicInteger done = new AtomicInteger();
        try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 100; i++) exec.submit(done::incrementAndGet);
        }
        System.out.println("Virtual tasks completed: " + done.get());
    }
}
