// Problem 9.5: Garbage Collection Algorithms and Collectors
// Query ManagementFactory.getGarbageCollectorMXBeans() to print the active GC collectors and counts.

import java.lang.management.*;
public class GcStatsDemo {
    public static void main(String[] args) {
        for (var gc : ManagementFactory.getGarbageCollectorMXBeans())
            System.out.println(gc.getName() + " -> count=" + gc.getCollectionCount());
    }
}
