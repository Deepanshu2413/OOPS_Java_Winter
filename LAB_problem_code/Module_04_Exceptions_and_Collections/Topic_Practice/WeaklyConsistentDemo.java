// Problem 4.16: Fail-Fast vs Fail-Safe (Weakly Consistent) Iterators
// Iterate a CopyOnWriteArrayList while removing an element without triggering ConcurrentModificationException.

import java.util.concurrent.CopyOnWriteArrayList;
public class WeaklyConsistentDemo {
    public static void main(String[] args) {
        var cow = new CopyOnWriteArrayList<>(java.util.List.of("A", "B", "C"));
        for (String s : cow) { if ("B".equals(s)) cow.remove(s); }
        System.out.println("After safe concurrent remove: " + cow);
    }
}
