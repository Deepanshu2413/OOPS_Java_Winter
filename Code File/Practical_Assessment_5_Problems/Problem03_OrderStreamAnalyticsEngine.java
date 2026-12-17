import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Practical Problem 3: Generic E-Commerce Order & Stream Analytics Engine
 * Modules Covered: 4, 5, 10 (Generics, Bounded Types, PECS Wildcards, Records, Lambdas, Streams, Optional)
 */
public class Problem03_OrderStreamAnalyticsEngine {

    public record Order(String orderId, String customer, String category, double amount, LocalDate orderDate)
            implements Comparable<Order> {
        public Order {
            if (amount <= 0) throw new IllegalArgumentException("Order amount must be > 0");
        }

        @Override
        public int compareTo(Order other) {
            return Double.compare(this.amount, other.amount);
        }
    }

    @FunctionalInterface
    public interface DiscountRule {
        double apply(Order order);
    }

    // Generic bounded max finder
    public static <T extends Comparable<T>> Optional<T> findMax(List<T> items) {
        if (items == null || items.isEmpty()) return Optional.empty();
        T best = items.get(0);
        for (int i = 1; i < items.size(); i++) {
            if (items.get(i).compareTo(best) > 0) {
                best = items.get(i);
            }
        }
        return Optional.of(best);
    }

    // PECS helper: Producer Extends (? extends T), Consumer Super (? super T)
    public static <T> void transfer(List<? extends T> source, List<? super T> destination) {
        for (T item : source) {
            destination.add(item);
        }
    }

    public static void main(String[] args) {
        LocalDate refDate = LocalDate.of(2026, 12, 12);
        List<Order> initialOrders = List.of(
                new Order("ORD-1", "Asha", "Electronics", 1200.0, refDate.minusDays(5)),
                new Order("ORD-2", "Rohan", "Books", 45.0, refDate.minusDays(2)),
                new Order("ORD-3", "Asha", "Electronics", 800.0, refDate.minusDays(10)),
                new Order("ORD-4", "Meera", "Apparel", 320.0, refDate.minusDays(40)),
                new Order("ORD-5", "Vikram", "Apparel", 550.0, refDate.minusDays(3)),
                new Order("ORD-6", "Meera", "Books", 155.0, refDate.minusDays(7))
        );

        // Demonstrate PECS transfer into a supertype list (List<Object>)
        List<Object> archive = new ArrayList<>();
        transfer(initialOrders, archive);

        // Category-wise total revenue using Collectors.groupingBy + summingDouble
        Map<String, Double> revenueByCategory = initialOrders.stream()
                .collect(Collectors.groupingBy(Order::category, Collectors.summingDouble(Order::amount)));

        // Top 3 orders from the last 30 days
        LocalDate cutoff = refDate.minusDays(30);
        List<Order> top3Recent = initialOrders.stream()
                .filter(o -> !o.orderDate().isBefore(cutoff))
                .sorted(Comparator.comparingDouble(Order::amount).reversed())
                .limit(3)
                .toList();

        // Functional Interface + Predicate lambda for 10% discount on orders >= 500
        Predicate<Order> highValue = o -> o.amount() >= 500.0;
        DiscountRule festiveRule = o -> highValue.test(o) ? o.amount() * 0.90 : o.amount();
        double discountedTotal = initialOrders.stream()
                .mapToDouble(festiveRule::apply)
                .sum();

        // Top customer via Stream grouping + Optional.orElseGet
        String topCustomer = initialOrders.stream()
                .collect(Collectors.groupingBy(Order::customer, Collectors.summingDouble(Order::amount)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElseGet(() -> "NONE");

        Order maxOrder = findMax(initialOrders).orElseThrow();

        System.out.println("=== E-COMMERCE STREAM ANALYTICS ===");
        System.out.println("Archive size (PECS): " + archive.size());
        System.out.println("Revenue by Category: " + revenueByCategory);
        System.out.println("Top 3 Recent Orders: " + top3Recent.stream().map(Order::orderId).toList());
        System.out.printf("Discounted Grand Total: %.2f%n", discountedTotal);
        System.out.println("Top Customer: " + topCustomer);
        System.out.println("Highest Single Order: " + maxOrder.orderId() + " ($" + maxOrder.amount() + ")");

        assert archive.size() == 6;
        assert Math.abs(revenueByCategory.get("Electronics") - 2000.0) < 0.01;
        assert top3Recent.stream().map(Order::orderId).toList().equals(List.of("ORD-1", "ORD-3", "ORD-5"));
        assert "Asha".equals(topCustomer);
        assert "ORD-1".equals(maxOrder.orderId());
        System.out.println("ALL ASSERTIONS PASSED.");
    }
}

