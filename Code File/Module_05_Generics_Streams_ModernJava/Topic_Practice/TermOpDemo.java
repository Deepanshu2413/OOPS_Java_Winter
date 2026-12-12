// Problem 5.11: Intermediate vs Terminal Operations
// Demonstrate reduce() (terminal) computing the product of [2, 3, 4] after a filter() intermediate step.

import java.util.List;
public class TermOpDemo {
    public static void main(String[] args) {
        int prod = List.of(1, 2, 3, 4).stream().filter(n -> n > 1).reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + prod);
    }
}
