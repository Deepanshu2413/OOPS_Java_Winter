// Problem 4.1: Exception Hierarchy: Throwable, Error and Exception
// Write a method that prints the superclass chain of NullPointerException up to Throwable.

public class ExHierarchy {
    public static void main(String[] args) {
        Class<?> c = NullPointerException.class;
        while (c != null) { System.out.print(c.getSimpleName() + " -> "); c = c.getSuperclass(); }
    }
}
