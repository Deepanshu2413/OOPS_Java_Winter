// Problem 7.10: UML Class Diagrams
// Translate a simple UML class box (Account: -balance:double, +deposit(amt), +getBalance()) into Java.

class UmlAccount {
    private double balance; // '-' private in UML
    public void deposit(double amt) { if (amt > 0) balance += amt; } // '+' public in UML
    public double getBalance() { return balance; }
}
public class UmlToCode {
    public static void main(String[] args) {
        var a = new UmlAccount(); a.deposit(250); System.out.println(a.getBalance());
    }
}
