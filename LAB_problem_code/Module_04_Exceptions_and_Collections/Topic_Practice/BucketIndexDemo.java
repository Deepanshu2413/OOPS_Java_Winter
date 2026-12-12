// Problem 4.17: Internal Working of HashMap
// Compute a HashMap's Java-style spread hash and bucket index (n - 1) & hash for capacity 16.

public class BucketIndexDemo {
    static int bucketIndex(Object key, int capacity) {
        int h = key.hashCode();
        int spread = h ^ (h >>> 16);
        return (capacity - 1) & spread;
    }
    public static void main(String[] args) {
        System.out.println("Bucket for 'Java' (cap=16): " + bucketIndex("Java", 16));
    }
}
