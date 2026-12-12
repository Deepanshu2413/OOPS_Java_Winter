// Problem 4.3: try, catch and finally
// Show that when try returns 10 and finally prints a log message without returning, the caller still receives 10.

public class TryFinallyReturn {
    static int compute() {
        try { return 10; }
        finally { System.out.println("finally ran before returning"); }
    }
    public static void main(String[] args) { System.out.println("Returned: " + compute()); }
}
