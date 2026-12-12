// Problem 4.12: Set: HashSet, LinkedHashSet and TreeSet
// Insert [5, 1, 3, 1] into LinkedHashSet (keeps insertion order) and TreeSet (sorted) and compare outputs.

import java.util.*;
public class SetsDemo {
    public static void main(String[] args) {
        List<Integer> data = List.of(5, 1, 3, 1);
        System.out.println("LinkedHashSet: " + new LinkedHashSet<>(data));
        System.out.println("TreeSet      : " + new TreeSet<>(data));
    }
}
