// Module 6 — Home Practice Q4: Chef and Dine
// CodeChef URL: https://www.codechef.com/problems/CHEFDINE
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

            int[] cat = new int[n];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                cat[i] = Integer.parseInt(st.nextToken());
            }

            Map<Integer, Integer> minTimePerCat = new HashMap<>();
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                int time = Integer.parseInt(st.nextToken());
                minTimePerCat.merge(cat[i], time, Math::min);
            }

            if (minTimePerCat.size() < k) {
                sb.append(-1).append('\n');
                continue;
            }
            List<Integer> times = new ArrayList<>(minTimePerCat.values());
            Collections.sort(times);
            long total = 0;
            for (int i = 0; i < k; i++) total += times.get(i);
            sb.append(total).append('\n');
        }
        System.out.print(sb);
    }
}
