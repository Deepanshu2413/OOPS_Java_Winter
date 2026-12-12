// Problem 3.4: String Comparison Using == and equals()
// Safely check if an unknown nullable input equals "admin" (case-insensitive) and compare "apple" vs "banana" lexicographically.

public class StrCompare {
    public static void main(String[] args) {
        String input = null;
        System.out.println("Is admin: " + "admin".equalsIgnoreCase(input));
        System.out.println("apple vs banana: " + "apple".compareTo("banana"));
    }
}
