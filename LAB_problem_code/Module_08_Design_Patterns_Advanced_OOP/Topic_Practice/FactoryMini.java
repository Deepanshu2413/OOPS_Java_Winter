// Problem 8.6: Factory vs Abstract Factory
// Write a Factory Method ShapeFactory.of("CIRCLE") returning a Shape instance.

interface GShape { void draw(); }
class GCircle implements GShape { public void draw() { System.out.println("Circle"); } }
class GFactory {
    static GShape of(String t) {
        return switch (t) { case "CIRCLE" -> new GCircle(); default -> throw new IllegalArgumentException(t); };
    }
}
public class FactoryMini { public static void main(String[] args) { GFactory.of("CIRCLE").draw(); } }
