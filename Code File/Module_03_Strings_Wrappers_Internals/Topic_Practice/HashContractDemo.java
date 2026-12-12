// Problem 3.9: Contract Between equals() and hashCode()
// Implement a Point2D class overriding both equals() and hashCode() and verify HashSet.contains(new Point2D(3, 4)) returns true.

import java.util.*;
class Point2D {
    final int x, y;
    Point2D(int x, int y) { this.x = x; this.y = y; }
    @Override public boolean equals(Object o) { return o instanceof Point2D p && x == p.x && y == p.y; }
    @Override public int hashCode() { return Objects.hash(x, y); }
}
public class HashContractDemo {
    public static void main(String[] args) {
        Set<Point2D> set = new HashSet<>(); set.add(new Point2D(3, 4));
        System.out.println("Contains (3,4): " + set.contains(new Point2D(3, 4)));
    }
}
