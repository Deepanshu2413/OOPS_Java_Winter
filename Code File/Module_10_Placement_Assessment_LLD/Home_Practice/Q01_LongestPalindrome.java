// Module 10 — Home Practice Q1: Longest Palindrome
// CodeChef URL: https://www.codechef.com/IARCSJUD/problems/LONGPALI
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Codechef {
    private static int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        String s = br.readLine().trim();

        int bestStart = 0, bestLen = 1;
        for (int i = 0; i < n; i++) {
            int len1 = expand(s, i, i);
            int len2 = expand(s, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > bestLen) {
                bestLen = len;
                bestStart = i - (len - 1) / 2;
            }
        }
        System.out.println(bestLen);
        System.out.println(s.substring(bestStart, bestStart + bestLen));
    }
}
