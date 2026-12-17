// Module 3 — Home Practice Q2: Chef and String
// CodeChef URL: https://www.codechef.com/problems/CHEFSTLT
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            String s1 = sc.next();
            String s2 = sc.next();
            int minDiff = 0, maxDiff = 0;
            for (int i = 0; i < s1.length(); i++) {
                char c1 = s1.charAt(i), c2 = s2.charAt(i);
                if (c1 == '?' || c2 == '?') {
                    maxDiff++;
                } else if (c1 != c2) {
                    minDiff++;
                    maxDiff++;
                }
            }
            sb.append(minDiff).append(' ').append(maxDiff).append('\n');
        }
        System.out.print(sb);
    }
}
