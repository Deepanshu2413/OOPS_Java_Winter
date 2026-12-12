// Problem 1.7: Control Statements and Loops
// Write a program using a switch expression to return the day type (Weekday/Weekend) and a for loop to print the sum of even numbers from 1 to 20.

public class ControlAndLoops {
    public static void main(String[] args) {
        int day = 6;
        String kind = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid";
        };
        int evenSum = 0;
        for (int i = 2; i <= 20; i += 2) evenSum += i;
        System.out.println("Day " + day + " is " + kind + " | Sum of evens 1..20 = " + evenSum);
    }
}
