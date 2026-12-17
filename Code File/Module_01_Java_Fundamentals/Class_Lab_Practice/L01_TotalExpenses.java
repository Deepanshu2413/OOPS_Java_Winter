// Module 1 — Class Lab Q1: Total Expenses
// CodeChef URL: https://www.codechef.com/problems/FLOW009
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.util.Locale;
import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            long quantity = sc.nextLong();
            long price = sc.nextLong();
            double total = quantity * (double) price;
            if (quantity > 1000) {
                total *= 0.90;
            }
            sb.append(String.format(Locale.US, "%.6f%n", total));
        }
        System.out.print(sb);
        sc.close();
    }
}
