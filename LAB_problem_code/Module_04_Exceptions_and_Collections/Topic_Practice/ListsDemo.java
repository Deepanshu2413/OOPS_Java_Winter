// Problem 4.11: List: ArrayList, LinkedList, Vector and Stack
// Use ArrayList for indexed lookup and LinkedList for O(1) addFirst/removeLast operations.

import java.util.*;
public class ListsDemo {
    public static void main(String[] args) {
        List<String> arr = new ArrayList<>(List.of("A", "B", "C"));
        LinkedList<Integer> ll = new LinkedList<>();
        ll.addFirst(10); ll.addLast(20); ll.removeFirst();
        System.out.println("ArrayList[1]=" + arr.get(1) + ", LinkedList=" + ll);
    }
}
