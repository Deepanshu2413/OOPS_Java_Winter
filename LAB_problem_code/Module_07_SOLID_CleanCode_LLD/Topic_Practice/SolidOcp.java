// Problem 7.4: SOLID Principles
// Apply Open/Closed Principle (OCP) using a FeeRule interface so new fee types do not edit Checkout.

interface FeeRule { double apply(double amt); }
class Checkout {
    double total(double amt, FeeRule rule) { return rule.apply(amt); }
}
public class SolidOcp {
    public static void main(String[] args) {
        System.out.println(new Checkout().total(1000, a -> a * 1.02));
    }
}
