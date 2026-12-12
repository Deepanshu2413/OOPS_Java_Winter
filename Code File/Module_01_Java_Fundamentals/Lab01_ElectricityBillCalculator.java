import java.util.Locale;

public class Lab01_ElectricityBillCalculator {

    static double rateForCategory(String code) {
        return switch (code.toUpperCase(Locale.ROOT)) {
            case "DOM" -> 4.50;
            case "COM" -> 7.25;
            case "IND" -> 9.00;
            default -> 5.00;
        };
    }

    static double slabMultiplier(int units) {
        if (units <= 100) {
            return 1.00;
        } else if (units <= 300) {
            return 1.15;
        } else {
            return 1.30;
        }
    }

    static byte clampToByte(int value) {
        if (value > Byte.MAX_VALUE) {
            return Byte.MAX_VALUE;
        }
        if (value < Byte.MIN_VALUE) {
            return Byte.MIN_VALUE;
        }
        return (byte) value;
    }

    public static void main(String[] args) {
        String[] consumers = {"Asha", "Metro Mart", "Apex Steel", "Guest Kiosk"};
        String[] categories = {"DOM", "COM", "IND", "OTHER"};
        int[] units = {85, 240, 420, 150};

        System.out.println("=== Smart Grid Electricity Billing ===");
        int billSeq = 1;
        for (int i = 0; i < consumers.length; i++) {
            double baseRate = rateForCategory(categories[i]);
            double multiplier = slabMultiplier(units[i]);

            // Widening: int units[i] automatically promoted to double in arithmetic
            double exactAmount = units[i] * baseRate * multiplier;

            // Narrowing: explicit cast truncates fractional part
            int roundedPayable = (int) Math.round(exactAmount);
            String usageTag = roundedPayable > 2000 ? "HIGH" : "NORMAL";

            // Post-increment prints current sequence then increments
            System.out.printf(
                    "Bill #%d | %-11s | Cat: %-5s | Units: %3d | Exact: %8.2f | Payable: %4d | Tag: %s%n",
                    billSeq++, consumers[i], categories[i], units[i], exactAmount, roundedPayable, usageTag
            );
        }

        // Pre vs Post increment demonstration
        int step = 5;
        int expr = step++ + ++step; // 5 + 7 = 12, step becomes 7
        System.out.println("\nIncrement Check: step++ + ++step (start 5) = " + expr + ", final step = " + step);

        // Narrowing overflow vs safe clamping
        int sensorReading = 130;
        byte rawOverflow = (byte) sensorReading; // overflows to -126
        byte safeValue = clampToByte(sensorReading);
        System.out.println("Narrowing 130 -> raw (byte) overflow: " + rawOverflow + ", clamped: " + safeValue);
    }
}

