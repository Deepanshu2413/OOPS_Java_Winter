// Problem 1.3: Java Compilation and Execution Process
// Create a class Greeting that accepts command-line arguments (args) and prints a greeting or a fallback message if none are passed.

public class Greeting {
    public static void main(String[] args) {
        String target = (args.length > 0) ? args[0] : "World";
        System.out.println("Compiled & executed: Hello, " + target + "!");
    }
}
