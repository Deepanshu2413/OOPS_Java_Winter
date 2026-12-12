// Problem 9.9: Java I/O and NIO Fundamentals
// Create a temp file via NIO.2 Files.createTempFile, write a string, read it back, and delete it.

import java.nio.file.*;
public class NioQuick {
    public static void main(String[] args) throws Exception {
        Path p = Files.createTempFile("nio_", ".txt");
        Files.writeString(p, "Hello NIO.2");
        System.out.println(Files.readString(p));
        Files.deleteIfExists(p);
    }
}
