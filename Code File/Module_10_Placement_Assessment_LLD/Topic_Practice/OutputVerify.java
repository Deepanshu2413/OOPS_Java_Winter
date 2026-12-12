// Problem 10.2: Output Prediction Questions
// Trace and verify the output of post-increment, pre-increment, and field-hiding vs method-overriding.

class BaseP { int x = 10; int get() { return x; } }
class SubC extends BaseP { int x = 20; int get() { return x; } }
public class OutputVerify {
    public static void main(String[] args) {
        BaseP ref = new SubC();
        int i = 5; int r = i++ + ++i; // 5 + 7 = 12
        System.out.println("ref.x=" + ref.x + ", ref.get()=" + ref.get() + ", r=" + r);
    }
}
