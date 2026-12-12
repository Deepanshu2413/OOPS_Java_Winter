// Problem 5.9: Built-in Functional Interfaces
// Combine Predicate<Integer> isEven and >10 with .and() and test on 12 and 7.

import java.util.function.Predicate;
public class BuiltinFuncDemo {
    public static void main(String[] args) {
        Predicate<Integer> even = n -> n % 2 == 0;
        Predicate<Integer> gt10 = n -> n > 10;
        System.out.println("12: " + even.and(gt10).test(12) + ", 7: " + even.and(gt10).test(7));
    }
}
