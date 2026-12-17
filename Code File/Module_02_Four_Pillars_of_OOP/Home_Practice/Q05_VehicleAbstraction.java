// Module 2 — Home Practice Q5: Vehicle Abstraction
// CodeChef URL: https://www.codechef.com/learn/course/oops-java/CBSTBY/problems/NAJKFV05
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

class Codechef {
    public static void main(String[] args) {
        Vehicle myVehicle = new Vehicle();
        myVehicle.startEngine();

        Car myCar = new Car();
        myCar.startEngine();

        Motorcycle myMotorcycle = new Motorcycle();
        myMotorcycle.startEngine();
    }
}

class Vehicle {
    public void startEngine() {
        System.out.println("Vehicle engine starting...");
    }
}

class Car extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Car engine starting with a roar...");
    }
}

class Motorcycle extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine starting with a vroom...");
    }
}
