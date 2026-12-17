// Module 9 — Home Practice Q3: Chef and Digits of Large Numbers
// CodeChef URL: https://www.codechef.com/problems/CDIGLNUM
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Codechef {
    private static String limitStr;
    private static List<Map<Long, Long>> memo;

    private static long countWithKDigits(int len, long factK) {
        memo = new ArrayList<>(len);
        for (int i = 0; i < len; i++) memo.add(new HashMap<>());
        return dfs(0, len, factK, len == limitStr.length());
    }

    private static long pow9(int exp) {
        long res = 1;
        for (int i = 0; i < exp; i++) res *= 9L;
        return res;
    }

    private static long dfs(int pos, int len, long needed, boolean tight) {
        if (pos == len) {
            return needed <= 1 ? 1L : 0L;
        }
        if (!tight && needed <= 1) {
            return pow9(len - pos);
        }
        if (!tight) {
            Long cached = memo.get(pos).get(needed);
            if (cached != null) return cached;
        }

        int maxDigit = tight ? (limitStr.charAt(pos) - '0') : 9;
        long total = 0;
        for (int d = 1; d <= maxDigit; d++) {
            long nextNeeded = (needed + d - 1) / d;
            total += dfs(pos + 1, len, nextNeeded, tight && (d == maxDigit));
        }

        if (!tight) memo.get(pos).put(needed, total);
        return total;
    }

    private static long solve(String nStr) {
        limitStr = nStr;
        int maxDigits = Math.min(nStr.length(), 19);
        long ans = 0;
        long fact = 1;
        for (int k = 1; k <= maxDigits; k++) {
            fact *= k;
            if (fact > pow9(k)) break;
            ans += countWithKDigits(k, fact);
        }
        return ans;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        while (t-- > 0) {
            String nStr = br.readLine().trim();
            sb.append(solve(nStr)).append('\n');
        }
        System.out.print(sb);
    }
}
