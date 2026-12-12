// Problem 10.1: Advanced Java MCQ Assessment
// Write a snippet verifying Integer cache (127 == 127 vs 128 == 128) and compile-time String constant folding.

public class McqVerify {
    public static void main(String[] args) {
        Integer a = 127, b = 127, c = 128, d = 128;
        System.out.println((a == b) + " " + (c == d) + " " + (("a" + "b") == "ab")); // true false true
    }
}
