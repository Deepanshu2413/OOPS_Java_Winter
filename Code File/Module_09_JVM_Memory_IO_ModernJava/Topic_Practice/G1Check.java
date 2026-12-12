// Problem 9.6: G1 Garbage Collector Overview
// Print whether G1 GC is active in the current JVM via GarbageCollectorMXBean names.

import java.lang.management.*;
public class G1Check {
    public static void main(String[] args) {
        boolean isG1 = ManagementFactory.getGarbageCollectorMXBeans().stream()
                .anyMatch(g -> g.getName().contains("G1"));
        System.out.println("G1 GC active: " + isG1);
    }
}
