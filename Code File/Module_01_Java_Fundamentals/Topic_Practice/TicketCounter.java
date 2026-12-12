// Problem 1.10: Instance, Static and Local Variables
// Create a TicketCounter class with a static totalSold counter shared across objects and an instance ticketId, using a local variable for discount.

public class TicketCounter {
    static int totalSold = 0; // static variable
    int ticketId;             // instance variable
    TicketCounter() { ticketId = ++totalSold; }
    void printPrice(double base) {
        double discount = base * 0.10; // local variable
        System.out.println("Ticket #" + ticketId + " price: " + (base - discount));
    }
    public static void main(String[] args) {
        new TicketCounter().printPrice(200);
        new TicketCounter().printPrice(200);
        System.out.println("Total sold: " + TicketCounter.totalSold);
    }
}
