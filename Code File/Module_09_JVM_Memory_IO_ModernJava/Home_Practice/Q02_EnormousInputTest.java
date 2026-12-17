// Module 9 — Home Practice Q2: Enormous Input Test
// CodeChef URL: https://www.codechef.com/problems/INTEST
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int count = 0;
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            if (x % k == 0) count++;
        }
        System.out.println(count);
    }
}
