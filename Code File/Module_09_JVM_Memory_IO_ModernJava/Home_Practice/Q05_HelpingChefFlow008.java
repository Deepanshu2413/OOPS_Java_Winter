// Module 9 — Home Practice Q5: First and Last Digit
// CodeChef URL: https://www.codechef.com/problems/FLOW008
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

// CodeChef FLOW008 ("Helping Chef")
class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            sb.append(n < 10 ? "Thanks for helping Chef!" : "-1").append('\n');
        }
        System.out.print(sb);
    }
}
