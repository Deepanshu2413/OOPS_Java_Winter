// Problem 5.7: Lambda Expressions
// Sort a list of names by length ascending using a concise lambda Comparator.

import java.util.*;
public class LambdaSort {
    public static void main(String[] args) {
        var names = new ArrayList<>(List.of("Streams", "Go", "Java"));
        names.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println(names);
    }
}
