// Problem 3.14: Garbage Collection Fundamentals
// Create an 'island of isolation' between two Node objects referencing each other, null external pointers, and invoke System.gc().

public class IslandGC {
    IslandGC partner;
    public static void main(String[] args) {
        IslandGC a = new IslandGC(), b = new IslandGC();
        a.partner = b; b.partner = a;
        a = null; b = null; // island of isolation: unreachable from GC roots
        System.gc();
        System.out.println("Island eligible for reachability-based GC.");
    }
}
