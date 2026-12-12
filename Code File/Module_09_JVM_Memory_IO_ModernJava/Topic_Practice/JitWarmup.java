// Problem 9.8: Just-In-Time (JIT) Compilation
// Run a warm-up loop followed by a timed loop to show hot-method JIT execution speed.

public class JitWarmup {
    static long work() { long s = 0; for (int i = 0; i < 10_000; i++) s += i; return s; }
    public static void main(String[] args) {
        for (int i = 0; i < 5_000; i++) work(); // warm up for C1/C2 JIT
        long t0 = System.nanoTime(); work();
        System.out.println("Hot execution ns: " + (System.nanoTime() - t0));
    }
}
