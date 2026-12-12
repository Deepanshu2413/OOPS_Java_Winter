// Problem 1.11: Methods, Parameters and Return Types
// Write an overloaded average method: one taking two ints and another taking varargs (double... vals) returning their mean.

public class MethodVarargs {
    static double average(int a, int b) { return (a + b) / 2.0; }
    static double average(double... vals) {
        if (vals.length == 0) return 0.0;
        double sum = 0;
        for (double v : vals) sum += v;
        return sum / vals.length;
    }
    public static void main(String[] args) {
        System.out.println(average(10, 20) + " | " + average(10.0, 20.0, 30.0));
    }
}
