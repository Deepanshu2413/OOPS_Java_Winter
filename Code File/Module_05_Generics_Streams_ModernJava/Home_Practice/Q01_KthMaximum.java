// Module 5 — Home Practice Q1: K-th Maximum
// CodeChef URL: https://www.codechef.com/problems/KMAX2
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
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            int[] a = new int[n];
            int maxVal = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                a[i] = Integer.parseInt(st.nextToken());
                maxVal = Math.max(maxVal, a[i]);
            }
            long count = 0;
            for (int i = k - 1; i < n; i++) {
                if (a[i] == maxVal) {
                    count += (n - i);
                }
            }
            sb.append(count).append('\n');
        }
        System.out.print(sb);
    }
}
