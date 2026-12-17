// Module 10 — Class Lab Q2: Category Sales Summary
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/JAVACOLLMIS/problems/CATEGORYSALE
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

class Main {
    static class CategoryStats {
        long count = 0;
        long total = 0;
        long max = 0;

        void addTransaction(long amount) {
            count++;
            total += amount;
            if (amount > max) max = amount;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        TreeMap<String, CategoryStats> map = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            long id = sc.nextLong();
            String category = sc.next();
            long amount = sc.nextLong();
            map.computeIfAbsent(category, k -> new CategoryStats()).addTransaction(amount);
        }

        String topCategory = null;
        long maxTotal = -1;
        StringBuilder sb = new StringBuilder();

        for (Map.Entry<String, CategoryStats> entry : map.entrySet()) {
            String category = entry.getKey();
            CategoryStats stats = entry.getValue();
            sb.append(category).append(' ')
              .append(stats.count).append(' ')
              .append(stats.total).append(' ')
              .append(stats.max).append('\n');

            if (stats.total > maxTotal) {
                maxTotal = stats.total;
                topCategory = category;
            }
        }
        if (topCategory != null) {
            sb.append("TOP ").append(topCategory).append('\n');
        }
        System.out.print(sb);
        sc.close();
    }
}
