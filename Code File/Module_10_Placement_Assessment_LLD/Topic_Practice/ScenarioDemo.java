// Problem 10.4: OOP Scenario-Based Interview Questions
// Design a flexible PaymentSystem using PaymentMethod interface + constructor injection (Strategy + DIP).

interface PayMethod { void pay(double amt); }
class Billing {
    private final PayMethod method;
    Billing(PayMethod m) { this.method = m; }
    void payBill(double amt) { method.pay(amt); }
}
public class ScenarioDemo {
    public static void main(String[] args) {
        new Billing(a -> System.out.println("Paid via UPI: " + a)).payBill(499.0);
    }
}
