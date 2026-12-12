import java.util.Arrays;
import java.util.Date;

public class Lab01_EncapsulatedBankAndImmutableReceipt {

    public static final class TransactionReceipt {
        private final String transactionId;
        private final String type;
        private final double amount;
        private final Date timestamp;
        private final String[] tags;

        public TransactionReceipt(String transactionId, String type, double amount, Date timestamp, String[] tags) {
            this.transactionId = transactionId;
            this.type = type;
            this.amount = amount;
            this.timestamp = new Date(timestamp.getTime()); // defensive copy in
            this.tags = tags.clone();                       // defensive copy in
        }

        public String getTransactionId() { return transactionId; }
        public String getType() { return type; }
        public double getAmount() { return amount; }

        public Date getTimestamp() {
            return new Date(timestamp.getTime());           // defensive copy out
        }

        public String[] getTags() {
            return tags.clone();                            // defensive copy out
        }

        public TransactionReceipt withNoteTag(String extraTag) {
            String[] updated = Arrays.copyOf(tags, tags.length + 1);
            updated[tags.length] = extraTag;
            return new TransactionReceipt(transactionId, type, amount, timestamp, updated);
        }

        @Override
        public String toString() {
            return String.format("Receipt[%s | %s | %.2f | %tF %<tT | tags=%s]",
                    transactionId, type, amount, timestamp, Arrays.toString(tags));
        }
    }

    static class BankAccount {
        private final String accountNumber;
        private String holderName;
        private double balance;
        private int txSeq = 100;

        public BankAccount(String accountNumber, String holderName, double initialDeposit) {
            if (initialDeposit < 0) {
                throw new IllegalArgumentException("Initial deposit cannot be negative");
            }
            this.accountNumber = accountNumber;
            setHolderName(holderName);
            this.balance = initialDeposit;
        }

        public String getAccountNumber() { return accountNumber; }
        public String getHolderName() { return holderName; }
        public double getBalance() { return balance; }

        public void setHolderName(String holderName) {
            if (holderName == null || holderName.isBlank()) {
                throw new IllegalArgumentException("Holder name cannot be blank");
            }
            this.holderName = holderName.trim();
        }

        public TransactionReceipt deposit(double amt, Date date, String... tags) {
            if (amt <= 0) {
                throw new IllegalArgumentException("Deposit amount must be positive: " + amt);
            }
            balance += amt;
            return new TransactionReceipt("TX-" + (++txSeq), "DEPOSIT", amt, date, tags);
        }

        public TransactionReceipt withdraw(double amt, Date date, String... tags) {
            if (amt <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be positive: " + amt);
            }
            if (amt > balance) {
                throw new IllegalArgumentException("Insufficient balance. Available: " + balance);
            }
            balance -= amt;
            return new TransactionReceipt("TX-" + (++txSeq), "WITHDRAW", amt, date, tags);
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("AC-9001", "Ananya", 5000.0);

        Date externalDate = new Date();
        String[] externalTags = {"ATM", "VERIFIED"};

        TransactionReceipt r1 = account.deposit(1500.0, externalDate, externalTags);
        TransactionReceipt r2 = account.withdraw(2000.0, externalDate, "ONLINE");

        // Attempt external mutation after receipt creation
        externalDate.setTime(0L);
        externalTags[0] = "HACKED";
        r1.getTimestamp().setTime(0L);
        r1.getTags()[1] = "TAMPERED";

        TransactionReceipt r1WithExtra = r1.withNoteTag("AUDITED");

        System.out.println("=== Encapsulated Account & Immutable Receipts ===");
        System.out.println("Account Balance : " + account.getBalance());
        System.out.println("Receipt 1 (safe): " + r1);
        System.out.println("Receipt 1 + tag : " + r1WithExtra);
        System.out.println("Receipt 2       : " + r2);

        try {
            account.withdraw(10_000.0, new Date(), "OVERDRAW");
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation caught: " + ex.getMessage());
        }
    }
}

