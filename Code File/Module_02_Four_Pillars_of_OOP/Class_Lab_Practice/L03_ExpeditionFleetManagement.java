// Module 2 — Class Lab Q3: Expedition Fleet Management
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND03
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int q = scanner.nextInt();

        Vehicle[] vehicles = new Vehicle[n];
        Map<Integer, Integer> index = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            long battery = scanner.nextLong();
            long capacity = scanner.nextLong();
            vehicles[i] = new Vehicle(id, battery, capacity);
            index.put(id, i);
        }

        FleetService policy = new StandardService();
        StringBuilder output = new StringBuilder();

        for (int k = 0; k < q; k++) {
            String command = scanner.next();
            switch (command) {
                case "RECHARGE": {
                    int id = scanner.nextInt();
                    long amount = scanner.nextLong();
                    Vehicle v = vehicles[index.get(id)];
                    v.recharge(amount);
                    output.append(v.getBattery()).append('\n');
                    break;
                }
                case "TRAVEL": {
                    int id = scanner.nextInt();
                    long distance = scanner.nextLong();
                    Vehicle v = vehicles[index.get(id)];
                    output.append(v.travel(distance) ? v.getBattery() : "INSUFFICIENT").append('\n');
                    break;
                }
                case "PAIR": {
                    int first = scanner.nextInt();
                    int second = scanner.nextInt();
                    output.append(FleetUtils.combinedBattery(vehicles[index.get(first)], vehicles[index.get(second)])).append('\n');
                    break;
                }
                case "TRANSFER": {
                    int source = scanner.nextInt();
                    int destination = scanner.nextInt();
                    long amount = scanner.nextLong();
                    output.append(FleetUtils.transfer(vehicles[index.get(source)], vehicles[index.get(destination)], amount) ? "MOVED" : "REJECTED").append('\n');
                    break;
                }
                case "MODE": {
                    String mode = scanner.next();
                    if (mode.equals("STANDARD")) {
                        policy = new StandardService();
                    } else {
                        long reserve = scanner.nextLong();
                        policy = new ReserveService(reserve);
                    }
                    output.append("OK\n");
                    break;
                }
                case "SCORE": {
                    int id = scanner.nextInt();
                    output.append(policy.score(vehicles[index.get(id)])).append('\n');
                    break;
                }
                case "GET": {
                    int id = scanner.nextInt();
                    Vehicle v = vehicles[index.get(id)];
                    output.append(v.getId()).append(' ').append(v.getBattery()).append(' ').append(v.getCapacity()).append('\n');
                    break;
                }
            }
        }
        System.out.print(output);
        scanner.close();
    }
}

class Vehicle {
    private int id;
    private long battery;
    private long capacity;

    public Vehicle(int id, long battery, long capacity) {
        this.id = id;
        this.battery = battery;
        this.capacity = capacity;
    }

    public int getId() { return this.id; }
    public long getBattery() { return this.battery; }
    public long getCapacity() { return this.capacity; }

    public void recharge(long amount) {
        this.battery += Math.min(amount, this.capacity - this.battery);
    }

    public boolean travel(long distance) {
        if (distance > this.battery) return false;
        this.battery -= distance;
        return true;
    }
}

abstract class FleetService {
    public abstract long score(Vehicle vehicle);
}

class StandardService extends FleetService {
    @Override
    public long score(Vehicle vehicle) {
        return vehicle.getBattery();
    }
}

class ReserveService extends FleetService {
    private long reserve;

    public ReserveService(long reserve) {
        this.reserve = reserve;
    }

    @Override
    public long score(Vehicle vehicle) {
        return Math.max(0L, vehicle.getBattery() - reserve);
    }
}

class FleetUtils {
    public static long combinedBattery(Vehicle first, Vehicle second) {
        return first.getBattery() + second.getBattery();
    }

    public static boolean transfer(Vehicle source, Vehicle destination, long amount) {
        if (source == destination) return true;
        if (source.getBattery() < amount) return false;
        if (destination.getCapacity() - destination.getBattery() < amount) return false;
        source.travel(amount);
        destination.recharge(amount);
        return true;
    }
}
