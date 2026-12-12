// Problem 3.15: Strong, Weak and Soft References
// Wrap an object in a WeakReference, clear the strong reference, request GC, and print whether weak.get() became null.

import java.lang.ref.WeakReference;
public class RefTypesDemo {
    public static void main(String[] args) {
        Object strong = new Object();
        WeakReference<Object> weak = new WeakReference<>(strong);
        strong = null;
        System.gc();
        System.out.println("WeakRef after GC: " + weak.get());
    }
}
