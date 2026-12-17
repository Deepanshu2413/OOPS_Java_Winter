// Module 6 — Class Lab Q2: Concurrent Ticket Booking
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/MULTTHREAD/problems/RACECOND
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

import java.util.*;

class Codechef {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int totalTickets = sc.nextInt();
        int n = sc.nextInt();

        TicketInventory inventory = new TicketInventory(totalTickets);
        BookingWorker[] workers = new BookingWorker[n];
        for (int i = 0; i < n; i++) {
            workers[i] = new BookingWorker(inventory, sc.nextInt(), sc.nextInt());
        }
        for (BookingWorker worker : workers) worker.start();
        for (BookingWorker worker : workers) worker.join();

        System.out.println("Tickets Remaining: " + inventory.getAvailableTickets());
        System.out.println("Successful Bookings: " + inventory.getSuccessfulBookings());
        sc.close();
    }
}

class TicketInventory {
    private int availableTickets;
    private int successfulBookings;

    TicketInventory(int totalTickets) {
        this.availableTickets = totalTickets;
        this.successfulBookings = 0;
    }

    public synchronized boolean bookTickets(int quantity) {
        if (quantity <= 0 || quantity > availableTickets) {
            return false;
        }
        availableTickets -= quantity;
        successfulBookings++;
        return true;
    }

    public synchronized int getAvailableTickets() {
        return availableTickets;
    }

    public synchronized int getSuccessfulBookings() {
        return successfulBookings;
    }
}

class BookingWorker extends Thread {
    private final TicketInventory inventory;
    private final int quantity;
    private final int attempts;

    BookingWorker(TicketInventory inventory, int quantity, int attempts) {
        this.inventory = inventory;
        this.quantity = quantity;
        this.attempts = attempts;
    }

    @Override
    public void run() {
        for (int i = 0; i < attempts; i++) {
            inventory.bookTickets(quantity);
            if (i % 100 == 0) {
                Thread.yield();
            }
        }
    }
}
