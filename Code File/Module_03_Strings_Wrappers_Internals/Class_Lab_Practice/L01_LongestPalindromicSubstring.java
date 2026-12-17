// Module 3 — Class Lab Q1: Longest Palindromic Substring
// CodeChef URL: https://www.codechef.com/practice/course/arrays-strings-advanced/STRINGSP06/problems/LONGESTPALIN
// Copy-Paste Note: Copy ONLY the marked block into CodeChef's locked/named editor tab.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLine()) {
            String s = sc.nextLine().trim();
            System.out.println(findLongestPalindrome(s));
        }
        sc.close();
    }

    // === COPY ONLY THESE METHODS INTO CODECHEF LOCKED EDITOR - START ===
    public static String findLongestPalindrome(String s) {
        String longest = "";
        int n = s.length();
        for (int i = 0; i < n; i++) {
            String odd = expandAroundCenter(s, i, i);
            if (odd.length() > longest.length()) {
                longest = odd;
            }
            String even = expandAroundCenter(s, i, i + 1);
            if (even.length() > longest.length()) {
                longest = even;
            }
        }
        return longest;
    }

    public static String expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return s.substring(left + 1, right);
    }
    // === COPY ONLY THESE METHODS INTO CODECHEF LOCKED EDITOR - END ===
}
