import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class BankingCLI {
    private BankManager bankManager;
    private Scanner scanner;

    public BankingCLI() {
        this.bankManager = new BankManager();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("   ---------- WELCOME TO CLI BANKING SYSTEM ----------");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            System.out.println();

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    viewAccountDetails();
                    break;
                case 3:
                    listAllAccounts();
                    break;
                case 4:
                    depositMoney();
                    break;
                case 5:
                    withdrawMoney();
                    break;
                case 6:
                    transferMoney();
                    break;
                case 7:
                    viewTransactionHistory();
                    break;
                case 8:
                    running = false;
                    System.out.println("Thank you for using CLI Banking System!");
                    System.out.println("Goodbye!\n");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }

        scanner.close();
    }

    private void displayMenu() {
        System.out.println("              ---------- MAIN MENU");
        System.out.println("1. Create Account");
        System.out.println("2. View Account Details");
        System.out.println("3. List All Accounts");
        System.out.println("4. Deposit Money");
        System.out.println("5. Withdraw Money");
        System.out.println("6. Transfer Money");
        System.out.println("7. View Transaction History");
        System.out.println("8. Exit");
    }

    private void createAccount() {
        System.out.println(" CREATE NEW ACCOUNT \n");

        System.out.print("Enter account holder name: ");
        String accountName = scanner.nextLine().trim();

        if (accountName.isEmpty()) {
            System.out.println("Error: Account name cannot be empty.\n");
            return;
        }

        System.out.println("\nAccount Types:");
        System.out.println("1. SAVINGS ACCOUNT");
        System.out.println("2. CHEQUE ACCOUNT");
        int typeChoice = getIntInput("Select account type (1 or 2): ");

        String accountType;
        if (typeChoice == 1) {
            accountType = "SAVINGS ACCOUNT";
        } else if (typeChoice == 2) {
            accountType = "CHEQUE ACCOUNT";
        } else {
            System.out.println("Error: Invalid account type.\n");
            return;
        }

        try {
            String accountNumber = bankManager.createAccount(accountName, accountType);
            System.out.println("\nAccount created successfully!");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountName);
            System.out.println("Account Type: " + accountType);
            System.out.println("Initial Balance: R0.00\n");
        } catch (Exception e) {
            System.out.println("Error creating account: " + e.getMessage() + "\n");
        }
    }

    private void viewAccountDetails() {
        System.out.println(" VIEW ACCOUNT DETAILS \n");

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();

        Account account = bankManager.getAccount(accountNumber);
        if (account == null) {
            System.out.println("Error: Account not found.\n");
            return;
        }

        System.out.println("\n" + account + "\n");
    }

    private void listAllAccounts() {
        System.out.println(" ALL ACCOUNTS \n");

        List<Account> accounts = bankManager.getAllAccounts();

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.\n");
            return;
        }

        for (Account account : accounts) {
            System.out.println(account);
        }
        System.out.println("\nTotal accounts: " + accounts.size() + "\n");
    }

    private void depositMoney() {
        System.out.println(" DEPOSIT MONEY \n");

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();

        if (!bankManager.accountExists(accountNumber)) {
            System.out.println("Error: Account not found.\n");
            return;
        }

        BigDecimal amount = getBigDecimalInput("Enter deposit amount: R");

        try {
            bankManager.deposit(accountNumber, amount);
            Account account = bankManager.getAccount(accountNumber);
            System.out.println("\n Deposit successful!");
            System.out.println("New Balance: R" + account.getBalance() + "\n");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private void withdrawMoney() {
        System.out.println(" WITHDRAW MONEY \n");

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();

        if (!bankManager.accountExists(accountNumber)) {
            System.out.println("Error: Account not found.\n");
            return;
        }

        BigDecimal amount = getBigDecimalInput("Enter withdrawal amount: R");

        try {
            bankManager.withdraw(accountNumber, amount);
            Account account = bankManager.getAccount(accountNumber);
            System.out.println("\n Withdrawal successful!");
            System.out.println("New Balance: R" + account.getBalance() + "\n");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private void transferMoney() {
        System.out.println(" TRANSFER MONEY \n");

        System.out.print("Enter source account number: ");
        String fromAccount = scanner.nextLine().trim();

        if (!bankManager.accountExists(fromAccount)) {
            System.out.println("Error: Source account not found.\n");
            return;
        }

        System.out.print("Enter destination account number: ");
        String toAccount = scanner.nextLine().trim();

        if (!bankManager.accountExists(toAccount)) {
            System.out.println("Error: Destination account not found.\n");
            return;
        }

        if (fromAccount.equals(toAccount)) {
            System.out.println("Error: Cannot transfer to the same account.\n");
            return;
        }

        BigDecimal amount = getBigDecimalInput("Enter transfer amount: R");

        try {
            bankManager.transfer(fromAccount, toAccount, amount);
            Account sourceAccount = bankManager.getAccount(fromAccount);
            Account destAccount = bankManager.getAccount(toAccount);
            System.out.println("\n Transfer successful!");
            System.out.println("Source Account Balance: R" + sourceAccount.getBalance());
            System.out.println("Destination Account Balance: R" + destAccount.getBalance() + "\n");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private void viewTransactionHistory() {
        System.out.println(" TRANSACTION HISTORY \n");

        System.out.print("Enter account number (or press Enter for all transactions): ");
        String accountNumber = scanner.nextLine().trim();

        List<Transaction> transactionList;

        if (accountNumber.isEmpty()) {
            transactionList = bankManager.getAllTransactions();
        } else {
            if (!bankManager.accountExists(accountNumber)) {
                System.out.println("Error: Account not found.\n");
                return;
            }
            transactionList = bankManager.getTransactionHistory(accountNumber);
        }

        if (transactionList.isEmpty()) {
            System.out.println("No transactions found.\n");
            return;
        }

        System.out.println();
        for (Transaction transaction : transactionList) {
            System.out.println(transaction);
        }
        System.out.println("\nTotal transactions: " + transactionList.size() + "\n");
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }

    private BigDecimal getBigDecimalInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                BigDecimal value = new BigDecimal(input);
                if (value.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println("Error: Amount must be positive.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid amount.");
            }
        }
    }
}
