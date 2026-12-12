// Problem 4.4: Multiple Catch Blocks and Nested try
// Write a nested try block where an inner NumberFormatException propagates to an outer multi-catch block.

public class NestedMultiCatch {
    public static void main(String[] args) {
        try {
            try { Integer.parseInt("bad"); }
            catch (ArithmeticException e) { System.out.println("Inner"); }
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("Outer multi-catch handled: " + e.getClass().getSimpleName());
        }
    }
}
