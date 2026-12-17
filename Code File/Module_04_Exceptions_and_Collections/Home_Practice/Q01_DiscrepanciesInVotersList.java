// Module 4 — Home Practice Q1: Discrepancies in the Voters List
// CodeChef URL: https://www.codechef.com/IARCSJUD/problems/VOTERSDI
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n1 = Integer.parseInt(st.nextToken());
        int n2 = Integer.parseInt(st.nextToken());
        int n3 = Integer.parseInt(st.nextToken());
        int total = n1 + n2 + n3;

        TreeMap<Integer, Integer> counts = new TreeMap<>();
        while (total > 0) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int id = Integer.parseInt(st.nextToken());
            counts.merge(id, 1, Integer::sum);
            total--;
        }

        StringBuilder listOut = new StringBuilder();
        int m = 0;
        for (Map.Entry<Integer, Integer> e : counts.entrySet()) {
            if (e.getValue() >= 2) {
                listOut.append(e.getKey()).append('\n');
                m++;
            }
        }
        System.out.println(m);
        System.out.print(listOut);
    }
}
