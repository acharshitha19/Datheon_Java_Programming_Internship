public class CheckingAccount extends Account {

    private double overdraftLimit;

    // Constructor
    public CheckingAccount(String accountNumber, String accountHolderName,
                           String pin, double initialBalance,
                           double overdraftLimit) {

        super(accountNumber, accountHolderName, pin, initialBalance);

        if (!Double.isFinite(overdraftLimit) || overdraftLimit < 0) {
            throw new IllegalArgumentException("Invalid overdraft limit.");
        }

        this.overdraftLimit = overdraftLimit;
    }

    // Withdraw money with overdraft facility
    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance + overdraftLimit) {
            throw new InsufficientFundsException(
                "Withdrawal exceeds the overdraft limit."
            );
        }

        balance -= amount;

        addTransaction("Withdrawn: " + amount);

        System.out.println("Withdrawal successful.");
    }

    // Get overdraft limit
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // Return account type
    @Override
    public String getAccountType() {
        return "Checking Account";
    }
}
