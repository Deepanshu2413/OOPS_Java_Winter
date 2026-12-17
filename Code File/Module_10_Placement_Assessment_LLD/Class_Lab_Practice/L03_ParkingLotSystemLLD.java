// Module 10 — Class Lab Q3: Implementation - Parking Lot System
// CodeChef URL: https://www.codechef.com/practice/course/lld/LLDPROJ01/problems/LLDPROB016
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        System.out.println("--- Booting up Parking Lot System ---");
        FeeCalculator calculator = new FeeCalculator();
        ParkingLot lot = new ParkingLot(calculator);

        lot.addSpot(new SmallSpot(1));
        lot.addSpot(new MediumSpot(2));
        lot.addSpot(new MediumSpot(3));
        lot.addSpot(new LargeSpot(4));

        Vehicle car1 = new Car("ABC-123");
        Vehicle car2 = new Car("XYZ-987");
        Vehicle car3 = new Car("FALLBACK-1");
        Vehicle truck1 = new Truck("BIG-BOY");

        try {
            System.out.println("\n[Attempting to park Car 1]");
            lot.parkVehicle(car1);

            System.out.println("\n[Attempting to park Car 2]");
            lot.parkVehicle(car2);

            System.out.println("\n[Attempting to park Car 3 - Cascading to Large]");
            lot.parkVehicle(car3);

            System.out.println("\n[Attempting to park Truck 1 - Should Fail]");
            lot.parkVehicle(truck1);
        } catch (NoSpotAvailableException e) {
            System.out.println("System Alert: " + e.getMessage());
        }
    }
}

enum VehicleType { MOTORCYCLE, CAR, TRUCK }
enum SpotType { SMALL, MEDIUM, LARGE }

class NoSpotAvailableException extends Exception {
    public NoSpotAvailableException(String message) { super(message); }
}

abstract class Vehicle {
    private String licensePlate;
    private VehicleType type;

    public Vehicle(String licensePlate, VehicleType type) {
        this.licensePlate = licensePlate;
        this.type = type;
    }

    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType() { return type; }
}

class Motorcycle extends Vehicle {
    public Motorcycle(String licensePlate) { super(licensePlate, VehicleType.MOTORCYCLE); }
}

class Car extends Vehicle {
    public Car(String licensePlate) { super(licensePlate, VehicleType.CAR); }
}

class Truck extends Vehicle {
    public Truck(String licensePlate) { super(licensePlate, VehicleType.TRUCK); }
}

abstract class ParkingSpot {
    private int spotNumber;
    private SpotType type;
    private boolean isFree;
    private Vehicle parkedVehicle;

    public ParkingSpot(int spotNumber, SpotType type) {
        this.spotNumber = spotNumber;
        this.type = type;
        this.isFree = true;
    }

    public int getSpotNumber() { return spotNumber; }
    public SpotType getType() { return type; }
    public boolean isFree() { return isFree; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }
    public abstract boolean canFitVehicle(Vehicle vehicle);

    public void park(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.isFree = false;
    }

    public void removeVehicle() {
        this.parkedVehicle = null;
        this.isFree = true;
    }
}

class SmallSpot extends ParkingSpot {
    public SmallSpot(int spotNumber) { super(spotNumber, SpotType.SMALL); }
    @Override public boolean canFitVehicle(Vehicle v) { return v.getType() == VehicleType.MOTORCYCLE; }
}

class MediumSpot extends ParkingSpot {
    public MediumSpot(int spotNumber) { super(spotNumber, SpotType.MEDIUM); }
    @Override public boolean canFitVehicle(Vehicle v) {
        return v.getType() == VehicleType.CAR || v.getType() == VehicleType.MOTORCYCLE;
    }
}

class LargeSpot extends ParkingSpot {
    public LargeSpot(int spotNumber) { super(spotNumber, SpotType.LARGE); }
    @Override public boolean canFitVehicle(Vehicle v) { return true; }
}

class Ticket {
    private String ticketId;
    private int spotNumber;
    private SpotType spotType;
    private long entryTime;

    public Ticket(int spotNumber, SpotType spotType) {
        this.ticketId = UUID.randomUUID().toString().substring(0, 8);
        this.spotNumber = spotNumber;
        this.spotType = spotType;
        this.entryTime = System.currentTimeMillis();
    }

    public String getTicketId() { return ticketId; }
    public int getSpotNumber() { return spotNumber; }
    public SpotType getSpotType() { return spotType; }
    public long getEntryTime() { return entryTime; }
}

class FeeCalculator {
    private static final double HOURLY_RATE = 10.0;
    public double calculateFee(long entryTime) { return 2 * HOURLY_RATE; }
}

class ParkingLot {
    private Map<SpotType, Queue<ParkingSpot>> availableSpots;
    private Map<Integer, ParkingSpot> allSpotsDirectory;
    private FeeCalculator feeCalculator;

    public ParkingLot(FeeCalculator feeCalculator) {
        this.feeCalculator = feeCalculator;
        this.availableSpots = new HashMap<>();
        this.allSpotsDirectory = new HashMap<>();
        for (SpotType type : SpotType.values()) {
            availableSpots.put(type, new LinkedList<>());
        }
    }

    public void addSpot(ParkingSpot spot) {
        availableSpots.get(spot.getType()).add(spot);
        allSpotsDirectory.put(spot.getSpotNumber(), spot);
    }

    private List<SpotType> getSearchPath(VehicleType type) {
        switch (type) {
            case MOTORCYCLE: return Arrays.asList(SpotType.SMALL, SpotType.MEDIUM, SpotType.LARGE);
            case CAR: return Arrays.asList(SpotType.MEDIUM, SpotType.LARGE);
            default: return Arrays.asList(SpotType.LARGE);
        }
    }

    public Ticket parkVehicle(Vehicle vehicle) throws NoSpotAvailableException {
        for (SpotType spotType : getSearchPath(vehicle.getType())) {
            Queue<ParkingSpot> suitableSpots = availableSpots.get(spotType);
            if (!suitableSpots.isEmpty()) {
                ParkingSpot spot = suitableSpots.poll();
                spot.park(vehicle);
                System.out.println(vehicle.getType() + " parked at " + spotType + " Spot " + spot.getSpotNumber());
                return new Ticket(spot.getSpotNumber(), spot.getType());
            }
        }
        throw new NoSpotAvailableException("Lot Full: No available spots for vehicle type " + vehicle.getType());
    }

    public double processExit(Ticket ticket) {
        ParkingSpot spot = allSpotsDirectory.get(ticket.getSpotNumber());
        if (spot != null && !spot.isFree()) {
            System.out.println("Vehicle leaving Spot " + spot.getSpotNumber());
            spot.removeVehicle();
            availableSpots.get(spot.getType()).add(spot);
            return feeCalculator.calculateFee(ticket.getEntryTime());
        }
        return 0.0;
    }
}
