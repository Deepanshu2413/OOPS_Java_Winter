import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String accountNumber = "12345";
        double amount = 100;

        if (sc.hasNext()) {
            accountNumber = sc.next();
        }

        if (sc.hasNextDouble()) {
            amount = sc.nextDouble();
        }

        try {
            System.out.println("Starting transaction...");
            processTransaction(accountNumber, amount);
            System.out.println("Transaction processed successfully!");
        } catch (TransactionException e) {
            System.out.println("Error processing transaction: " + e.getMessage());

            Throwable cause = e.getCause();
            if (cause != null) {
                System.out.println("Caused by: " + cause.getMessage());
            }
        } finally {
            System.out.println("Transaction complete.");
        }
    }

    public static void processTransaction(String accountNumber, double amount)
            throws TransactionException {
        try {
            validateAccount(accountNumber);
            checkSufficientFunds(accountNumber, amount);
            completeTransaction(accountNumber, amount);
        } catch (AccountNotFoundException e) {
            throw new TransactionException(
                    "Failed to process transaction due to account issue.", e);
        } catch (InsufficientFundsException e) {
            throw new TransactionException(
                    "Failed to process transaction due to insufficient funds.", e);
        } catch (TransactionFailedException e) {
            throw new TransactionException(
                    "Failed to process transaction.", e);
        }
    }

    public static void validateAccount(String accountNumber)
            throws AccountNotFoundException {
        System.out.println("Validating account: " + accountNumber);

        if (accountNumber == null || accountNumber.isEmpty()) {
            throw new AccountNotFoundException("Invalid account number.");
        }

        System.out.println("Account validation passed.");
    }

    public static void checkSufficientFunds(String accountNumber, double amount)
            throws InsufficientFundsException {
        System.out.println("Checking sufficient funds for account: "
                + accountNumber + " and amount: " + amount);

        try {
            if (amount < 0) {
                throw new IllegalArgumentException(
                        "Transaction amount cannot be negative.");
            }

            if (amount > 500) {
                throw new InsufficientFundsException(
                        "Insufficient funds for transaction.");
            }

            System.out.println("Sufficient funds check passed.");
        } catch (IllegalArgumentException e) {
            throw new InsufficientFundsException(
                    "Invalid transaction amount.", e);
        }
    }

    public static void completeTransaction(String accountNumber, double amount)
            throws TransactionFailedException {
        System.out.println("Completing transaction for account: "
                + accountNumber + " and amount: " + amount);
        System.out.println("Transaction completed successfully.");
    }
}

class TransactionException extends Exception {
    public TransactionException(String message) {
        super(message);
    }

    public TransactionException(String message, Throwable cause) {
        super(message, cause);
    }
}

class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String message) {
        super(message);
    }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }

    public InsufficientFundsException(String message, Throwable cause) {
        super(message, cause);
    }
}

class TransactionFailedException extends Exception {
    public TransactionFailedException(String message) {
        super(message);
    }
}
