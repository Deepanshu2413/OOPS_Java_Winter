// Problem 4.10: Iterable and Iterator
// Safely remove all strings starting with "T" from an ArrayList using Iterator.remove().

import java.util.*;
public class IteratorSafeRemove {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("Java", "Test1", "OOP", "Test2"));
        Iterator<String> it = list.iterator();
        while (it.hasNext()) { if (it.next().startsWith("T")) it.remove(); }
        System.out.println(list);
    }
}
