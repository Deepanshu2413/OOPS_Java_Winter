import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int[][] A = new int[N][N];
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    A[i][j] = sc.nextInt();
                }
            }
            int maxTrace = 0;
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    int trace = 0;
                    for (int k = 0; i + k < N && j + k < N; k++) {
                        trace += A[i + k][j + k];
                        if (trace > maxTrace) {
                            maxTrace = trace;
                        }
                    }
                }
            }
            System.out.println(maxTrace);
        }
        sc.close();
    }
}
