// Problem 5.13: Collectors and Grouping
// Group a list of words by their length using Collectors.groupingBy(String::length).

import java.util.*;
import java.util.stream.Collectors;
public class GroupingDemo {
    public static void main(String[] args) {
        Map<Integer, List<String>> byLen = List.of("hi", "cat", "go", "java")
                .stream().collect(Collectors.groupingBy(String::length));
        System.out.println(byLen);
    }
}
