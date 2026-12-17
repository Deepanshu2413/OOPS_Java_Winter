// Module 3 — Home Practice Q1: Lapindromes
// CodeChef URL: https://www.codechef.com/problems/LAPIN
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Arrays;
import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            String s = sc.next();
            int n = s.length();
            int[] left = new int[26];
            int[] right = new int[26];
            for (int i = 0; i < n / 2; i++) {
                left[s.charAt(i) - 'a']++;
                right[s.charAt(n - 1 - i) - 'a']++;
            }
            sb.append(Arrays.equals(left, right) ? "YES" : "NO").append('\n');
        }
        System.out.print(sb);
    }
}
