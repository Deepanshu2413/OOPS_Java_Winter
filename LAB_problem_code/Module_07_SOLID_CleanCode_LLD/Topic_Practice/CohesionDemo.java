// Problem 7.3: High Cohesion and Low Coupling
// Keep TaxCalculator cohesive (only tax logic) separate from InvoicePrinter (only output formatting).

class TaxCalc { double gst(double amt) { return amt * 0.18; } }
class InvPrinter { void print(double total) { System.out.println("Invoice Total: " + total); } }
public class CohesionDemo {
    public static void main(String[] args) {
        double amt = 500;
        new InvPrinter().print(amt + new TaxCalc().gst(amt));
    }
}
