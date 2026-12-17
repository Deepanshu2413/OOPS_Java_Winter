// Module 4 — Home Practice Q3: Chef and Vote
// CodeChef URL: https://www.codechef.com/problems/CVOTE
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Codechef {
    private static String bestKey(Map<String, Integer> map) {
        String best = null;
        int maxVotes = -1;
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            int v = e.getValue();
            String k = e.getKey();
            if (v > maxVotes || (v == maxVotes && (best == null || k.compareTo(best) < 0))) {
                maxVotes = v;
                best = k;
            }
        }
        return best;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        Map<String, String> chefCountry = new HashMap<>(n * 2);
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            chefCountry.put(st.nextToken(), st.nextToken());
        }

        Map<String, Integer> chefVotes = new HashMap<>();
        Map<String, Integer> countryVotes = new HashMap<>();
        for (int i = 0; i < m; i++) {
            String chef = br.readLine().trim();
            chefVotes.merge(chef, 1, Integer::sum);
            countryVotes.merge(chefCountry.get(chef), 1, Integer::sum);
        }

        System.out.println(bestKey(countryVotes));
        System.out.println(bestKey(chefVotes));
    }
}
