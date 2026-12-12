import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class Lab03_MapsAndHashCollisions {

    static class LRUCache<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;

        LRUCache(int capacity) {
            super(16, 0.75f, true); // access-order = true
            this.capacity = capacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > capacity;
        }
    }

    static class CollidingKey {
        final int id;

        CollidingKey(int id) {
            this.id = id;
        }

        @Override
        public int hashCode() {
            return 42; // Force all instances into the same HashMap bucket
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof CollidingKey other && this.id == other.id;
        }

        @Override
        public String toString() {
            return "Key-" + id;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Sorted Word Frequency (TreeMap + merge) ===");
        String text = "Java collections make Java fast, clean, and Java collections scale.";
        Map<String, Integer> freq = new TreeMap<>();
        for (String word : text.toLowerCase().split("\\W+")) {
            if (!word.isEmpty()) {
                freq.merge(word, 1, Integer::sum);
            }
        }
        System.out.println("Word frequencies: " + freq);
        System.out.println("Missing word count: " + freq.getOrDefault("python", 0));

        System.out.println("\n=== 2. Access-Order LRU Cache (cap=3) ===");
        LRUCache<String, String> cache = new LRUCache<>(3);
        cache.put("A", "Alpha");
        cache.put("B", "Beta");
        cache.put("C", "Gamma");
        cache.get("A"); // touches A, making B the eldest
        cache.put("D", "Delta"); // evicts B
        System.out.println("LRU Cache contents after accessing A & adding D: " + cache.keySet());

        System.out.println("\n=== 3. HashMap Collision Bucket Integrity ===");
        Map<CollidingKey, String> collisionMap = new HashMap<>();
        for (int i = 1; i <= 10; i++) {
            collisionMap.put(new CollidingKey(i), "Val-" + i);
        }
        boolean allFound = true;
        for (int i = 1; i <= 10; i++) {
            if (!Objects.equals(collisionMap.get(new CollidingKey(i)), "Val-" + i)) {
                allFound = false;
            }
        }
        System.out.println("All 10 colliding keys resolved correctly: " + allFound + " (size=" + collisionMap.size() + ")");

        System.out.println("\n=== 4. Fail-Fast vs Weakly Consistent Iterator ===");
        List<Integer> failFast = new ArrayList<>(List.of(1, 2, 3));
        try {
            for (Integer n : failFast) {
                if (n == 2) {
                    failFast.remove(n);
                }
            }
        } catch (ConcurrentModificationException ex) {
            System.out.println("ArrayList threw ConcurrentModificationException as expected.");
        }

        List<Integer> safeList = new CopyOnWriteArrayList<>(List.of(1, 2, 3));
        for (Integer n : safeList) {
            if (n == 2) {
                safeList.remove(n);
            }
        }
        System.out.println("CopyOnWriteArrayList after in-loop removal: " + safeList);
    }
}

