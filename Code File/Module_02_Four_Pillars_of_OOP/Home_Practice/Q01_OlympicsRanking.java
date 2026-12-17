// Module 2 — Home Practice Q1: Olympics Ranking
// CodeChef URL: https://www.codechef.com/problems/OLYRANK
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int total1 = sc.nextInt() + sc.nextInt() + sc.nextInt();
            int total2 = sc.nextInt() + sc.nextInt() + sc.nextInt();
            sb.append(total1 > total2 ? 1 : 2).append('\n');
        }
        System.out.print(sb);
    }
}
