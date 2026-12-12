// Problem 2.6: Association, Aggregation and Composition
// Model Composition (House owns Room created internally) vs Aggregation (Library accepts existing List<String> books).

import java.util.List;
class Room { final String name; Room(String n) { name = n; } }
class House { private final Room living = new Room("Living Room"); void show() { System.out.println(living.name); } }
class Lib { private final List<String> books; Lib(List<String> b) { books = b; } }
public class RelDemo {
    public static void main(String[] args) {
        new House().show();
        Lib l = new Lib(List.of("Java", "DSA")); System.out.println("Aggregated library created.");
    }
}
