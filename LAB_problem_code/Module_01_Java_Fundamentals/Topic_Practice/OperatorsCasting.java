// Problem 1.6: Variables, Operators and Type Casting
// Given two integers a = 15 and b = 4, compute integer division, exact double division (widening), and narrow 99.85 to an int, plus show byte overflow of 130.

public class OperatorsCasting {
    public static void main(String[] args) {
        int a = 15, b = 4;
        System.out.println("Int div: " + (a / b) + ", Exact: " + ((double) a / b));
        double price = 99.85;
        int rupees = (int) price; // narrowing -> 99
        byte overflow = (byte) 130; // wraps to -126
        System.out.println("Narrowed: " + rupees + ", Overflow(130): " + overflow);
    }
}
