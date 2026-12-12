// Problem 3.2: String Pool and String Constant Pool
// Compare == across two identical literals, a compile-time folded literal, and new String("abc").

public class PoolCheck {
    public static void main(String[] args) {
        String a = "abc", b = "abc", c = "a" + "bc", d = new String("abc");
        System.out.println((a == b) + " " + (a == c) + " " + (a == d)); // true true false
    }
}
