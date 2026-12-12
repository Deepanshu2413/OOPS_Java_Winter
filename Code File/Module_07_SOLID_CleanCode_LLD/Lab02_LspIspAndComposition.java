import java.util.List;

public class Lab02_LspIspAndComposition {

    // 1. ISP: Segregated interfaces instead of one fat MultiFunctionDevice
    interface Printable {
        void print(String doc);
    }

    interface Scannable {
        String scan();
    }

    interface Faxable {
        void fax(String doc, String number);
    }

    static class BasicPrinter implements Printable {
        @Override
        public void print(String doc) {
            System.out.println("[BasicPrinter] Printing: " + doc);
        }
    }

    static class AllInOnePrinter implements Printable, Scannable, Faxable {
        @Override public void print(String doc) { System.out.println("[AllInOne] Printing: " + doc); }
        @Override public String scan() { return "Scanned-PDF-Bytes"; }
        @Override public void fax(String doc, String number) {
            System.out.println("[AllInOne] Faxing '" + doc + "' to " + number);
        }
    }

    // 2. LSP: Rectangle and Square share a Shape contract without breaking expectations
    interface Shape {
        double area();
    }

    static class Rectangle implements Shape {
        private final double width, height;
        Rectangle(double width, double height) { this.width = width; this.height = height; }
        @Override public double area() { return width * height; }
    }

    static class Square implements Shape {
        private final double side;
        Square(double side) { this.side = side; }
        @Override public double area() { return side * side; }
    }

    // 3. Composition over Inheritance
    interface NavigationModule {
        String navigateTo(String destination);
    }

    static class GpsNavigation implements NavigationModule {
        @Override public String navigateTo(String dest) { return "Outdoor GPS route -> " + dest; }
    }

    static class IndoorLidarNavigation implements NavigationModule {
        @Override public String navigateTo(String dest) { return "Indoor LiDAR corridor -> " + dest; }
    }

    static class DeliveryDrone {
        private NavigationModule navigation;

        DeliveryDrone(NavigationModule navigation) {
            this.navigation = navigation;
        }

        void setNavigation(NavigationModule navigation) {
            this.navigation = navigation;
        }

        // Tell, don't ask: delegate navigation behavior cleanly
        void dispatch(String destination) {
            System.out.println("[Drone] " + navigation.navigateTo(destination));
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. ISP Segregated Devices ===");
        Printable p1 = new BasicPrinter();
        p1.print("Invoice_01.pdf");
        AllInOnePrinter aio = new AllInOnePrinter();
        aio.print(aio.scan());
        aio.fax("Contract.pdf", "080-123456");

        System.out.println("\n=== 2. LSP Compliant Shapes ===");
        List<Shape> shapes = List.of(new Rectangle(5, 4), new Square(5));
        shapes.forEach(s -> System.out.printf("%s area = %.1f%n", s.getClass().getSimpleName(), s.area()));

        System.out.println("\n=== 3. Composition Over Inheritance (Runtime Swap) ===");
        DeliveryDrone drone = new DeliveryDrone(new GpsNavigation());
        drone.dispatch("Sector-14 Hub");
        drone.setNavigation(new IndoorLidarNavigation());
        drone.dispatch("Warehouse Bay B");
    }
}

