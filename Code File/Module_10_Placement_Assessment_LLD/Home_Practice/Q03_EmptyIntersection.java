// Module 10 — Home Practice Q3: Empty Intersection
// CodeChef URL: https://www.codechef.com/problems/EMPTYINT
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
            int m = Integer.parseInt(st.nextToken());

            boolean aHasOne = false, bHasOne = false;
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                if (Integer.parseInt(st.nextToken()) == 1) aHasOne = true;
            }
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < m; i++) {
                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                if (Integer.parseInt(st.nextToken()) == 1) bHasOne = true;
            }
            sb.append((aHasOne && bHasOne) ? "No" : "Yes").append('\n');
        }
        System.out.print(sb);
    }
}
