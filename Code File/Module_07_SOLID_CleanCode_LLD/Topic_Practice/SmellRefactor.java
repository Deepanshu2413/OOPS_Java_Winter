// Problem 7.13: Refactoring and Code Smells
// Eliminate a switch-on-type smell using a Map<String, Discount> strategy lookup.

import java.util.Map;
interface Disc { double apply(double p); }
public class SmellRefactor {
    public static void main(String[] args) {
        Map<String, Disc> map = Map.of("GOLD", p -> p * 0.7, "SILVER", p -> p * 0.85);
        System.out.println("GOLD price: " + map.get("GOLD").apply(1000));
    }
}
