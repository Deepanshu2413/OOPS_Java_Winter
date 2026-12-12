// Problem 5.17: Records and Modern Java Language Features
// Define a record Coordinates(double lat, double lon) with a compact constructor validating latitude in [-90, 90].

record Coordinates(double lat, double lon) {
    Coordinates { if (lat < -90 || lat > 90) throw new IllegalArgumentException("Bad lat"); }
}
public class RecordDemo {
    public static void main(String[] args) { System.out.println(new Coordinates(28.61, 77.20)); }
}
