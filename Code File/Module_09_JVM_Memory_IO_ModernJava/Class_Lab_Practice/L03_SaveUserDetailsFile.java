// Module 9 — Class Lab Q3: Save User Details
// CodeChef URL: https://www.codechef.com/learn/course/java/JAVANEW31/problems/TWOLMM23
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.io.FileWriter;
import java.io.IOException;

class Codechef {
    public static void saveUserDetails(String filepath, String content) {
        try {
            FileWriter writer = new FileWriter(filepath);
            writer.write(content);
            writer.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }

    public static void main(String[] args) throws java.lang.Exception {
        String content = "{name : Test, age: 45, city: London}";
        String filepath = "/home/chef/workspace/userDetails.txt";
        saveUserDetails(filepath, content);
    }
}
