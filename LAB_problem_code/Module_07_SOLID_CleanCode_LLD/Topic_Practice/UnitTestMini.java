// Problem 7.14: Unit Testing Fundamentals Using JUnit 5
// Write a standalone Arrange-Act-Assert unit test verifying a Calculator.divide(10, 0) throws ArithmeticException.

public class UnitTestMini {
    static int divide(int a, int b) { return a / b; }
    public static void main(String[] args) {
        try { divide(10, 0); throw new AssertionError("Expected ArithmeticException"); }
        catch (ArithmeticException ok) { System.out.println("[PASS] divideByZero threw ArithmeticException"); }
    }
}
