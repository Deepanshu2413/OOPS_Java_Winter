// Problem 8.2: Creational Patterns
// Implement a fluent Builder for an immutable Meal(drink, mainDish) object.

final class Meal {
    final String drink, mainDish;
    private Meal(String d, String m) { drink = d; mainDish = m; }
    static class Builder {
        String d = "Water", m = "Pasta";
        Builder drink(String d) { this.d = d; return this; }
        Builder mainDish(String m) { this.m = m; return this; }
        Meal build() { return new Meal(d, m); }
    }
}
public class BuilderMini {
    public static void main(String[] args) {
        Meal m = new Meal.Builder().drink("Coffee").build();
        System.out.println(m.drink + " + " + m.mainDish);
    }
}
