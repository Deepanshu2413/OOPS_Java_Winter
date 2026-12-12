// Problem 5.5: Type Erasure
// Verify at runtime that List<String> and List<Double> share the exact same erased Class object.

import java.util.*;
public class ErasureCheck {
    public static void main(String[] args) {
        List<String> a = new ArrayList<>();
        List<Double> b = new ArrayList<>();
        System.out.println("Same erased runtime class: " + (a.getClass() == b.getClass()));
    }
}
