// Module 7 — Class Lab Q1: Coding - Refactor Online Order System
// CodeChef URL: https://www.codechef.com/practice/course/lld/LLDFND/problems/LLDPROB10
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        User user = new User("U1");
        List<FoodItem> items = new ArrayList<>();
        items.add(new FoodItem("Pizza", 100, 2));
        items.add(new FoodItem("Burger", 50, 1));

        OrderService service = new OrderService();
        Order order = service.createOrder(user, items);
        System.out.println(order.getTotalCost());
    }
}

class User {
    private String id;
    private List<Order> orders;

    public User(String id) {
        this.id = id;
        this.orders = new ArrayList<>();
    }

    public String getId() { return id; }
    public List<Order> getOrders() { return orders; }
    public void addOrder(Order o) { orders.add(o); }
}

class FoodItem {
    private String name;
    private double price;
    private int quantity;

    public FoodItem(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
}

class Order {
    private String id;
    private User user;
    private List<FoodItem> items;

    public Order(String id, User user, List<FoodItem> items) {
        this.id = id;
        this.user = user;
        this.items = items;
    }

    public String getId() { return id; }
    public User getUser() { return user; }
    public List<FoodItem> getItems() { return items; }

    public double getTotalCost() {
        double total = 0;
        for (FoodItem item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }
}

class OrderService {
    int counter = 1;

    public Order createOrder(User user, List<FoodItem> items) {
        Order order = new Order("ORD" + counter++, user, items);
        user.addOrder(order);
        return order;
    }
}
