// Module 1 — Class Lab Q2: Trace of Matrix
// CodeChef URL: https://www.codechef.com/practice/course/1-star-difficulty-problems/DIFF1200/problems/TRACE
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String tLine = br.readLine();
        if (tLine == null) return;
        int t = Integer.parseInt(tLine.trim());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            long[][] a = new long[n][n];
            for (int i = 0; i < n; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                for (int j = 0; j < n; j++) {
                    while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                    a[i][j] = Long.parseLong(st.nextToken());
                }
            }

            long best = Long.MIN_VALUE;
            for (int startRow = 0; startRow < n; startRow++) {
                long cur = 0;
                for (int r = startRow, c = 0; r < n && c < n; r++, c++) {
                    cur = Math.max(a[r][c], cur + a[r][c]);
                    best = Math.max(best, cur);
                }
            }
            for (int startCol = 1; startCol < n; startCol++) {
                long cur = 0;
                for (int r = 0, c = startCol; r < n && c < n; r++, c++) {
                    cur = Math.max(a[r][c], cur + a[r][c]);
                    best = Math.max(best, cur);
                }
            }
            sb.append(best).append('\n');
        }
        System.out.print(sb);
    }
}
