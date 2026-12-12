// Problem 9.1: JVM Architecture
// Print available CPU cores for the JVM execution engine alongside initial and max heap memory.

public class JvmArchStats {
    public static void main(String[] args) {
        Runtime rt = Runtime.getRuntime();
        System.out.printf("CPUs: %d | Max Heap MB: %d%n", rt.availableProcessors(), rt.maxMemory() / (1024 * 1024));
    }
}
