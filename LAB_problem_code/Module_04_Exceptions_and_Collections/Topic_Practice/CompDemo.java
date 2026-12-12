// Problem 4.15: Comparable vs Comparator
// Sort a list of Score(name, pts) objects by pts descending, then name ascending using Comparator chaining.

import java.util.*;
record Score(String name, int pts) {}
public class CompDemo {
    public static void main(String[] args) {
        var list = new ArrayList<>(List.of(new Score("Ravi", 80), new Score("Asha", 80), new Score("Neha", 95)));
        list.sort(Comparator.comparingInt(Score::pts).reversed().thenComparing(Score::name));
        System.out.println(list);
    }
}
