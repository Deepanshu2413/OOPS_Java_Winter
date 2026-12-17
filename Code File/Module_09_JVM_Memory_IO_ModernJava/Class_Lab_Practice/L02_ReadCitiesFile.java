// Module 9 — Class Lab Q2: Read Cities File
// CodeChef URL: https://www.codechef.com/learn/course/java/JAVANEW31/problems/TWOLMM15
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

class Codechef {
    public static void readFile(String filePath) {
        try {
            ArrayList<String> lines = new ArrayList<>(Files.readAllLines(Paths.get(filePath)));
            for (int i = 0; i < lines.size(); i++) {
                System.out.println(lines.get(i));
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String filePath = "cities.txt";
        readFile(filePath);
    }
}
