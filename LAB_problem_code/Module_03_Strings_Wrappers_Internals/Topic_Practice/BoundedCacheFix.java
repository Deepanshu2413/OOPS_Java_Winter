// Problem 3.16: Memory Leaks in Java Applications
// Fix an unbounded static Map cache leak by using a bounded LinkedHashMap (capacity 3) that evicts the oldest entry automatically.

import java.util.*;
public class BoundedCacheFix {
    private static final Map<Integer, String> CACHE = new LinkedHashMap<>(16, 0.75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<Integer, String> e) { return size() > 3; }
    };
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) CACHE.put(i, "V" + i);
        System.out.println("Bounded cache keys (no leak): " + CACHE.keySet());
    }
}
