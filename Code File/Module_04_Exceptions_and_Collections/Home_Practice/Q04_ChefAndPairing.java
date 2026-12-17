// Module 4 — Home Practice Q4: Chef and Pairing
// CodeChef URL: https://www.codechef.com/problems/CHFPLN
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());
            Map<Integer, Integer> freq = new HashMap<>();
            for (int i = 0; i < n; i++) {
                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                int val = Integer.parseInt(st.nextToken());
                freq.merge(val, 1, Integer::sum);
            }
            long distinctPoints = 0;
            for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
                distinctPoints += Math.min(e.getValue(), e.getKey() - 1);
            }
            sb.append(distinctPoints).append('\n');
        }
        System.out.print(sb);
    }
}
