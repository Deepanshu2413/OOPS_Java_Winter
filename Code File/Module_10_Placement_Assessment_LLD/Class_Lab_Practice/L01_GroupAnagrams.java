// Module 10 — Class Lab Q1: Group Anagrams
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/MAPCOLL/problems/HASHMAP04
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.io.*;
import java.util.*;

class Main {
    static class FastScanner {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        String next() {
            while (!st.hasMoreTokens()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    return null;
                }
            }
            return st.nextToken();
        }
    }

    public static void main(String[] args) {
        FastScanner sc = new FastScanner();
        String nStr = sc.next();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr);

        String[] strs = new String[n];
        for (int i = 0; i < n; i++) strs[i] = sc.next();

        Solution sol = new Solution();
        List<List<String>> ans = sol.groupAnagrams(strs);

        PrintWriter out = new PrintWriter(System.out);
        for (List<String> group : ans) {
            for (int i = 0; i < group.size(); i++) {
                out.print(group.get(i) + (i == group.size() - 1 ? "" : " "));
            }
            out.println();
        }
        out.flush();
    }
}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String sortedS = new String(chars);
            groups.computeIfAbsent(sortedS, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(groups.values());
    }
}
