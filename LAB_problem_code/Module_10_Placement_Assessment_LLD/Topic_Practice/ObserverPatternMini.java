// Problem 10.8: SOLID and Design Pattern Implementation Questions
// Implement an order status notification publisher using the Observer pattern.

import java.util.*;
interface OrdListener { void onStatus(String id, String st); }
public class ObserverPatternMini {
    public static void main(String[] args) {
        List<OrdListener> ls = List.of((id, st) -> System.out.println("SMS: " + id + " " + st));
        ls.forEach(l -> l.onStatus("ORD-7", "SHIPPED"));
    }
}
