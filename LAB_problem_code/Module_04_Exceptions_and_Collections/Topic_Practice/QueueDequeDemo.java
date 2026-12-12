// Problem 4.13: Queue and Deque: PriorityQueue and ArrayDeque
// Use a max-heap PriorityQueue to poll the largest number and an ArrayDeque as a LIFO stack.

import java.util.*;
public class QueueDequeDemo {
    public static void main(String[] args) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.addAll(List.of(10, 40, 25));
        Deque<String> stack = new ArrayDeque<>();
        stack.push("first"); stack.push("second");
        System.out.println("Max: " + maxHeap.poll() + ", Stack pop: " + stack.pop());
    }
}
