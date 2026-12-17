import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Practical Problem 5: Extensible Checkout, Notification & Billing Engine (SOLID + Design Patterns LLD)
 * Modules Covered: 7, 8, 10 (SOLID, Composition, Singleton, Factory, Strategy, Observer, Decorator, Sealed Switch)
 */
public class Problem05_ExtensibleCheckoutLLD {

    public enum ChannelType { EMAIL, SMS }

    // Enum Singleton (thread-safe, serialization & reflection safe)
    public enum AuditTrail {
        INSTANCE;
        private final List<String> entries = new ArrayList<>();

        public synchronized void record(String event) {
            entries.add(event);
        }

        public synchronized List<String> getEntries() {
            return Collections.unmodifiableList(new ArrayList<>(entries));
        }
    }

    // Strategy Pattern (OCP)
    public interface PricingStrategy {
        double calculate(double baseAmount);
    }

    public static class RegularPricing implements PricingStrategy {
        @Override
        public double calculate(double baseAmount) { return baseAmount; }
    }

    public static class FestivalPercentPricing implements PricingStrategy {
        private final double discountPercent;

        public FestivalPercentPricing(double discountPercent) {
            this.discountPercent = discountPercent;
        }

        @Override
        public double calculate(double baseAmount) {
            return baseAmount * (1.0 - discountPercent / 100.0);
        }
    }

    // Decorator Pattern for dynamic checkout charges
    public interface BillComponent {
        double getTotal();
        String getDescription();
    }

    public static class BaseCartBill implements BillComponent {
        private final double amount;

        public BaseCartBill(double amount) { this.amount = amount; }

        @Override
        public double getTotal() { return amount; }

        @Override
        public String getDescription() { return "CartSubtotal"; }
    }

    public static abstract class ChargeDecorator implements BillComponent {
        protected final BillComponent wrapped;

        protected ChargeDecorator(BillComponent wrapped) { this.wrapped = wrapped; }
    }

    public static class GiftWrapDecorator extends ChargeDecorator {
        public GiftWrapDecorator(BillComponent wrapped) { super(wrapped); }

        @Override
        public double getTotal() { return wrapped.getTotal() + 50.0; }

        @Override
        public String getDescription() { return wrapped.getDescription() + " + GiftWrap(50)"; }
    }

    public static class ExpressShippingDecorator extends ChargeDecorator {
        public ExpressShippingDecorator(BillComponent wrapped) { super(wrapped); }

        @Override
        public double getTotal() { return wrapped.getTotal() + 120.0; }

        @Override
        public String getDescription() { return wrapped.getDescription() + " + ExpressShipping(120)"; }
    }

    // Factory Pattern for notification channels
    public interface ChannelNotifier {
        void send(String recipient, String message);
    }

    public static class EmailChannel implements ChannelNotifier {
        @Override
        public void send(String recipient, String message) {
            AuditTrail.INSTANCE.record("EMAIL -> " + recipient + ": " + message);
        }
    }

    public static class SmsChannel implements ChannelNotifier {
        @Override
        public void send(String recipient, String message) {
            AuditTrail.INSTANCE.record("SMS -> " + recipient + ": " + message);
        }
    }

    public static class NotificationFactory {
        public static ChannelNotifier create(ChannelType type) {
            return switch (type) {
                case EMAIL -> new EmailChannel();
                case SMS -> new SmsChannel();
            };
        }
    }

    // Observer Pattern
    public interface OrderObserver {
        void onOrderConfirmed(String orderId, double paidAmount);
    }

    // Sealed Outcome + Java 21 Exhaustive Switch
    public sealed interface PaymentOutcome permits Paid, Declined, Pending {}
    public record Paid(String orderId, double amount) implements PaymentOutcome {}
    public record Declined(String orderId, String reason) implements PaymentOutcome {}
    public record Pending(String orderId, int retrySeconds) implements PaymentOutcome {}

    // DIP + SRP Coordinator via Constructor Injection
    public static class CheckoutCoordinator {
        private PricingStrategy pricingStrategy;
        private final ChannelNotifier notifier;
        private final List<OrderObserver> observers = new ArrayList<>();

        public CheckoutCoordinator(PricingStrategy pricingStrategy, ChannelNotifier notifier) {
            this.pricingStrategy = pricingStrategy;
            this.notifier = notifier;
        }

        public void setPricingStrategy(PricingStrategy pricingStrategy) {
            this.pricingStrategy = pricingStrategy;
        }

        public void addObserver(OrderObserver observer) {
            observers.add(observer);
        }

        public PaymentOutcome checkout(String orderId, String customer, BillComponent billComponent) {
            double discounted = pricingStrategy.calculate(billComponent.getTotal());
            if (discounted <= 0) {
                return new Declined(orderId, "Payable amount must be positive");
            }
            AuditTrail.INSTANCE.record("CHECKOUT " + orderId + " [" + billComponent.getDescription() + "] -> " + discounted);
            notifier.send(customer, "Order " + orderId + " confirmed for " + discounted);
            for (OrderObserver obs : observers) {
                obs.onOrderConfirmed(orderId, discounted);
            }
            return new Paid(orderId, discounted);
        }
    }

    public static String formatOutcome(PaymentOutcome outcome) {
        return switch (outcome) {
            case Paid p -> String.format("PAID: Order %s settled ($%.2f)", p.orderId(), p.amount());
            case Declined d -> String.format("DECLINED: Order %s (%s)", d.orderId(), d.reason());
            case Pending pn -> String.format("PENDING: Order %s retry in %ds", pn.orderId(), pn.retrySeconds());
        };
    }

    public static void main(String[] args) {
        // Subtotal 2000 discounted 10% -> 1800, OR apply decorators on discounted base
        double discountedBase = new FestivalPercentPricing(10.0).calculate(2000.0); // 1800.0
        BillComponent finalBill = new ExpressShippingDecorator(new GiftWrapDecorator(new BaseCartBill(discountedBase)));

        CheckoutCoordinator coordinator = new CheckoutCoordinator(
                new RegularPricing(),
                NotificationFactory.create(ChannelType.EMAIL)
        );

        List<String> observerEvents = new ArrayList<>();
        coordinator.addObserver((id, amt) -> observerEvents.add("InventoryReserved:" + id));
        coordinator.addObserver((id, amt) -> {
            NotificationFactory.create(ChannelType.SMS).send("Customer", "Paid " + amt);
            observerEvents.add("SmsDispatched:" + id);
        });

        PaymentOutcome outcome = coordinator.checkout("ORD-901", "asha@uni.edu", finalBill);
        String statusText = formatOutcome(outcome);

        System.out.println("=== EXTENSIBLE CHECKOUT LLD ===");
        System.out.println("Bill Breakdown: " + finalBill.getDescription());
        System.out.println("Status: " + statusText);
        System.out.println("Observer Events: " + observerEvents);
        System.out.println("Audit Entries: " + AuditTrail.INSTANCE.getEntries());

        assert outcome instanceof Paid p && Math.abs(p.amount() - 1970.0) < 0.01;
        assert observerEvents.size() == 2;
        assert AuditTrail.INSTANCE.getEntries().size() == 3;
        System.out.println("ALL ASSERTIONS PASSED.");
    }
}

