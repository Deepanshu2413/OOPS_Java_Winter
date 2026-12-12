// Problem 9.13: Try-with-Resources
// Open two AutoCloseable resources in one try header and verify reverse close order (second closes first).

class NamedRes implements AutoCloseable {
    final String n; NamedRes(String n) { this.n = n; }
    @Override public void close() { System.out.println("Closed " + n); }
}
public class ReverseCloseOrder {
    public static void main(String[] args) {
        try (var r1 = new NamedRes("First"); var r2 = new NamedRes("Second")) {}
    }
}
