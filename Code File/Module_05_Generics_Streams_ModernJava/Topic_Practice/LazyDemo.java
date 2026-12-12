// Problem 5.12: Lazy Evaluation
// Show with peek() that findFirst() stops evaluating stream elements right after the first even number is found.

import java.util.stream.Stream;
public class LazyDemo {
    public static void main(String[] args) {
        Stream.of(1, 3, 4, 6).peek(n -> System.out.print(n + " "))
                .filter(n -> n % 2 == 0).findFirst(); // prints: 1 3 4
    }
}
