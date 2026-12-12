// Problem 2.5: Abstraction
// Define an abstract class Appliance with abstract void turnOn() and concrete void status(), plus a Printable interface with a default method.

interface Diagnostic { default void check() { System.out.println("Diagnostics OK"); } }
abstract class Appliance implements Diagnostic {
    abstract void turnOn();
}
class Fan extends Appliance {
    @Override void turnOn() { System.out.println("Fan spinning"); }
}
public class AbstractionDemo {
    public static void main(String[] args) { Appliance a = new Fan(); a.turnOn(); a.check(); }
}
