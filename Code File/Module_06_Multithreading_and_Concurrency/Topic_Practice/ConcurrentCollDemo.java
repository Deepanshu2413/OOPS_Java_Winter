// Problem 6.18: Concurrent Collections
// Atomically update word counts in a ConcurrentHashMap using merge() and consume items with ArrayBlockingQueue.

import java.util.concurrent.*;
public class ConcurrentCollDemo {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.merge("hits", 1, Integer::sum);
        BlockingQueue<String> q = new ArrayBlockingQueue<>(2); q.put("event-1");
        System.out.println("Map=" + map + ", Queue take=" + q.take());
    }
}
