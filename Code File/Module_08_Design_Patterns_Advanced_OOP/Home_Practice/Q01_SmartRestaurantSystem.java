// Module 8 — Home Practice Q1: Smart Restaurant Management System
// CodeChef URL: https://www.codechef.com/practice/course/lld/LLDSOLIDTWO/problems/SOLIDTWO11
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        OrderTaker orderTaker = new RestaurantWaiter();
        Chef chef = new RestaurantChef();
        Waiter waiter = new RestaurantWaiter();
        Cashier cashier = new RestaurantCashier();

        RestaurantService service = new RestaurantService();
        service.processRestaurantWorkflow(orderTaker, chef, waiter, cashier, "Pizza", 450);
    }
}

interface Chef {
    void prepareFood(String itemName);
}

interface Waiter {
    void serveFood(String itemName);
}

interface Cashier {
    void processPayment(double amount);
}

interface OrderTaker {
    void takeOrder(String itemName);
}

class RestaurantChef implements Chef {
    @Override
    public void prepareFood(String itemName) {
        System.out.println("Chef prepared: " + itemName);
    }
}

class RestaurantWaiter implements Waiter, OrderTaker {
    @Override
    public void takeOrder(String itemName) {
        System.out.println("Order taken: " + itemName);
    }

    @Override
    public void serveFood(String itemName) {
        System.out.println("Waiter served: " + itemName);
    }
}

class RestaurantCashier implements Cashier {
    @Override
    public void processPayment(double amount) {
        System.out.println("Payment processed: " + amount);
    }
}

class RestaurantService {
    public void processRestaurantWorkflow(
            OrderTaker orderTaker,
            Chef chef,
            Waiter waiter,
            Cashier cashier,
            String itemName,
            double amount) {
        orderTaker.takeOrder(itemName);
        chef.prepareFood(itemName);
        waiter.serveFood(itemName);
        cashier.processPayment(amount);
    }
}
