// Problem 1.12: Constructors and Constructor Overloading
// Build a Laptop class with 3 overloaded constructors (default, brand-only, brand+ramGB) chained using this(...).

public class Laptop {
    String brand; int ramGB;
    Laptop() { this("Generic", 8); }
    Laptop(String brand) { this(brand, 16); }
    Laptop(String brand, int ramGB) { this.brand = brand; this.ramGB = ramGB; }
    public static void main(String[] args) {
        Laptop l = new Laptop("Dell");
        System.out.println(l.brand + " - " + l.ramGB + "GB");
    }
}
