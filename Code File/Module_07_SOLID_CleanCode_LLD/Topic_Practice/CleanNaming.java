// Problem 7.1: Introduction to Clean Code and Maintainable Software
// Refactor an unclear method double c(double p, int q) into a clean, named calculateTotalWithTax(double unitPrice, int quantity) method.

public class CleanNaming {
    private static final double TAX_RATE = 0.18;
    static double calculateTotalWithTax(double unitPrice, int quantity) {
        double subtotal = unitPrice * quantity;
        return subtotal + subtotal * TAX_RATE;
    }
    public static void main(String[] args) { System.out.println(calculateTotalWithTax(100, 3)); }
}
