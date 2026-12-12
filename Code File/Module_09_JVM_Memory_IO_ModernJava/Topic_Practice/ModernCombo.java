// Problem 9.14: Modern Java Features
// Use Java 15 text blocks, Java 16 record, and Java 21 pattern-matching switch together.

record UserCard(String name, int score) {}
public class ModernCombo {
    public static void main(String[] args) {
        Object o = new UserCard("Asha", 95);
        String msg = switch (o) {
            case UserCard(var n, int s) when s >= 90 -> "Topper: " + n;
            default -> "Member";
        };
        System.out.println("""
                Result: %s""".formatted(msg));
    }
}
