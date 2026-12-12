// Problem 2.7: IS-A and HAS-A Relationships
// Demonstrate preferring HAS-A (Printer holding a Formatter) over fragile inheritance, while using IS-A for LaserPrinter extends Printer.

class Formatter { String format(String s) { return "[FMT] " + s; } }
class Printer {
    private final Formatter fmt = new Formatter(); // HAS-A
    void print(String s) { System.out.println(fmt.format(s)); }
}
class LaserPrinter extends Printer {} // IS-A
public class IsAHasADemo {
    public static void main(String[] args) { new LaserPrinter().print("Report"); }
}
