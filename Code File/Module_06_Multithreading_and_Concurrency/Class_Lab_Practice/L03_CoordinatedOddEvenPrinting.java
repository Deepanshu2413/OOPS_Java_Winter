// Module 6 — Class Lab Q3: Coordinated Odd-Even Number Printing
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/MULTTHREAD/problems/RACECONDLAB2
// Copy-Paste Note: Copy ONLY the marked block into CodeChef's locked/named editor tab.

class Codechef {
    public static void main(String[] args) throws InterruptedException {
        NumberCoordinator coordinator = new NumberCoordinator();
        Thread oddThread = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i += 2) coordinator.printOdd(i);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        Thread evenThread = new Thread(() -> {
            try {
                for (int i = 2; i <= 10; i += 2) coordinator.printEven(i);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        oddThread.start();
        evenThread.start();
        oddThread.join();
        evenThread.join();
        System.out.println();
    }
}

// === COPY INTO CODECHEF (NumberCoordinator.java tab: keep `public class NumberCoordinator`) - START ===
class NumberCoordinator {
    private boolean oddTurn = true;

    public synchronized void printOdd(int number) throws InterruptedException {
        while (!oddTurn) {
            wait();
        }
        System.out.print(number + " ");
        oddTurn = false;
        notifyAll();
    }

    public synchronized void printEven(int number) throws InterruptedException {
        while (oddTurn) {
            wait();
        }
        System.out.print(number + " ");
        oddTurn = true;
        notifyAll();
    }
}
// === COPY INTO CODECHEF (NumberCoordinator.java tab) - END ===
