// Problem 4.6: Custom Exceptions
// Create a checked InvalidMarksException storing the invalid score and catch it in main.

class InvalidMarksException extends Exception {
    final int marks;
    InvalidMarksException(int m) { super("Invalid marks: " + m); this.marks = m; }
}
public class CustomExDemo {
    static void check(int m) throws InvalidMarksException {
        if (m < 0 || m > 100) throw new InvalidMarksException(m);
    }
    public static void main(String[] args) {
        try { check(120); } catch (InvalidMarksException e) { System.out.println(e.getMessage()); }
    }
}
