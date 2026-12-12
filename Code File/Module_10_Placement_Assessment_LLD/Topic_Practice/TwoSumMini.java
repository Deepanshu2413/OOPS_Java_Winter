// Problem 10.5: Collections and HashMap Coding Problems
// Solve Two Sum in O(n) time using a single-pass HashMap<Integer, Integer>.

import java.util.*;
public class TwoSumMini {
    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            Integer j = seen.get(target - a[i]);
            if (j != null) return new int[]{j, i};
            seen.put(a[i], i);
        }
        return new int[0];
    }
    public static void main(String[] args) { System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11}, 9))); }
}
