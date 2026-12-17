// Module 2 — Class Lab Q1: Lab - Bank Account Management System
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/JAVAOOP/problems/OOPSFUND05
// Copy-Paste Note: Copy ONLY the marked block into CodeChef's locked/named editor tab.

class Codechef {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("ACC1001", "Riya", 5000.0);
        acc.setAccountHolderName("Riya Sharma");
        acc.deposit(2500.0);
        acc.withdraw(1000.0);
        System.out.println("Account: " + acc.getAccountNumber()
                + " | Holder: " + acc.getAccountHolderName()
                + " | Balance: " + acc.getBalance());
    }
}

// === COPY INTO CODECHEF (BankAccount.java tab: add `public` before `class BankAccount`) - START ===
class BankAccount {
    private final String accountNumber;
    private String accountHolderName;
    private double balance;

    public BankAccount(String accountNumber, String accountHolderName, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Invalid account number");
        }
        if (accountHolderName == null || accountHolderName.isBlank()) {
            throw new IllegalArgumentException("Invalid account holder name");
        }
        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            throw new IllegalArgumentException("Invalid initial balance");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountHolderName(String accountHolderName) {
        if (accountHolderName == null || accountHolderName.isBlank()) {
            throw new IllegalArgumentException("Account holder name cannot be empty");
        }
        this.accountHolderName = accountHolderName;
    }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }
        if (!Double.isFinite(balance + amount)) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}
// === COPY INTO CODECHEF (BankAccount.java tab) - END ===
