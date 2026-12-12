// Problem 2.3: Inheritance
// Create a Vehicle -> Car -> ElectricCar multilevel hierarchy where each constructor prints its class name via super() chaining.

class VehicleBase { VehicleBase() { System.out.print("Vehicle -> "); } }
class CarBase extends VehicleBase { CarBase() { System.out.print("Car -> "); } }
class ElectricCar extends CarBase { ElectricCar() { System.out.println("ElectricCar"); } }
public class InheritanceChain {
    public static void main(String[] args) { new ElectricCar(); }
}
