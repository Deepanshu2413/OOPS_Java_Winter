import java.io.IOException;

public class Lab01_CustomExceptionsAndTryWithResources {

    static class InsufficientBalanceException extends Exception {
        private final double shortBy;

        InsufficientBalanceException(String message, double shortBy) {
            super(message);
            this.shortBy = shortBy;
        }

        double getShortBy() {
            return shortBy;
        }
    }

    static class TransactionFailedException extends Exception {
        TransactionFailedException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    static class InvalidAccountException extends RuntimeException {
        InvalidAccountException(String message) {
            super(message);
        }
    }

    static class AuditSession implements AutoCloseable {
        private final String txId;
        private final boolean failOnClose;

        AuditSession(String txId, boolean failOnClose) {
            this.txId = txId;
            this.failOnClose = failOnClose;
            System.out.println("  [AuditSession] Opened " + txId);
        }

        void log(String event) {
            System.out.println("  [AuditSession " + txId + "] " + event);
        }

        @Override
        public void close() throws IOException {
            System.out.println("  [AuditSession] Closing " + txId);
            if (failOnClose) {
                throw new IOException("Disk flush failed while closing " + txId);
            }
        }
    }

    static double withdraw(String accountId, double balance, double amount) throws InsufficientBalanceException {
        if (accountId == null || accountId.isBlank()) {
            throw new InvalidAccountException("Account ID cannot be blank");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient funds in " + accountId, amount - balance);
        }
        return balance - amount;
    }

    static void executeTransfer(String txId, String accId, double balance, double amount, boolean failClose)
            throws TransactionFailedException {
        try (AuditSession session = new AuditSession(txId, failClose)) {
            session.log("Attempting withdraw of " + amount);
            double remaining = withdraw(accId, balance, amount);
            session.log("Success. Remaining balance = " + remaining);
        } catch (InsufficientBalanceException | IOException ex) {
            throw new TransactionFailedException("Transfer " + txId + " aborted", ex);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Successful Transaction ===");
        try {
            executeTransfer("TX-1", "AC-100", 1000.0, 400.0, false);
        } catch (TransactionFailedException e) {
            System.out.println("Unexpected failure: " + e.getMessage());
        }

        System.out.println("\n=== 2. Chained & Suppressed Exception Demo ===");
        try {
            executeTransfer("TX-2", "AC-100", 300.0, 750.0, true);
        } catch (TransactionFailedException e) {
            System.out.println("Caught: " + e.getMessage());
            Throwable cause = e.getCause();
            System.out.println("Primary cause: " + cause.getClass().getSimpleName() + " -> " + cause.getMessage());
            if (cause instanceof InsufficientBalanceException ibe) {
                System.out.println("Short by: " + ibe.getShortBy());
            }
            for (Throwable sup : cause.getSuppressed()) {
                System.out.println("Suppressed during close(): " + sup);
            }
        }

        System.out.println("\n=== 3. Multi-catch & Unchecked Propagation ===");
        String[] inputs = {"abc", ""};
        for (String s : inputs) {
            try {
                if (s.isEmpty()) {
                    withdraw("", 100, 10);
                } else {
                    Integer.parseInt(s);
                }
            } catch (NumberFormatException | InvalidAccountException ex) {
                System.out.println("Handled (" + ex.getClass().getSimpleName() + "): " + ex.getMessage());
            } catch (InsufficientBalanceException ex) {
                System.out.println("Balance issue: " + ex.getMessage());
            } finally {
                System.out.println("  [finally] cleanup step ran");
            }
        }
    }
}

