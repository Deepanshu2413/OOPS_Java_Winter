// Module 3 — Home Practice Q3: Two Strings
// CodeChef URL: https://www.codechef.com/problems/TWOSTR
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            String x = sc.next();
            String y = sc.next();
            boolean match = true;
            for (int i = 0; i < x.length(); i++) {
                char a = x.charAt(i), b = y.charAt(i);
                if (a != '?' && b != '?' && a != b) {
                    match = false;
                    break;
                }
            }
            sb.append(match ? "Yes" : "No").append('\n');
        }
        System.out.print(sb);
    }
}
