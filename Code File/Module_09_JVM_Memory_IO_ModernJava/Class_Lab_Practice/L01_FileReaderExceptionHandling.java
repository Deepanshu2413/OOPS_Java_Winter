// Module 9 — Class Lab Q1: File Reader with Exception Handling
// CodeChef URL: https://www.codechef.com/learn/course/advanced-java/AJPCBP/problems/MLRHZM03
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

class Codechef {
    public static String readFileSafely(Path path) {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (sb.length() > 0) sb.append('\n');
                sb.append(line);
            }
        } catch (IOException e) {
            return "Handled missing file safely.";
        }
        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        System.out.println(readFileSafely(Path.of("non_existent_sample_xyz.txt")));
        Path temp = Files.createTempFile("cc_reader_", ".txt");
        try {
            Files.writeString(temp, "Line 1: Welcome to Java NIO!", StandardCharsets.UTF_8);
            System.out.println(readFileSafely(temp));
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
