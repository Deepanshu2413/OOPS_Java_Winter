// Module 10 — Home Practice Q2: Movie Hype
// CodeChef URL: https://www.codechef.com/problems/MOVHYPE
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            int[] a = new int[n + 1];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i <= n; i++) {
                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                a[i] = Integer.parseInt(st.nextToken());
            }
            int minLoudness = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                minLoudness = Math.min(minLoudness, Math.max(a[i], a[i + 1]));
            }
            sb.append(minLoudness).append('\n');
        }
        System.out.print(sb);
    }
}
