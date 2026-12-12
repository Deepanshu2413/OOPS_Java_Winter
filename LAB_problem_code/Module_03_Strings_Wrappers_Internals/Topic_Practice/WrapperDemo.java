// Problem 3.6: Wrapper Classes
// Parse "250" into an int, check Integer.compare(10, 25), and verify Character.isDigit('7').

public class WrapperDemo {
    public static void main(String[] args) {
        int val = Integer.parseInt("250");
        System.out.println("Parsed: " + val + ", compare(10,25): " + Integer.compare(10, 25)
                + ", isDigit('7'): " + Character.isDigit('7'));
    }
}
