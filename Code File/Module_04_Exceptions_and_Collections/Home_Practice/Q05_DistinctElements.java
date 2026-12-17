// Module 4 — Home Practice Q5: Distinct Elements
// CodeChef URL: https://www.codechef.com/problems/DISTELE
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

// Number of non-empty subsequences with all distinct elements = prod(freq[x] + 1) - 1 mod 1e9+7
class Codechef {
    private static final long MOD = 1_000_000_007L;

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
                int x = Integer.parseInt(st.nextToken());
                freq.merge(x, 1, Integer::sum);
            }
            long ways = 1;
            for (int count : freq.values()) {
                ways = (ways * (count + 1)) % MOD;
            }
            long ans = (ways - 1 + MOD) % MOD;
            sb.append(ans).append('\n');
        }
        System.out.print(sb);
    }
}
