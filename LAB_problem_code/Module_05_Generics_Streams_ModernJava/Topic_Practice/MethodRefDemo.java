// Problem 5.8: Method References
// Convert a List<String> of numbers into List<Integer> using Integer::parseInt and print each via System.out::println.

import java.util.List;
public class MethodRefDemo {
    public static void main(String[] args) {
        List.of("10", "20", "30").stream().map(Integer::parseInt).forEach(System.out::println);
    }
}
