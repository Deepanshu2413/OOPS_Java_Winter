// Module 5 — Class Lab Q3: Distinct Even Squares
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/JAVAFEATURE/problems/DISTINCTEVEN
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;
import java.util.stream.IntStream;

class Codechef {
    static long[] processNumbers(IntStream numbers) {
        return numbers
                .filter(x -> x % 2 == 0)
                .mapToLong(x -> (long) x * x)
                .distinct()
                .sorted()
                .toArray();
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        int n = Integer.parseInt(line.trim());
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            arr[i] = Integer.parseInt(st.nextToken());
        }

        long[] result = processNumbers(Arrays.stream(arr));
        if (result.length == 0) {
            System.out.println("EMPTY");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < result.length; i++) {
                if (i > 0) sb.append(' ');
                sb.append(result[i]);
            }
            System.out.println(sb);
        }
    }
}
