// Problem 9.7: Memory Leaks and OutOfMemoryError
// Demonstrate catching StackOverflowError cleanly in a diagnostic test while avoiding unbounded Heap leaks.

public class ErrorDiag {
    static void rec() { rec(); }
    public static void main(String[] args) {
        try { rec(); } catch (StackOverflowError e) { System.out.println("StackOverflowError caught safely"); }
    }
}
