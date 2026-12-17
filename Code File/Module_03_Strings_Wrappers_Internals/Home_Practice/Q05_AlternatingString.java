// Module 3 — Home Practice Q5: Alternating String
// CodeChef URL: https://www.codechef.com/START31C/problems/ALTSTR
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String tLine = br.readLine();
        if (tLine == null) return;
        int t = Integer.parseInt(tLine.trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();
            int zeros = 0, ones = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') zeros++;
                else ones++;
            }
            int ans = (zeros == ones) ? (2 * zeros) : (2 * Math.min(zeros, ones) + 1);
            sb.append(ans).append('\n');
        }
        System.out.print(sb);
    }
}
