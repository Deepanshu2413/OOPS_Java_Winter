public class Lab02_PolymorphicHierarchyAndCovariant {

    static class GeometryEntity {
        String label = "GeometryEntity";
        final String id;

        GeometryEntity(String id) {
            this.id = id;
            System.out.println("  [ctor] GeometryEntity(" + id + ")");
        }

        final String entityId() {
            return id;
        }
    }

    static class TwoDShape extends GeometryEntity {
        String label = "TwoDShape";

        TwoDShape(String id) {
            super(id);
            System.out.println("  [ctor] TwoDShape");
        }

        double area() {
            return 0.0;
        }

        static String category() {
            return "Generic-2D";
        }
    }

    static final class Circle extends TwoDShape {
        String label = "Circle";
        private final double radius;

        Circle(String id, double radius) {
            super(id);
            this.radius = radius;
            System.out.println("  [ctor] Circle");
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }

        static String category() {
            return "Circular-2D"; // hides TwoDShape.category()
        }

        double diameter() {
            return 2 * radius;
        }

        void showShadowedLabels() {
            System.out.println("Circle label=" + this.label + ", parent label=" + super.label);
        }
    }

    static class Rectangle extends TwoDShape {
        String label = "Rectangle";
        private final double width, height;

        Rectangle(String id, double width, double height) {
            super(id);
            this.width = width;
            this.height = height;
            System.out.println("  [ctor] Rectangle");
        }

        @Override
        double area() {
            return width * height;
        }
    }

    static class ShapeProducer {
        TwoDShape createDefault() {
            return new TwoDShape("BASE-0");
        }
    }

    static class CircleProducer extends ShapeProducer {
        @Override
        Circle createDefault() { // Covariant return type
            return new Circle("C-DEFAULT", 3.0);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Constructor Chaining Trace ===");
        CircleProducer producer = new CircleProducer();
        Circle c = producer.createDefault(); // No cast required
        c.showShadowedLabels();

        TwoDShape[] shapes = {
                c,
                new Rectangle("R-101", 4.0, 5.0)
        };

        System.out.println("\n=== Dynamic Dispatch vs Field/Static Hiding ===");
        for (TwoDShape s : shapes) {
            System.out.printf("ID=%s | ref.label=%-10s | static category=%-10s | dynamic area=%.2f%n",
                    s.entityId(), s.label, TwoDShape.category(), s.area());

            if (s instanceof Circle circle) { // Safe downcast
                System.out.printf("  -> Downcasted Circle diameter = %.2f%n", circle.diameter());
            }
        }

        // Static method hiding via parent reference
        TwoDShape hiddenTest = c;
        System.out.println("\nMethod hiding check (TwoDShape ref -> Circle obj): " + hiddenTest.category());

        // Unsafe downcast demonstration
        try {
            TwoDShape rect = shapes[1];
            Circle invalid = (Circle) rect;
            System.out.println(invalid);
        } catch (ClassCastException ex) {
            System.out.println("Unsafe downcast caught: " + ex);
        }
    }
}

