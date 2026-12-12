// Problem 1.16: Object Creation and Object Lifecycle
// Create an object inside a helper method and another via Class.forName reflection, then make a reference null so it becomes eligible for GC.

public class LifecycleDemo {
    public LifecycleDemo() { System.out.println("Instance created"); }
    public static void main(String[] args) throws Exception {
        LifecycleDemo obj = LifecycleDemo.class.getDeclaredConstructor().newInstance();
        obj = null; // now unreachable -> eligible for Garbage Collection
        System.gc();
    }
}
