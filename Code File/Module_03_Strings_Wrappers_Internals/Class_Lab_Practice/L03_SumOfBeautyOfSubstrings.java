// Module 3 — Class Lab Q3: Sum of Beauty of All Substrings
// CodeChef URL: https://www.codechef.com/practice/course/arrays-strings-advanced/STRINGSP06/problems/SUBSTRINGSUM
// Copy-Paste Note: Copy ONLY the marked block into CodeChef's locked/named editor tab.

import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(beautySum(sc.next()));
        }
        sc.close();
    }

    // === COPY ONLY THIS METHOD INTO CODECHEF LOCKED EDITOR - START ===
    static int beautySum(String s) {
        int n = s.length();
        int total = 0;
        for (int i = 0; i < n; i++) {
            int[] freq = new int[26];
            for (int j = i; j < n; j++) {
                freq[s.charAt(j) - 'a']++;
                int max = 0;
                int min = Integer.MAX_VALUE;
                for (int k = 0; k < 26; k++) {
                    if (freq[k] > 0) {
                        max = Math.max(max, freq[k]);
                        min = Math.min(min, freq[k]);
                    }
                }
                total += (max - min);
            }
        }
        return total;
    }
    // === COPY ONLY THIS METHOD INTO CODECHEF LOCKED EDITOR - END ===
}
