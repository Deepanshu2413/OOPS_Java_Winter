// Module 3 — Class Lab Q2: Chef and Character Frequency Sort
// CodeChef URL: https://www.codechef.com/practice/course/strings-intermediate/STRINGSP02/problems/FREQUENCYSOR
// Copy-Paste Note: Copy ONLY the marked block into CodeChef's locked/named editor tab.

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNext()) {
            System.out.println(sortByFrequency(sc.next()));
        }
        sc.close();
    }

    // === COPY ONLY THIS METHOD INTO CODECHEF LOCKED EDITOR - START ===
    public static String sortByFrequency(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        List<Character> chars = new ArrayList<>(freq.keySet());
        Collections.sort(chars, (a, b) -> {
            int fa = freq.get(a);
            int fb = freq.get(b);
            if (fa != fb) {
                return fb - fa;
            }
            return a - b;
        });

        StringBuilder result = new StringBuilder();
        for (char c : chars) {
            int count = freq.get(c);
            for (int i = 0; i < count; i++) {
                result.append(c);
            }
        }
        return result.toString();
    }
    // === COPY ONLY THIS METHOD INTO CODECHEF LOCKED EDITOR - END ===
}
