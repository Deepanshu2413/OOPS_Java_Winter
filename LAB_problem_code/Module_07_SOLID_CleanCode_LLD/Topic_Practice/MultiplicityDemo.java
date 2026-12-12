// Problem 7.11: Object Relationships and Multiplicity
// Model a 1-to-many Customer -> List<Order> relationship with an unmodifiable getter.

import java.util.*;
class Cust {
    private final List<String> orders = new ArrayList<>();
    void addOrder(String id) { orders.add(id); }
    List<String> getOrders() { return Collections.unmodifiableList(orders); }
}
public class MultiplicityDemo {
    public static void main(String[] args) {
        Cust c = new Cust(); c.addOrder("O-1"); System.out.println(c.getOrders());
    }
}
