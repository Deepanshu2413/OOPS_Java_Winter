// Problem 1.15: Packages and Imports
// Demonstrate using explicit class import (java.time.LocalDate) and static import (java.lang.Math.*) to compute a circle area and today's date.

import java.time.LocalDate;
import static java.lang.Math.*;
public class ImportsDemo {
    public static void main(String[] args) {
        double area = PI * pow(5.0, 2);
        System.out.printf("Date: %s | Area(r=5): %.2f%n", LocalDate.now(), area);
    }
}
