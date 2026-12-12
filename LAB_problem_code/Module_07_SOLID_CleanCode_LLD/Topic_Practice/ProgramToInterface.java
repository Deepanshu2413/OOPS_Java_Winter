// Problem 7.7: Programming to an Interface
// Write a method void printAll(Collection<String> items) using the Collection interface rather than ArrayList.

import java.util.*;
public class ProgramToInterface {
    static void printAll(Collection<String> items) { items.forEach(System.out::println); }
    public static void main(String[] args) { printAll(Set.of("A", "B")); }
}
