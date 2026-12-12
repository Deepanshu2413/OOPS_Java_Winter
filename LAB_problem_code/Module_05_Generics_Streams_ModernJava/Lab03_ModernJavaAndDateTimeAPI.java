import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class Lab03_ModernJavaAndDateTimeAPI {

    sealed interface SubscriptionEvent permits TrialStarted, PlanUpgraded, Cancelled {}

    record TrialStarted(String customerId, int trialDays) implements SubscriptionEvent {
        TrialStarted {
            if (customerId == null || customerId.isBlank() || trialDays <= 0) {
                throw new IllegalArgumentException("Invalid trial parameters");
            }
        }
    }

    record PlanUpgraded(String customerId, String planName, double monthlyPrice) implements SubscriptionEvent {
        PlanUpgraded {
            if (customerId == null || customerId.isBlank() || monthlyPrice < 0) {
                throw new IllegalArgumentException("Invalid upgrade parameters");
            }
        }
    }

    record Cancelled(String customerId, String reason) implements SubscriptionEvent {}

    static String handleEvent(SubscriptionEvent event) {
        return switch (event) {
            case TrialStarted(var id, int days) ->
                    "Trial activated for " + id + " (" + days + " days)";
            case PlanUpgraded(var id, var plan, double price) when price >= 5000.0 ->
                    "VIP Upgrade for " + id + " -> " + plan + " (INR " + price + ")";
            case PlanUpgraded(var id, var plan, double price) ->
                    "Standard Upgrade for " + id + " -> " + plan + " (INR " + price + ")";
            case Cancelled(var id, var reason) ->
                    "Cancelled " + id + " | reason: " + reason;
        };
    }

    public static void main(String[] args) {
        var events = List.of(
                new TrialStarted("CUST-101", 14),
                new PlanUpgraded("CUST-101", "Pro", 1999.0),
                new PlanUpgraded("CUST-202", "Enterprise", 9999.0),
                new Cancelled("CUST-303", "Project completed")
        );

        System.out.println("=== 1. Sealed Records & Pattern-Matching Switch ===");
        events.stream().map(Lab03_ModernJavaAndDateTimeAPI::handleEvent).forEach(System.out::println);

        try {
            new PlanUpgraded("CUST-BAD", "Pro", -100);
        } catch (IllegalArgumentException ex) {
            System.out.println("Compact constructor validation caught: " + ex.getMessage());
        }

        System.out.println("\n=== 2. java.time API Calculations ===");
        LocalDate start = LocalDate.of(2026, 12, 1);
        LocalDate renewal = start.plusMonths(1).plusDays(14);
        Period span = Period.between(start, renewal);
        long totalDays = ChronoUnit.DAYS.between(start, renewal);

        Duration supportWindow = Duration.between(LocalTime.of(9, 0), LocalTime.of(17, 30));

        ZonedDateTime istTime = ZonedDateTime.of(2026, 12, 12, 11, 30, 0, 0, ZoneId.of("Asia/Kolkata"));
        ZonedDateTime utcTime = istTime.withZoneSameInstant(ZoneId.of("UTC"));
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm z");

        String summary = """
                --- Billing Time Summary ---
                Start Date     : %s
                Renewal Date   : %s (Period: %dM %dD, Total Days: %d)
                Support Window : %d hours %d minutes
                Event (IST)    : %s
                Event (UTC)    : %s
                """.formatted(
                start, renewal, span.getMonths(), span.getDays(), totalDays,
                supportWindow.toHours(), supportWindow.toMinutesPart(),
                istTime.format(fmt), utcTime.format(fmt)
        );
        System.out.println(summary);
    }
}

