// Problem 3.13: Stack and Heap Memory
// Write a method allocating a local primitive (stack) and an array object (heap), and show recursive stack limit awareness.

public class StackHeapDemo {
    static int countDown(int n) { return n <= 0 ? 0 : 1 + countDown(n - 1); }
    public static void main(String[] args) {
        int localCount = 5;              // stored on main thread's stack frame
        int[] heapArr = new int[localCount]; // array object stored on heap
        System.out.println("Frames walked: " + countDown(localCount) + ", heap len: " + heapArr.length);
    }
}
