// Problem 6.1: Process vs Thread
// Print the current JVM process PID alongside the active main thread name and thread group.

public class ProcessThreadInfo {
    public static void main(String[] args) {
        System.out.println("Process PID : " + ProcessHandle.current().pid());
        System.out.println("Thread Name : " + Thread.currentThread().getName());
    }
}
