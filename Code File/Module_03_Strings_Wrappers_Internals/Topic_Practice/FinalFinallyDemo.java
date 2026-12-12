// Problem 3.17: final, finally and finalize() Differences
// Demonstrate final (constant), finally (guaranteed cleanup block), and AutoCloseable try-with-resources instead of deprecated finalize().

public class FinalFinallyDemo {
    static final int LIMIT = 10;
    public static void main(String[] args) {
        try { System.out.println("Limit=" + LIMIT + ", div=" + (LIMIT / 0)); }
        catch (ArithmeticException e) { System.out.println("Caught divide by zero"); }
        finally { System.out.println("finally block always executes"); }
    }
}
