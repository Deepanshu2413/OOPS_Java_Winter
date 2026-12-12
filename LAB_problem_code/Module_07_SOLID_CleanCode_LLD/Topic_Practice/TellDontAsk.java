// Problem 7.9: Encapsulation and Information Hiding in Design
// Follow 'Tell, don't ask' by giving Wallet a debit(double) method instead of getBalance()/setBalance().

class Wallet {
    private double balance = 500;
    boolean debit(double amt) { if (amt > balance) return false; balance -= amt; return true; }
    double remaining() { return balance; }
}
public class TellDontAsk {
    public static void main(String[] args) {
        Wallet w = new Wallet(); System.out.println("Paid: " + w.debit(200) + ", rem=" + w.remaining());
    }
}
