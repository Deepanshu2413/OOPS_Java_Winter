// Problem 2.2: Encapsulation
// Create a Thermostat class keeping temperatureCelsius private with a setter rejecting values below -50 or above 100.

public class Thermostat {
    private double temperatureCelsius = 22.0;
    public double getTemperatureCelsius() { return temperatureCelsius; }
    public void setTemperatureCelsius(double temp) {
        if (temp < -50 || temp > 100) throw new IllegalArgumentException("Out of range: " + temp);
        this.temperatureCelsius = temp;
    }
    public static void main(String[] args) {
        Thermostat t = new Thermostat(); t.setTemperatureCelsius(25.5);
        System.out.println("Temp: " + t.getTemperatureCelsius());
    }
}
