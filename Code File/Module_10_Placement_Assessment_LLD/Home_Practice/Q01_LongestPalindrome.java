import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) {
            return;
        }
        int n = Integer.parseInt(firstLine.trim());
        String s = br.readLine();
        if (s == null) {
            return;
        }
        s = s.trim();
        if (s.length() > n) {
            s = s.substring(0, n);
        }

        int bestStart = 0;
        int bestLen = 1;

        for (int i = 0; i < s.length(); i++) {
            // Odd-length palindromes centered at i
            int[] odd = expand(s, i, i);
            if (odd[1] > bestLen) {
                bestLen = odd[1];
                bestStart = odd[0];
            }

            // Even-length palindromes centered between i and i + 1
            int[] even = expand(s, i, i + 1);
            if (even[1] > bestLen) {
                bestLen = even[1];
                bestStart = even[0];
            }
        }

        System.out.println(bestLen);
        System.out.println(s.substring(bestStart, bestStart + bestLen));
    }

    private static int[] expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        int start = left + 1;
        int len = right - left - 1;
        return new int[]{start, len};
    }
}
