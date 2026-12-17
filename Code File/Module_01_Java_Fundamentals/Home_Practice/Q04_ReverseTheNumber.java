// Module 1 — Home Practice Q4: Reverse The Number
// CodeChef URL: https://www.codechef.com/problems/FLOW007
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = sc.nextInt();
            int rev = 0;
            while (n > 0) {
                rev = rev * 10 + (n % 10);
                n /= 10;
            }
            sb.append(rev).append('\n');
        }
        System.out.print(sb);
    }
}

//hello