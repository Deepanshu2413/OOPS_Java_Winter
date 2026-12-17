// Module 8 — Home Practice Q3: Age Category
// CodeChef URL: https://www.codechef.com/COMA2022/problems/AGECAT1
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int age = sc.nextInt();
            if (age <= 18) sb.append("Children");
            else if (age <= 55) sb.append("Citizens");
            else sb.append("Senior Citizens");
            sb.append('\n');
        }
        System.out.print(sb);
    }
}
