import java.util.Scanner;

public class ATM {

    private static Scanner scanner = new Scanner(System.in);
    private static Customer customer;

    // Create sample customer and accounts
    public static void initializeATM() {

        customer = new Customer("C101", "Harshitha");

        SavingsAccount savings = new SavingsAccount(
            "SA1001", "Harshitha", "1234", 10000, 5
        );

        CheckingAccount checking = new CheckingAccount(
            "CA1001", "Harshitha", "5678", 5000, 2000
        );

        customer.addAccount(savings);
        customer.addAccount(checking);
    }

    // Find account and verify PIN
    public static Account authenticate() {

        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();

        Account account = customer.findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return null;
        }

        System.out.print("Enter 4-digit PIN: ");
        String pin = scanner.nextLine();

        if (!account.verifyPIN(pin)) {
            System.out.println("Invalid PIN.");
            return null;
        }

        System.out.println("Login successful!");
        return account;
    }

    // Deposit money
    public static void depositMoney(Account account) {

        try {
            System.out.print("Enter deposit amount: ");
            double amount = Double.parseDouble(scanner.nextLine());

            account.deposit(amount);

            System.out.println("Deposit successful!");
            System.out.printf("New Balance: %.2f%n", account.getBalance());

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Withdraw money
    public static void withdrawMoney(Account account) {

        try {
            System.out.print("Enter withdrawal amount: ");
            double amount = Double.parseDouble(scanner.nextLine());

            account.withdraw(amount);

            System.out.printf("New Balance: %.2f%n", account.getBalance());

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        } catch (InsufficientFundsException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Calculate savings interest
    public static void calculateInterest(Account account) {

        if (account instanceof SavingsAccount) {

            SavingsAccount savings = (SavingsAccount) account;
            savings.calculateInterest();

            System.out.printf("New Balance: %.2f%n", savings.getBalance());

        } else {
            System.out.println(
                "Interest calculation is available only for savings accounts."
            );
        }
    }

    // Display transaction history
    public static void displayTransactions(Account account) {

        System.out.println("\n------ TRANSACTION HISTORY ------");

        for (String transaction : account.getTransactionHistory()) {
            System.out.println(transaction);
        }

        System.out.println("---------------------------------");
    }

    // ATM menu
    public static void showMenu(Account account) {

        int choice = 0;

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Calculate Interest");
            System.out.println("5. Display Account Details");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.println("==============================");

            try {
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        System.out.printf(
                            "Available Balance: %.2f%n",
                            account.getBalance()
                        );
                        break;

                    case 2:
                        depositMoney(account);
                        break;

                    case 3:
                        withdrawMoney(account);
                        break;

                    case 4:
                        calculateInterest(account);
                        break;

                    case 5:
                        account.displayAccountDetails();
                        break;

                    case 6:
                        displayTransactions(account);
                        break;

                    case 7:
                        System.out.println("Thank you for using the ATM!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu number.");
            }

        } while (choice != 7);
    }

    // Main method
    public static void main(String[] args) {

        initializeATM();

        System.out.println("================================");
        System.out.println("   BANK ACCOUNT & ATM SYSTEM");
        System.out.println("================================");

        boolean running = true;

        while (running) {

            Account account = authenticate();

            if (account != null) {
                showMenu(account);
            }

            System.out.print("\nDo you want to continue? (yes/no): ");
            String answer = scanner.nextLine();

            if (!answer.equalsIgnoreCase("yes")) {
                running = false;
            }
        }

        System.out.println("\nATM session ended.");
        scanner.close();
    }
}
