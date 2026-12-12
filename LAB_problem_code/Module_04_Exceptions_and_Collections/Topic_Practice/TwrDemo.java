// Problem 4.7: Try-with-Resources
// Implement AutoCloseable on a DbConn class and verify close() runs automatically even when an exception occurs inside try.

class DbConn implements AutoCloseable {
    @Override public void close() { System.out.println("DbConn auto-closed"); }
}
public class TwrDemo {
    public static void main(String[] args) {
        try (DbConn c = new DbConn()) { throw new RuntimeException("Query error"); }
        catch (RuntimeException e) { System.out.println("Caught: " + e.getMessage()); }
    }
}
