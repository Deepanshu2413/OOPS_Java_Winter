import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;

public class Lab02_CollectionsSuiteAndComparators {

    static class Candidate implements Comparable<Candidate> {
        final int rollNo;
        final String name;
        final double score;

        Candidate(int rollNo, String name, double score) {
            this.rollNo = rollNo;
            this.name = name;
            this.score = score;
        }

        @Override
        public int compareTo(Candidate other) {
            return Integer.compare(this.rollNo, other.rollNo);
        }

        @Override
        public String toString() {
            return String.format("%d:%s(%.1f)", rollNo, name, score);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. LinkedHashSet Deduplication ===");
        List<String> rawRegs = List.of("Asha", "Ravi", "Asha", "Neha", "Ravi", "Karan");
        Set<String> uniqueOrder = new LinkedHashSet<>(rawRegs);
        System.out.println("Unique registration order: " + uniqueOrder);

        System.out.println("\n=== 2. TreeSet Natural Order & Navigable Queries ===");
        TreeSet<Candidate> tree = new TreeSet<>(List.of(
                new Candidate(104, "Asha", 88.5),
                new Candidate(101, "Ravi", 35.0),
                new Candidate(103, "Neha", 92.0),
                new Candidate(102, "Karan", 88.5),
                new Candidate(105, "Dev", 39.5)
        ));
        System.out.println("Sorted by rollNo: " + tree);
        System.out.println("First: " + tree.first() + ", Last: " + tree.last());
        System.out.println("Roll < 103: " + tree.headSet(new Candidate(103, "", 0)));

        System.out.println("\n=== 3. Chained Comparator (Score DESC, Name ASC) ===");
        List<Candidate> leaderboard = new ArrayList<>(tree);
        leaderboard.sort(
                Comparator.comparingDouble((Candidate c) -> c.score)
                        .reversed()
                        .thenComparing(c -> c.name)
        );
        System.out.println("Leaderboard: " + leaderboard);

        System.out.println("\n=== 4. Top-3 via Min-Heap PriorityQueue ===");
        PriorityQueue<Candidate> minHeap = new PriorityQueue<>(Comparator.comparingDouble(c -> c.score));
        for (Candidate c : leaderboard) {
            minHeap.offer(c);
            if (minHeap.size() > 3) {
                minHeap.poll();
            }
        }
        System.out.println("Top 3 pool (min-heap): " + minHeap);

        System.out.println("\n=== 5. ArrayDeque as Queue & Undo Stack ===");
        Deque<String> queue = new ArrayDeque<>();
        queue.offer("Job-1");
        queue.offer("Job-2");
        System.out.println("FIFO poll: " + queue.poll() + ", next peek: " + queue.peek());

        Deque<String> undoStack = new ArrayDeque<>();
        undoStack.push("ADD_USER");
        undoStack.push("UPDATE_SCORE");
        System.out.println("LIFO undo pop: " + undoStack.pop());

        System.out.println("\n=== 6. Safe Removal with Iterator.remove() ===");
        Iterator<Candidate> it = leaderboard.iterator();
        while (it.hasNext()) {
            if (it.next().score < 40.0) {
                it.remove();
            }
        }
        System.out.println("Passing candidates (>=40): " + leaderboard);
    }
}

