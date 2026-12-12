// Problem 5.1: Introduction to Generics
// Replace an unsafe raw List with a type-safe List<String> to catch invalid element types at compile time.

import java.util.*;
public class SafeGenerics {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Asha"); // names.add(42) would fail at compile time
        String first = names.get(0); // no cast required
        System.out.println(first);
    }
}
