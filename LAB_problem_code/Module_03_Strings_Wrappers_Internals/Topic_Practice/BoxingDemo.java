// Problem 3.7: Autoboxing and Unboxing
// Show Integer cache equality at 127 vs 128 and safely unbox a nullable Integer without throwing NullPointerException.

public class BoxingDemo {
    public static void main(String[] args) {
        Integer a = 127, b = 127, c = 128, d = 128;
        System.out.println("127==127: " + (a == b) + ", 128==128: " + (c == d));
        Integer nullable = null;
        int safe = (nullable != null) ? nullable : -1;
        System.out.println("Safe unboxed: " + safe);
    }
}
