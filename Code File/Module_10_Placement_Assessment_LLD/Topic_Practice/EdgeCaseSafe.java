// Problem 10.9: Assessment Strategy and Tips
// Demonstrate defensive edge-case handling (null, empty array, single element) in a findMax helper.

import java.util.OptionalInt;
public class EdgeCaseSafe {
    static OptionalInt safeMax(int[] arr) {
        if (arr == null || arr.length == 0) return OptionalInt.empty();
        int max = arr[0];
        for (int v : arr) if (v > max) max = v;
        return OptionalInt.of(max);
    }
    public static void main(String[] args) {
        System.out.println("Empty: " + safeMax(new int[0]) + " | Valid: " + safeMax(new int[]{-5, -2}));
    }
}
