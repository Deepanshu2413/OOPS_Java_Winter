// Problem 6.12: wait(), notify() and notifyAll()
// Implement a one-message SignalBox where a consumer waits using while (!ready) wait() until producer calls notifyAll().

public class SignalBox {
    private String msg; private boolean ready = false;
    synchronized void send(String m) { msg = m; ready = true; notifyAll(); }
    synchronized String receive() throws InterruptedException {
        while (!ready) wait();
        return msg;
    }
    public static void main(String[] args) throws InterruptedException {
        SignalBox box = new SignalBox();
        new Thread(() -> { try { System.out.println(box.receive()); } catch (InterruptedException ignored) {} }).start();
        Thread.sleep(20); box.send("Wake up!");
    }
}
