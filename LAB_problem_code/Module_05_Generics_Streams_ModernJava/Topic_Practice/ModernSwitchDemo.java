// Problem 5.18: Overview of Java 17, Java 21 and Java 25
// Use Java 17 sealed interfaces + Java 21 pattern-matching switch with a guard to compute shape areas.

sealed interface SShape permits SCircle, SRect {}
record SCircle(double r) implements SShape {}
record SRect(double w, double h) implements SShape {}
public class ModernSwitchDemo {
    static double area(SShape s) {
        return switch (s) {
            case SCircle c -> Math.PI * c.r() * c.r();
            case SRect r when r.w() == r.h() -> r.w() * r.w();
            case SRect r -> r.w() * r.h();
        };
    }
    public static void main(String[] args) { System.out.println(area(new SRect(4, 4))); }
}
