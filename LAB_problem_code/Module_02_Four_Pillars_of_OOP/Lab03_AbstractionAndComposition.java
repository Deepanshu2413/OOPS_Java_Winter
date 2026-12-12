import java.util.List;

public class Lab03_AbstractionAndComposition {

    interface Auditable {
        default String tag() {
            return formatTag("AUDIT");
        }

        private String formatTag(String prefix) {
            return "[" + prefix + "-LOGGED]";
        }
    }

    interface Refundable {
        default String tag() {
            return "[REFUNDABLE]";
        }

        boolean refund(double amt);

        static String policyVersion() {
            return "RefundPolicy-v2.1";
        }
    }

    abstract static class Payment {
        protected final double amount;

        Payment(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            this.amount = amount;
        }

        abstract void process();

        final void printReceipt() {
            System.out.printf("Receipt: processed INR %.2f via %s%n", amount, getClass().getSimpleName());
        }
    }

    static class UpiPayment extends Payment implements Auditable {
        private final String upiId;

        UpiPayment(double amount, String upiId) {
            super(amount);
            this.upiId = upiId;
        }

        @Override
        void process() {
            System.out.println("Debiting via UPI (" + upiId + ") " + tag());
        }
    }

    static class CardPayment extends Payment implements Auditable, Refundable {
        private final String last4;

        CardPayment(double amount, String last4) {
            super(amount);
            this.last4 = last4;
        }

        @Override
        public String tag() {
            // Explicitly resolve diamond default method conflict
            return Auditable.super.tag() + "+" + Refundable.super.tag();
        }

        @Override
        void process() {
            System.out.println("Charging Card ****" + last4 + " " + tag());
        }

        @Override
        public boolean refund(double amt) {
            System.out.printf("Refunded %.2f to Card ****%s (%s)%n",
                    amt, last4, Refundable.policyVersion());
            return amt <= amount;
        }
    }

    // Composition: Engine lifecycle is tied to Cab
    static class Engine {
        private final String fuelType;

        Engine(String fuelType) {
            this.fuelType = fuelType;
        }

        void ignite() {
            System.out.println("Engine (" + fuelType + ") started.");
        }
    }

    static class Cab {
        private final String plateNumber;
        private final Engine engine; // Composition: owned and created inside Cab

        Cab(String plateNumber, String fuelType) {
            this.plateNumber = plateNumber;
            this.engine = new Engine(fuelType);
        }

        void startTrip() {
            System.out.print("Cab " + plateNumber + ": ");
            engine.ignite();
        }
    }

    // Aggregation: Drivers exist independently of Fleet
    static class Driver {
        private final String name;

        Driver(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    static class Fleet {
        private final String city;
        private final List<Driver> drivers; // Aggregation: passed from outside

        Fleet(String city, List<Driver> drivers) {
            this.city = city;
            this.drivers = List.copyOf(drivers);
        }

        void listRoster() {
            System.out.print("Fleet [" + city + "] Drivers: ");
            drivers.forEach(d -> System.out.print(d.getName() + " "));
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Abstraction & Multiple Interfaces ===");
        Payment p1 = new UpiPayment(350.0, "asha@upi");
        CardPayment p2 = new CardPayment(1200.0, "4242");

        for (Payment p : new Payment[]{p1, p2}) {
            p.process();
            p.printReceipt();
        }
        p2.refund(200.0);

        System.out.println("\n=== Composition vs Aggregation ===");
        Cab cab = new Cab("KA-01-AB-1234", "EV");
        cab.startTrip();

        List<Driver> independentDrivers = List.of(new Driver("Vikram"), new Driver("Sana"));
        Fleet fleet = new Fleet("Bengaluru", independentDrivers);
        fleet.listRoster();
    }
}

