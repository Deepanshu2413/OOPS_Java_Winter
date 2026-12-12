// Problem 4.18: Time Complexity of Common Collection Operations
// Store and print a quick O(1)/O(log n) lookup comparison using HashSet (O(1) avg) vs TreeSet (O(log n)).

import java.util.*;
public class ComplexityCompare {
    public static void main(String[] args) {
        Set<Integer> hs = new HashSet<>(List.of(10, 20, 30)); // O(1) avg contains
        TreeSet<Integer> ts = new TreeSet<>(hs);              // O(log n) contains + floor/ceiling
        System.out.println("HashSet has 20: " + hs.contains(20) + ", TreeSet floor(25): " + ts.floor(25));
    }
}
