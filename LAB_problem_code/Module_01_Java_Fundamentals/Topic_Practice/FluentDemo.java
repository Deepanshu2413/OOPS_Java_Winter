// Problem 1.13: this and static Keywords
// Create a fluent UserBuilder using 'return this;' for method chaining and a static block to print startup configuration.

public class FluentDemo {
    static { System.out.println("Static block loaded."); }
    private String name = "Guest";
    FluentDemo setName(String name) { this.name = name; return this; }
    void show() { System.out.println("User: " + name); }
    public static void main(String[] args) { new FluentDemo().setName("Kabir").show(); }
}
