// Problem 8.4: Behavioral Patterns
// Implement an Observer PriceAlert subscribed to a StockTicker subject.

import java.util.*;
interface StockObs { void onPrice(double p); }
class Ticker {
    private final List<StockObs> list = new ArrayList<>();
    void sub(StockObs o) { list.add(o); }
    void update(double p) { list.forEach(o -> o.onPrice(p)); }
}
public class ObserverMini {
    public static void main(String[] args) {
        Ticker t = new Ticker(); t.sub(p -> System.out.println("Alert price=" + p)); t.update(1450.0);
    }
}
