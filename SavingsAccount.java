public class SavingsAccount extends Account {

    private double interestRate;

    // Constructor
    public SavingsAccount(String accountNumber, String accountHolderName,
                          String pin, double initialBalance,
                          double interestRate) {

        super(accountNumber, accountHolderName, pin, initialBalance);

        if (!Double.isFinite(interestRate) || interestRate < 0) {
            throw new IllegalArgumentException("Invalid interest rate.");
        }

        this.interestRate = interestRate;
    }

    // Calculate interest
    public void calculateInterest() {

        double interest = balance * interestRate / 100;

        balance += interest;

        addTransaction("Interest added: " + interest);

        System.out.printf("Interest added: %.2f%n", interest);
    }

    // Withdraw money
    @Override
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient balance in savings account."
            );
        }

        balance -= amount;

        addTransaction("Withdrawn: " + amount);

        System.out.println("Withdrawal successful.");
    }

    // Return account type
    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}
