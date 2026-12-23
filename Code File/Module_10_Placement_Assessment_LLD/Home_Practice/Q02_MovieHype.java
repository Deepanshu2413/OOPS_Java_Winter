import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int T = sc.nextInt();

        while (T-- > 0) {
            int N = sc.nextInt();
            int[] A = new int[N + 1];
            for (int i = 0; i <= N; i++) {
                A[i] = sc.nextInt();
            }

            int minLoudness = Integer.MAX_VALUE;
            for (int i = 0; i < N; i++) {
                int loudness = Math.max(A[i], A[i + 1]);
                if (loudness < minLoudness) {
                    minLoudness = loudness;
                }
            }

            System.out.println(minLoudness);
        }
    }
}
