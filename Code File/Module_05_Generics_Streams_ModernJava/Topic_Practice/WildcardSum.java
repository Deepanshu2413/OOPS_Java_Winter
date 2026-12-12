// Problem 5.4: Wildcards: ?, extends and super
// Write a method double sum(List<? extends Number> nums) and test it with both List<Integer> and List<Double>.

import java.util.List;
public class WildcardSum {
    static double sum(List<? extends Number> nums) {
        double s = 0; for (Number n : nums) s += n.doubleValue(); return s;
    }
    public static void main(String[] args) {
        System.out.println(sum(List.of(1, 2, 3)) + " | " + sum(List.of(1.5, 2.5)));
    }
}
