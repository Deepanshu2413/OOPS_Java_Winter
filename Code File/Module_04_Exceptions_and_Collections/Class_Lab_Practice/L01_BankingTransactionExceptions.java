// Module 4 — Class Lab Q1: Banking Transaction with Nested Exception Handling
// CodeChef URL: https://www.codechef.com/learn/course/advanced-java/AJPCBP/problems/MLRHZM20
// Copy-Paste Note: Submit entire file directly on CodeChef without renaming any class.

class BankingTransaction {
    public static void main(String[] args) {
        try {
            System.out.println("Starting transaction...");
            processTransaction("12345", -100);
            System.out.println("Transaction processed successfully!");
        } catch (TransactionException e) {
            System.err.println("Error processing transaction: " + e.getMessage());
            Throwable cause = e.getCause();
            if (cause != null) {
                System.err.println("Caused by: " + cause.getMessage());
            }
        } finally {
            System.out.println("Transaction complete.");
        }
    }

    public static void processTransaction(String accountNumber, double amount) throws TransactionException {
        try {
            validateAccount(accountNumber);
            checkSufficientFunds(accountNumber, amount);
            completeTransaction(accountNumber, amount);
        } catch (AccountNotFoundException e) {
            throw new TransactionException("Failed to process transaction due to account issue.", e);
        } catch (InsufficientFundsException e) {
            throw new TransactionException("Failed to process transaction due to insufficient funds.", e);
        } catch (TransactionFailedException e) {
            throw new TransactionException("Failed to process transaction.", e);
        }
    }

    public static void validateAccount(String accountNumber) throws AccountNotFoundException {
        System.out.println("Validating account: " + accountNumber);
        if (accountNumber == null || accountNumber.isEmpty()) {
            throw new AccountNotFoundException("Invalid account number.");
        }
        System.out.println("Account validation passed.");
    }

    public static void checkSufficientFunds(String accountNumber, double amount) throws InsufficientFundsException {
        System.out.println("Checking sufficient funds for account: " + accountNumber + " and amount: " + amount);
        try {
            if (amount < 0) {
                throw new IllegalArgumentException("Transaction amount cannot be negative.");
            }
            if (amount > 500) {
                throw new InsufficientFundsException("Insufficient funds for transaction.");
            }
        } catch (IllegalArgumentException e) {
            throw new InsufficientFundsException("Invalid transaction amount.", e);
        }
        System.out.println("Sufficient funds check passed.");
    }

    public static void completeTransaction(String accountNumber, double amount) throws TransactionFailedException {
        System.out.println("Completing transaction for account: " + accountNumber + " and amount: " + amount);
        System.out.println("Transaction completed successfully.");
    }
}

class TransactionException extends Exception {
    public TransactionException(String message) { super(message); }
    public TransactionException(String message, Throwable cause) { super(message, cause); }
}

class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String message) { super(message); }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) { super(message); }
    public InsufficientFundsException(String message, Throwable cause) { super(message, cause); }
}

class TransactionFailedException extends Exception {
    public TransactionFailedException(String message) { super(message); }
}
