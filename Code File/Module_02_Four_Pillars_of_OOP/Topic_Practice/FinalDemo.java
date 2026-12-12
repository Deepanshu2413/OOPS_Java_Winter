// Problem 2.9: The final Keyword
// Show a final class Constants, a final method rules(), and a final List reference whose elements can still be added.

import java.util.*;
final class Constants { static final int MAX_USERS = 100; }
class Policy { final void rules() { System.out.println("Fixed rule"); } }
public class FinalDemo {
    public static void main(String[] args) {
        final List<String> items = new ArrayList<>();
        items.add("Allowed"); // object mutated, reference stays fixed
        System.out.println(Constants.MAX_USERS + " -> " + items);
    }
}
