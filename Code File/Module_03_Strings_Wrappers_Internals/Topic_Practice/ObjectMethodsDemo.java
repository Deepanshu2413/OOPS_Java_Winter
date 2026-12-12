// Problem 3.8: The Object Class and Its Important Methods
// Override toString() and inspect getClass().getSimpleName() on a custom Product class.

class ProductObj {
    final String name;
    ProductObj(String n) { name = n; }
    @Override public String toString() { return "Product[" + name + "]"; }
}
public class ObjectMethodsDemo {
    public static void main(String[] args) {
        ProductObj p = new ProductObj("Mouse");
        System.out.println(p + " | Class: " + p.getClass().getSimpleName());
    }
}
