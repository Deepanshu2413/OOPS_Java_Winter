// Module 1 — Class Lab Q3: Rectangle with Overloaded Constructors
// CodeChef URL: https://www.codechef.com/learn/course/oops-java/FRDUDO/problems/GBQKIC15
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

class Rectangle {
    private double length;
    private double width;

    public Rectangle() {
        this.length = 1;
        this.width = 1;
    }

    public Rectangle(double side) {
        this.length = side;
        this.width = side;
    }

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle();
        System.out.println("Area of rect1: " + rect1.calculateArea());

        Rectangle rect2 = new Rectangle(5);
        System.out.println("Area of rect2: " + rect2.calculateArea());

        Rectangle rect3 = new Rectangle(4, 6);
        System.out.println("Area of rect3: " + rect3.calculateArea());
    }
}
