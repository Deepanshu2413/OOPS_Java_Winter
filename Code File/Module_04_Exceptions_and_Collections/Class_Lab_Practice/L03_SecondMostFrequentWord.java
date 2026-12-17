// Module 4 — Class Lab Q3: Second Most Frequent Word
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/MAPCOLL/problems/HASHMAP06
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            Map<String, Integer> freqMap = new LinkedHashMap<>();
            for (int i = 0; i < n; i++) {
                String word = sc.next();
                freqMap.put(word, freqMap.getOrDefault(word, 0) + 1);
            }

            int firstMax = -1;
            int secondMax = -1;
            for (int count : freqMap.values()) {
                if (count > firstMax) {
                    secondMax = firstMax;
                    firstMax = count;
                } else if (count > secondMax && count < firstMax) {
                    secondMax = count;
                }
            }

            if (secondMax == -1) {
                System.out.println("-1");
                continue;
            }

            for (Map.Entry<String, Integer> entry : freqMap.entrySet()) {
                if (entry.getValue() == secondMax) {
                    System.out.println(entry.getKey());
                    break;
                }
            }
        }
        sc.close();
    }
}
