import java.util.ArrayList;
import java.util.List;

public class Lab01_SolidRefactoringOrderSystem {

    // Domain model
    record Order(String orderId, String customerContact, double subtotal) {}

    // SRP: Validation only
    static class OrderValidator {
        void validate(Order order) {
            if (order == null || order.orderId().isBlank()) {
                throw new IllegalArgumentException("Order ID is required");
            }
            if (order.subtotal() <= 0) {
                throw new IllegalArgumentException("Order subtotal must be > 0");
            }
        }
    }

    // OCP: Open for extension via new implementations, closed for modification
    interface DiscountPolicy {
        double apply(double amount);
    }

    static class NoDiscount implements DiscountPolicy {
        @Override public double apply(double amount) { return amount; }
    }

    static class FestivalDiscount implements DiscountPolicy {
        private static final double RATE = 0.90;
        @Override public double apply(double amount) { return amount * RATE; }
    }

    static class LoyaltyDiscount implements DiscountPolicy {
        private static final double RATE = 0.80;
        @Override public double apply(double amount) { return amount * RATE; }
    }

    // DIP abstractions
    interface OrderRepository {
        void save(Order order, double finalTotal);
        int count();
    }

    interface Notifier {
        void notifyCustomer(String contact, String message);
    }

    static class InMemoryOrderRepository implements OrderRepository {
        private final List<String> records = new ArrayList<>();

        @Override
        public void save(Order order, double finalTotal) {
            records.add(order.orderId() + "=" + finalTotal);
            System.out.printf("  [Repo] Saved %s (Final: %.2f)%n", order.orderId(), finalTotal);
        }

        @Override
        public int count() { return records.size(); }
    }

    static class EmailNotifier implements Notifier {
        @Override
        public void notifyCustomer(String contact, String message) {
            System.out.println("  [Email -> " + contact + "] " + message);
        }
    }

    static class SmsNotifier implements Notifier {
        @Override
        public void notifyCustomer(String contact, String message) {
            System.out.println("  [SMS -> " + contact + "] " + message);
        }
    }

    // High-level service depends strictly on abstractions (DIP + Constructor DI)
    static class OrderService {
        private final OrderValidator validator;
        private final DiscountPolicy discountPolicy;
        private final OrderRepository repository;
        private final Notifier notifier;

        OrderService(OrderValidator validator, DiscountPolicy discountPolicy,
                     OrderRepository repository, Notifier notifier) {
            this.validator = validator;
            this.discountPolicy = discountPolicy;
            this.repository = repository;
            this.notifier = notifier;
        }

        double placeOrder(Order order) {
            validator.validate(order);
            double finalAmount = discountPolicy.apply(order.subtotal());
            repository.save(order, finalAmount);
            notifier.notifyCustomer(order.customerContact(),
                    "Order " + order.orderId() + " confirmed. Total: " + finalAmount);
            return finalAmount;
        }
    }

    public static void main(String[] args) {
        OrderRepository sharedRepo = new InMemoryOrderRepository();
        OrderValidator validator = new OrderValidator();

        System.out.println("=== Configuration 1: Festival + Email ===");
        OrderService festivalService = new OrderService(validator, new FestivalDiscount(), sharedRepo, new EmailNotifier());
        festivalService.placeOrder(new Order("ORD-101", "asha@mail.com", 1000.0));

        System.out.println("\n=== Configuration 2: Loyalty + SMS ===");
        OrderService loyaltyService = new OrderService(validator, new LoyaltyDiscount(), sharedRepo, new SmsNotifier());
        loyaltyService.placeOrder(new Order("ORD-102", "+91-9999900000", 2500.0));

        try {
            loyaltyService.placeOrder(new Order("ORD-BAD", "x@y.com", -50));
        } catch (IllegalArgumentException ex) {
            System.out.println("\nValidation rejected invalid order: " + ex.getMessage());
        }
        System.out.println("Total persisted orders: " + sharedRepo.count());
    }
}

