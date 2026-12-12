// Problem 9.11: File Handling Using Java
// Use java.nio.file.Files.write and Files.readAllLines on a temporary file to process multiple lines.

import java.nio.file.*;
import java.util.List;
public class FileLinesDemo {
    public static void main(String[] args) throws Exception {
        Path p = Files.createTempFile("lines_", ".txt");
        Files.write(p, List.of("Alpha", "Beta"));
        System.out.println("Lines read: " + Files.readAllLines(p));
        Files.deleteIfExists(p);
    }
}
