// Module 7 — Home Practice Q4: Credit score
// CodeChef URL: https://www.codechef.com/LTIME106C/problems/CREDSCORE
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int x = sc.nextInt();
        System.out.println(x >= 750 ? "YES" : "NO");
    }
}
