// Problem 5.16: Java Date and Time API Fundamentals
// Compute the number of days between 2026-12-12 and 2027-01-01 using LocalDate and ChronoUnit.DAYS.

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class DateTimeDemo {
    public static void main(String[] args) {
        long days = ChronoUnit.DAYS.between(LocalDate.of(2026, 12, 12), LocalDate.of(2027, 1, 1));
        System.out.println("Days until New Year: " + days);
    }
}
