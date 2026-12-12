// Problem 5.15: Parallel Streams and Their Limitations
// Count multiples of 7 in 1..1_000_000 using IntStream.rangeClosed(...).parallel() without shared mutable state.

import java.util.stream.IntStream;
public class ParallelCount {
    public static void main(String[] args) {
        long count = IntStream.rangeClosed(1, 1_000_000).parallel().filter(n -> n % 7 == 0).count();
        System.out.println("Multiples of 7: " + count);
    }
}
