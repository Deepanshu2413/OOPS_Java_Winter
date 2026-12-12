import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Lab01_PlacementCollectionsProblems {

    static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer partnerIdx = seen.get(target - nums[i]);
            if (partnerIdx != null) {
                return new int[]{partnerIdx, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    static Collection<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String w : words) {
            char[] chars = w.toCharArray();
            Arrays.sort(chars);
            groups.computeIfAbsent(new String(chars), k -> new ArrayList<>()).add(w);
        }
        return groups.values();
    }

    static List<Integer> topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int n : nums) {
            counts.merge(n, 1, Integer::sum);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>(Map.Entry.comparingByValue());
        for (var entry : counts.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        List<Integer> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            result.add(minHeap.poll().getKey());
        }
        Collections.reverse(result);
        return result;
    }

    static char firstUniqueChar(String s) {
        if (s == null || s.isEmpty()) return '\0';
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            freq.merge(c, 1, Integer::sum);
        }
        for (var e : freq.entrySet()) {
            if (e.getValue() == 1) return e.getKey();
        }
        return '\0';
    }

    static class LRUCache<K, V> extends LinkedHashMap<K, V> {
        private final int capacity;

        LRUCache(int capacity) {
            super(16, 0.75f, true);
            this.capacity = capacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > capacity;
        }
    }

    public static void main(String[] args) {
        System.out.println("1. Two Sum [2,7,11,15], target=9 -> "
                + Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));

        System.out.println("2. Group Anagrams -> "
                + groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));

        System.out.println("3. Top 2 Frequent [1,1,1,2,2,3] -> "
                + topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2));

        System.out.println("4. First Unique Char in 'swiss' -> '" + firstUniqueChar("swiss") + "'");
        System.out.println("   First Unique Char in 'aabb'  -> '" + firstUniqueChar("aabb") + "'");

        LRUCache<Integer, String> lru = new LRUCache<>(2);
        lru.put(1, "One");
        lru.put(2, "Two");
        lru.get(1);       // 1 becomes most recently used
        lru.put(3, "Three"); // evicts 2
        System.out.println("5. LRU Cache (cap=2) keys after get(1) & put(3) -> " + lru.keySet());
    }
}

