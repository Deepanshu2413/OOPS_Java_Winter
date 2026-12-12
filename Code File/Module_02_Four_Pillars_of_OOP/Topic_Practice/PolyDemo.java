// Problem 2.4: Polymorphism
// Demonstrate compile-time polymorphism (overloaded area(side) and area(w, h)) and runtime polymorphism (Shape s = new Triangle()).

class CalcArea {
    static double area(double s) { return s * s; }
    static double area(double w, double h) { return w * h; }
}
class BaseShape { void draw() { System.out.println("Shape"); } }
class TriangleShape extends BaseShape { @Override void draw() { System.out.println("Triangle"); } }
public class PolyDemo {
    public static void main(String[] args) {
        System.out.println(CalcArea.area(4) + " / " + CalcArea.area(4, 5));
        BaseShape s = new TriangleShape(); s.draw();
    }
}
