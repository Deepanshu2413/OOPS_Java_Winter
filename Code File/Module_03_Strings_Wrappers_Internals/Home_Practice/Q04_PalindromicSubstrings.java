// Module 3 — Home Practice Q4: String Palindromes
// CodeChef URL: https://www.codechef.com/problems/STRPALIN
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            String a = sc.next();
            String b = sc.next();
            boolean[] seen = new boolean[26];
            for (int i = 0; i < a.length(); i++) seen[a.charAt(i) - 'a'] = true;
            boolean ok = false;
            for (int i = 0; i < b.length(); i++) {
                if (seen[b.charAt(i) - 'a']) {
                    ok = true;
                    break;
                }
            }
            sb.append(ok ? "Yes" : "No").append('\n');
        }
        System.out.print(sb);
    }
}
