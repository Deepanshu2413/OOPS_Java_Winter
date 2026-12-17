// Module 5 — Class Lab Q1: Generic Maximum Finder
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/JAVAFEATURE/problems/GENERICS01
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
    public static <T extends Comparable<T>> T findMax(T[] arr) {
        T max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(max) > 0) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String nStr = br.readLine();
        if (nStr == null) return;
        int n = Integer.parseInt(nStr.trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        Integer[] integers = new Integer[n];
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            integers[i] = Integer.parseInt(st.nextToken());
        }

        int m = Integer.parseInt(br.readLine().trim());
        st = new StringTokenizer(br.readLine());
        Double[] doubles = new Double[m];
        for (int i = 0; i < m; i++) {
            while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            doubles[i] = Double.parseDouble(st.nextToken());
        }

        System.out.println(findMax(integers));
        System.out.println(findMax(doubles));
    }
}
