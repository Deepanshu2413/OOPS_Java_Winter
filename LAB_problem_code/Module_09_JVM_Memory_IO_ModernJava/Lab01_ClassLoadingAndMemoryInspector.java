import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryUsage;

public class Lab01_ClassLoadingAndMemoryInspector {

    static class ParentInit {
        static int pVal = initVal("ParentInit.staticField");
        static { System.out.println("  [Init] ParentInit static block"); }
        { System.out.println("  [Init] ParentInit instance block"); }
        ParentInit() { System.out.println("  [Init] ParentInit constructor"); }

        static int initVal(String label) {
            System.out.println("  [Init] " + label);
            return 1;
        }
    }

    static class ChildInit extends ParentInit {
        static int cVal = initVal("ChildInit.staticField");
        static { System.out.println("  [Init] ChildInit static block"); }
        { System.out.println("  [Init] ChildInit instance block"); }
        ChildInit() { System.out.println("  [Init] ChildInit constructor"); }
    }

    static void exhaustStack(int depth, int[] maxDepth) {
        maxDepth[0] = depth;
        exhaustStack(depth + 1, maxDepth);
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Lazy Class Loading & Initialization Order ===");
        System.out.println("Instantiating ChildInit for the first time:");
        new ChildInit();

        System.out.println("\n=== 2. ClassLoader Parent Delegation Model ===");
        ClassLoader appLoader = Lab01_ClassLoadingAndMemoryInspector.class.getClassLoader();
        System.out.println("String.class loader (Bootstrap) : " + String.class.getClassLoader());
        System.out.println("Current class loader (App)      : " + appLoader);
        System.out.println("Parent loader (Platform)        : " + (appLoader != null ? appLoader.getParent() : "null"));

        System.out.println("\n=== 3. JVM Heap & Garbage Collector Telemetry ===");
        MemoryUsage heap = ManagementFactory.getMemoryMXBean().getHeapMemoryUsage();
        long mb = 1024 * 1024;
        System.out.printf("Heap Init: %d MB | Used: %d MB | Committed: %d MB | Max: %d MB%n",
                heap.getInit() / mb, heap.getUsed() / mb, heap.getCommitted() / mb, heap.getMax() / mb);

        for (GarbageCollectorMXBean gc : ManagementFactory.getGarbageCollectorMXBeans()) {
            System.out.println("Active GC: " + gc.getName() + " (collections=" + gc.getCollectionCount() + ")");
        }

        System.out.println("\n=== 4. Stack Frame Limit Diagnostic ===");
        int[] maxDepth = {0};
        try {
            exhaustStack(1, maxDepth);
        } catch (StackOverflowError err) {
            System.out.println("Caught StackOverflowError cleanly at recursion depth ~" + maxDepth[0]);
        }
    }
}

