// Module 2 — Home Practice Q4: Cricket Ranking
// CodeChef URL: https://www.codechef.com/START6C/problems/CRICRANK
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int r1 = sc.nextInt(), w1 = sc.nextInt(), c1 = sc.nextInt();
            int r2 = sc.nextInt(), w2 = sc.nextInt(), c2 = sc.nextInt();
            int scoreA = (r1 > r2 ? 1 : 0) + (w1 > w2 ? 1 : 0) + (c1 > c2 ? 1 : 0);
            sb.append(scoreA >= 2 ? "A" : "B").append('\n');
        }
        System.out.print(sb);
    }
}
