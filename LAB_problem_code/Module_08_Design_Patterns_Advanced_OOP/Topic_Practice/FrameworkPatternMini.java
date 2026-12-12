// Problem 8.13: Design Patterns in Real-World Java Frameworks
// Demonstrate Java's built-in Decorator pattern using BufferedReader wrapping StringReader (or FileReader).

import java.io.*;
public class FrameworkPatternMini {
    public static void main(String[] args) throws IOException {
        try (var br = new BufferedReader(new StringReader("Line1\nLine2"))) {
            System.out.println("First line via Decorator: " + br.readLine());
        }
    }
}
