// Problem 10.3: Debugging Questions
// Fix a ConcurrentModificationException bug when removing strings starting with "a" from a List.

import java.util.*;
public class DebugFix {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("apple", "banana", "avocado"));
        list.removeIf(s -> s.startsWith("a")); // safe fix instead of list.remove() in for-each
        System.out.println(list);
    }
}
