import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");

        String line = br.readLine();
        if (line == null) return;
        int T = Integer.parseInt(line.trim());

        StringBuilder out = new StringBuilder();

        for (int tc = 0; tc < T; tc++) {
            int N = nextInt(br);
            int K = nextInt(br);

            int[] A = new int[N];
            for (int i = 0; i < N; i++) {
                A[i] = nextInt(br);
            }

            long[] B = new long[N];
            for (int i = 0; i < N; i++) {
                B[i] = nextLong(br);
            }

            HashMap<Integer, Long> minTimeByCategory = new HashMap<>();
            for (int i = 0; i < N; i++) {
                int cat = A[i];
                long time = B[i];
                Long prev = minTimeByCategory.get(cat);
                if (prev == null || time < prev) {
                    minTimeByCategory.put(cat, time);
                }
            }

            if (minTimeByCategory.size() < K) {
                out.append(-1).append('\n');
                continue;
            }

            ArrayList<Long> times = new ArrayList<>(minTimeByCategory.values());
            Collections.sort(times);

            long ans = 0;
            for (int i = 0; i < K; i++) {
                ans += times.get(i);
            }

            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }

    private static String nextToken(BufferedReader br) throws IOException {
        while (true) {
            String line = br.readLine();
            if (line == null) return null;
            StringTokenizer st = new StringTokenizer(line);
            if (st.hasMoreTokens()) {
                // Store remaining tokens if needed via a simple queue/holder
                return st.nextToken();
            }
        }
    }

    // Proper token reader across arbitrary line breaks
    private static StringTokenizer currentSt = null;
    private static String nextWord(BufferedReader br) throws IOException {
        while (currentSt == null || !currentSt.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            currentSt = new StringTokenizer(line);
        }
        return currentSt.nextToken();
    }

    private static int nextInt(BufferedReader br) throws IOException {
        return Integer.parseInt(nextWord(br));
    }

    private static long nextLong(BufferedReader br) throws IOException {
        return Long.parseLong(nextWord(br));
    }
}
