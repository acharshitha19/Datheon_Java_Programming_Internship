import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Account {

    // Private attributes (Encapsulation)
    private String accountNumber;
    private String accountHolderName;
    private String pin;
    protected double balance;

    // Transaction history
    private List<String> transactions;

    // Constructor
    public Account(String accountNumber, String accountHolderName,
                   String pin, double initialBalance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be empty.");
        }

        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }

        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            throw new IllegalArgumentException("Invalid initial balance.");
        }

        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = initialBalance;

        transactions = new ArrayList<>();
        transactions.add("Account created. Initial balance: " + initialBalance);
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // PIN verification
    public boolean verifyPIN(String enteredPIN) {
        return enteredPIN != null && pin.equals(enteredPIN);
    }

    // Deposit money
    public void deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be greater than zero."
            );
        }

        balance += amount;
        transactions.add("Deposited: " + amount);
    }

    // Withdrawal method
    public abstract void withdraw(double amount)
            throws InsufficientFundsException;

    // Record transaction
    protected void addTransaction(String transaction) {
        transactions.add(transaction);
    }

    // Get transaction history
    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactions);
    }

    // Display account details
    public void displayAccountDetails() {

        System.out.println("\n------ ACCOUNT DETAILS ------");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.printf("Available Balance: %.2f%n", balance);
        System.out.println("Account Type: " + getAccountType());
        System.out.println("-----------------------------");
    }

    // Account type
    public abstract String getAccountType();
} 
       // Custom Exception for insufficient funds
class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }
}
