import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lab03_ParkingLotLLDAndUnitTests {

    enum VehicleType { BIKE, CAR, TRUCK }

    record Vehicle(String plate, VehicleType type) {}

    static class ParkingSpot {
        final int id;
        final VehicleType type;
        private boolean occupied = false;

        ParkingSpot(int id, VehicleType type) {
            this.id = id;
            this.type = type;
        }

        boolean isFree() { return !occupied; }
        void occupy() { this.occupied = true; }
        void release() { this.occupied = false; }
    }

    record Ticket(String ticketId, Vehicle vehicle, ParkingSpot spot, LocalDateTime entryTime) {}

    interface FeeStrategy {
        double calculate(VehicleType type, Duration duration);
    }

    static class HourlyFeeStrategy implements FeeStrategy {
        @Override
        public double calculate(VehicleType type, Duration duration) {
            long hours = Math.max(1, (long) Math.ceil(duration.toMinutes() / 60.0));
            double rate = switch (type) {
                case BIKE -> 20.0;
                case CAR -> 50.0;
                case TRUCK -> 100.0;
            };
            return hours * rate;
        }
    }

    static class ParkingLot {
        private final List<ParkingSpot> spots;
        private final FeeStrategy feeStrategy;
        private final Map<String, Ticket> activeTickets = new HashMap<>();
        private int seq = 1;

        ParkingLot(List<ParkingSpot> spots, FeeStrategy feeStrategy) {
            this.spots = List.copyOf(spots);
            this.feeStrategy = feeStrategy;
        }

        Ticket park(Vehicle vehicle, LocalDateTime entryTime) {
            for (ParkingSpot spot : spots) {
                if (spot.type == vehicle.type() && spot.isFree()) {
                    spot.occupy();
                    Ticket ticket = new Ticket("T-" + (seq++), vehicle, spot, entryTime);
                    activeTickets.put(ticket.ticketId(), ticket);
                    return ticket;
                }
            }
            throw new IllegalStateException("No free spot for " + vehicle.type());
        }

        double exit(String ticketId, LocalDateTime exitTime) {
            Ticket ticket = activeTickets.remove(ticketId);
            if (ticket == null) {
                throw new IllegalArgumentException("Invalid or already exited ticket: " + ticketId);
            }
            if (exitTime.isBefore(ticket.entryTime())) {
                activeTickets.put(ticketId, ticket);
                throw new IllegalArgumentException("Exit time cannot precede entry time");
            }
            ticket.spot().release();
            return feeStrategy.calculate(ticket.vehicle().type(), Duration.between(ticket.entryTime(), exitTime));
        }
    }

    // --- Lightweight Arrange-Act-Assert Unit Test Harness ---
    static void assertEquals(double expected, double actual, String msg) {
        if (Math.abs(expected - actual) > 1e-6) {
            throw new AssertionError(msg + " | expected=" + expected + ", actual=" + actual);
        }
    }

    static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    static void assertThrows(Class<? extends Throwable> expectedType, Runnable action, String msg) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) return;
            throw new AssertionError(msg + " | wrong exception: " + t);
        }
        throw new AssertionError(msg + " | expected " + expectedType.getSimpleName() + " but nothing was thrown");
    }

    static void shouldParkVehicleAndOccupyMatchingSpot() {
        // Arrange
        ParkingSpot carSpot = new ParkingSpot(1, VehicleType.CAR);
        ParkingLot lot = new ParkingLot(List.of(carSpot), new HourlyFeeStrategy());
        LocalDateTime now = LocalDateTime.of(2026, 12, 12, 10, 0);
        // Act
        Ticket t = lot.park(new Vehicle("KA01AB1234", VehicleType.CAR), now);
        // Assert
        assertTrue(!carSpot.isFree(), "Spot should be marked occupied");
        assertEquals(1, t.spot().id, "Assigned spot id mismatch");
    }

    static void shouldCalculateHourlyFeeCorrectlyOnExit() {
        // Arrange
        ParkingSpot carSpot = new ParkingSpot(1, VehicleType.CAR);
        ParkingLot lot = new ParkingLot(List.of(carSpot), new HourlyFeeStrategy());
        LocalDateTime in = LocalDateTime.of(2026, 12, 12, 10, 0);
        Ticket t = lot.park(new Vehicle("KA01AB1234", VehicleType.CAR), in);
        // Act (2 hours 15 mins -> rounds up to 3 hours * 50 = 150)
        double fee = lot.exit(t.ticketId(), in.plusHours(2).plusMinutes(15));
        // Assert
        assertEquals(150.0, fee, "Hourly fee mismatch");
        assertTrue(carSpot.isFree(), "Spot should be freed after exit");
    }

    static void shouldThrowWhenNoMatchingSpotIsAvailable() {
        // Arrange
        ParkingLot lot = new ParkingLot(List.of(new ParkingSpot(1, VehicleType.BIKE)), new HourlyFeeStrategy());
        LocalDateTime now = LocalDateTime.of(2026, 12, 12, 10, 0);
        // Act & Assert
        assertThrows(IllegalStateException.class,
                () -> lot.park(new Vehicle("MH12CD9999", VehicleType.TRUCK), now),
                "Expected full-lot exception");
    }

    static void shouldThrowOnDuplicateOrInvalidTicketExit() {
        // Arrange
        ParkingLot lot = new ParkingLot(List.of(new ParkingSpot(1, VehicleType.BIKE)), new HourlyFeeStrategy());
        LocalDateTime now = LocalDateTime.of(2026, 12, 12, 10, 0);
        Ticket t = lot.park(new Vehicle("DL01XY1111", VehicleType.BIKE), now);
        lot.exit(t.ticketId(), now.plusMinutes(30));
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> lot.exit(t.ticketId(), now.plusMinutes(45)),
                "Expected invalid ticket exception on second exit");
    }

    public static void main(String[] args) {
        Map<String, Runnable> tests = Map.of(
                "shouldParkVehicleAndOccupyMatchingSpot", Lab03_ParkingLotLLDAndUnitTests::shouldParkVehicleAndOccupyMatchingSpot,
                "shouldCalculateHourlyFeeCorrectlyOnExit", Lab03_ParkingLotLLDAndUnitTests::shouldCalculateHourlyFeeCorrectlyOnExit,
                "shouldThrowWhenNoMatchingSpotIsAvailable", Lab03_ParkingLotLLDAndUnitTests::shouldThrowWhenNoMatchingSpotIsAvailable,
                "shouldThrowOnDuplicateOrInvalidTicketExit", Lab03_ParkingLotLLDAndUnitTests::shouldThrowOnDuplicateOrInvalidTicketExit
        );

        int passed = 0;
        System.out.println("=== Parking Lot LLD Unit Test Suite ===");
        for (var entry : tests.entrySet()) {
            entry.getValue().run();
            System.out.println("[PASS] " + entry.getKey());
            passed++;
        }
        System.out.printf("Summary: %d/%d tests passed.%n", passed, tests.size());
    }
}

