// Problem 1.5: Primitive and Non-Primitive Data Types
// Declare variables for a student's age (byte), roll number (int), GPA (double), grade (char), pass status (boolean), and name (String), then print them.

public class DataTypesDemo {
    public static void main(String[] args) {
        byte age = 20;
        int roll = 1042;
        double gpa = 8.92;
        char grade = 'A';
        boolean passed = true;
        String name = "Riya"; // non-primitive reference
        System.out.printf("%s (%d) | Age:%d | GPA:%.2f | Grade:%c | Passed:%b%n",
                name, roll, age, gpa, grade, passed);
    }
}
