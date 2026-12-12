// Problem 9.2: Class Loading, Linking and Initialization
// Observe static field initialization order when loading a class for the first time.

class LazyTarget {
    static int x = init();
    static { System.out.println("2. Static block"); }
    static int init() { System.out.println("1. Static field init"); return 99; }
}
public class ClassInitOrder {
    public static void main(String[] args) { System.out.println("3. x = " + LazyTarget.x); }
}
