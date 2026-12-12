// Problem 7.5: Composition over Inheritance
// Compose an EngineBehavior interface inside Vehicle instead of subclassing every engine combination.

interface EngineMode { String start(); }
class VehicleComp {
    private EngineMode mode;
    VehicleComp(EngineMode m) { this.mode = m; }
    void setMode(EngineMode m) { this.mode = m; }
    void drive() { System.out.println(mode.start()); }
}
public class CompOverInh {
    public static void main(String[] args) {
        VehicleComp v = new VehicleComp(() -> "Electric Silent"); v.drive();
        v.setMode(() -> "Hybrid Boost"); v.drive();
    }
}
