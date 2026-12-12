// Problem 3.1: Java String and Immutability
// Prove String immutability by calling toUpperCase() and replace() on "java" without and with reassignment.

public class StrImmut {
    public static void main(String[] args) {
        String s = "java";
        s.toUpperCase();
        System.out.println("Unchanged: " + s);
        s = s.toUpperCase().replace("J", "Y");
        System.out.println("Reassigned: " + s);
    }
}
