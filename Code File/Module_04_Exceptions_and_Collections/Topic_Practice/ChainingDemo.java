// Problem 4.8: Exception Propagation and Best Practices
// Wrap a low-level parse error in a domain ServiceException preserving the original cause via super(msg, cause).

class ServiceException extends RuntimeException {
    ServiceException(String msg, Throwable cause) { super(msg, cause); }
}
public class ChainingDemo {
    static int parseId(String s) {
        try { return Integer.parseInt(s); }
        catch (NumberFormatException e) { throw new ServiceException("Bad user ID", e); }
    }
    public static void main(String[] args) {
        try { parseId("x1"); } catch (ServiceException e) {
            System.out.println(e.getMessage() + " | cause=" + e.getCause().getClass().getSimpleName());
        }
    }
}
