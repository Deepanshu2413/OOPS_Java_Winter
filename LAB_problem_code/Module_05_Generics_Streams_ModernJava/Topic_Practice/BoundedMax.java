// Problem 5.3: Bounded Type Parameters
// Write a bounded generic method <T extends Number & Comparable<T>> T maxOfTwo(T a, T b).

public class BoundedMax {
    static <T extends Number & Comparable<T>> T maxOfTwo(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }
    public static void main(String[] args) { System.out.println("Max: " + maxOfTwo(42, 99)); }
}
