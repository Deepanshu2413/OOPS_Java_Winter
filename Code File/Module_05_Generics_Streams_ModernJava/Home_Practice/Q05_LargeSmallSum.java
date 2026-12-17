// Module 5 — Home Practice Q5: Large Small Sum
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/JAVASORTING/problems/DPNMAO08
// Copy-Paste Ready for CodeChef: Submit this file directly without renaming any class.

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Codechef {
    public static int largeSmallSum(int[] arr) {
        if (arr == null || arr.length <= 3) return 0;
        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) evens.add(arr[i]);
            else odds.add(arr[i]);
        }
        if (evens.size() < 2 || odds.size() < 2) return 0;
        Collections.sort(evens);
        Collections.sort(odds);
        int secondLargestEven = evens.get(evens.size() - 2);
        int secondSmallestOdd = odds.get(1);
        return secondLargestEven + secondSmallestOdd;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.println(largeSmallSum(arr));
    }
}
