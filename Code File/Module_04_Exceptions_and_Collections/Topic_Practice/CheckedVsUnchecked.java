// Problem 4.2: Checked vs Unchecked Exceptions
// Create one method throwing an unchecked IllegalArgumentException and another declaring checked IOException with throws.

import java.io.IOException;
public class CheckedVsUnchecked {
    static void checkPositive(int n) { if (n < 0) throw new IllegalArgumentException("Negative: " + n); }
    static void openPort(boolean fail) throws IOException { if (fail) throw new IOException("Port busy"); }
    public static void main(String[] args) {
        checkPositive(5);
        try { openPort(true); } catch (IOException e) { System.out.println("Handled checked: " + e.getMessage()); }
    }
}
