import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer {

    private String customerId;
    private String customerName;
    private List<Account> accounts;

    // Constructor
    public Customer(String customerId, String customerName) {

        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be empty.");
        }

        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }

        this.customerId = customerId;
        this.customerName = customerName;
        this.accounts = new ArrayList<>();
    }

    // Get customer ID
    public String getCustomerId() {
        return customerId;
    }

    // Get customer name
    public String getCustomerName() {
        return customerName;
    }

    // Add account to customer
    public void addAccount(Account account) {

        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null.");
        }

        for (Account existing : accounts) {
            if (existing.getAccountNumber()
                    .equals(account.getAccountNumber())) {
                throw new IllegalArgumentException(
                    "Account already exists."
                );
            }
        }

        accounts.add(account);
    }

    // Find account using account number
    public Account findAccount(String accountNumber) {

        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    // Get all customer accounts
    public List<Account> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    // Display customer details
    public void displayCustomerDetails() {

        System.out.println("\n------ CUSTOMER DETAILS ------");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);

        System.out.println("Accounts:");

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
        } else {
            for (Account account : accounts) {
                account.displayAccountDetails();
            }
        }

        System.out.println("------------------------------");
    }
}
