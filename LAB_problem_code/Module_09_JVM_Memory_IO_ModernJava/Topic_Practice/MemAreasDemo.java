// Problem 9.4: JVM Memory Areas
// Use ManagementFactory to inspect current Heap vs Non-Heap (Metaspace) memory usage in KB.

import java.lang.management.ManagementFactory;
public class MemAreasDemo {
    public static void main(String[] args) {
        var mem = ManagementFactory.getMemoryMXBean();
        System.out.println("Heap KB: " + mem.getHeapMemoryUsage().getUsed() / 1024
                + " | Non-Heap (Metaspace) KB: " + mem.getNonHeapMemoryUsage().getUsed() / 1024);
    }
}
