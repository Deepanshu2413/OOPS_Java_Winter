// Problem 4.9: Collection vs Collections
// Use Collections.sort, Collections.reverse, and Collections.max on a List<Integer> (Collection interface).

import java.util.*;
public class CollectionsUtilDemo {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(4, 1, 9, 3));
        Collections.sort(nums);
        System.out.println("Sorted: " + nums + ", Max: " + Collections.max(nums));
    }
}
