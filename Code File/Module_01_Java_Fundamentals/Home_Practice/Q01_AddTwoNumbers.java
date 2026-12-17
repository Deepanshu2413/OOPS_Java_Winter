// Module 1 — Home Practice Q1: Add Two Numbers
// CodeChef URL: https://www.codechef.com/problems/FLOW001
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            sb.append(a + b).append('\n');
        }
        System.out.print(sb);
    }
}
