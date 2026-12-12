// Problem 7.12: Introduction to Low-Level Design (LLD)
// Sketch core Elevator entities (Direction enum, Request record, Elevator class) with a moveTo() method.

enum Dir { UP, DOWN, IDLE }
record ElevReq(int floor) {}
class Elevator {
    int currentFloor = 0; Dir dir = Dir.IDLE;
    void moveTo(ElevReq r) { dir = r.floor() > currentFloor ? Dir.UP : Dir.DOWN; currentFloor = r.floor(); }
}
public class MiniLld {
    public static void main(String[] args) {
        var e = new Elevator(); e.moveTo(new ElevReq(5)); System.out.println("Floor=" + e.currentFloor + " " + e.dir);
    }
}
