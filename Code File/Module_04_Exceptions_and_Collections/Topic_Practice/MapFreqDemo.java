// Problem 4.14: Map: HashMap, LinkedHashMap, TreeMap and Hashtable
// Count character frequencies of "banana" in a TreeMap using merge(ch, 1, Integer::sum).

import java.util.*;
public class MapFreqDemo {
    public static void main(String[] args) {
        Map<Character, Integer> freq = new TreeMap<>();
        for (char c : "banana".toCharArray()) freq.merge(c, 1, Integer::sum);
        System.out.println(freq);
    }
}
