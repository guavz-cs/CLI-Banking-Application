import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BankManager {
    private HashMap<String, Account> accounts;
    private List<Transaction> transactions;
    private int accountNumberCounter;

    public BankManager() {
        this.accounts = FileHandler.loadAccounts();
        this.transactions = FileHandler.loadTransactions();
        this.accountNumberCounter = calculateNextAccountNumber();
    }

    private int calculateNextAccountNumber() {
        int maxNumber = 10000;
        for (String accountNum : accounts.keySet()) {
            try {
                int num = Integer.parseInt(accountNum);
                if (num > maxNumber) {
                    maxNumber = num;
                }
            } catch (NumberFormatException e) {

            }
        }
        return maxNumber + 1;
    }

    private String generateAccountNumber() {
        return String.valueOf(accountNumberCounter++);
    }

    public String createAccount(String accountName, String accountType) {
        String accountNumber = generateAccountNumber();
        Account account = new Account(accountNumber, accountName, accountType);
        accounts.put(accountNumber, account);
        FileHandler.saveAccounts(accounts);
        return accountNumber;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }

    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    public void deposit(String accountNumber, BigDecimal amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }

        account.deposit(amount);

        String[] accountNums = {accountNumber};
        Transaction transaction = new Transaction("DEPOSIT", amount, accountNums, account.getBalance());
        transactions.add(transaction);

        FileHandler.saveAccounts(accounts);
        FileHandler.saveTransactions(transactions);
    }

    public void withdraw(String accountNumber, BigDecimal amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found");
        }

        account.withdraw(amount);

        String[] accountNums = {accountNumber};
        Transaction transaction = new Transaction("WITHDRAWAL", amount, accountNums, account.getBalance());
        transactions.add(transaction);

        FileHandler.saveAccounts(accounts);
        FileHandler.saveTransactions(transactions);
    }

    public void transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        Account fromAccount = accounts.get(fromAccountNumber);
        Account toAccount = accounts.get(toAccountNumber);

        if (fromAccount == null) {
            throw new IllegalArgumentException("Source account not found");
        }
        if (toAccount == null) {
            throw new IllegalArgumentException("Destination account not found");
        }

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);

        String[] accountNums = {fromAccountNumber, toAccountNumber};
        Transaction transaction = new Transaction("TRANSFER", amount, accountNums, fromAccount.getBalance());
        transactions.add(transaction);

        FileHandler.saveAccounts(accounts);
        FileHandler.saveTransactions(transactions);
    }

    public List<Transaction> getTransactionHistory(String accountNumber) {
        List<Transaction> accountTransactions = new ArrayList<>();
        for (Transaction transaction : transactions) {
            String[] accountNums = transaction.getAccountNumbers();
            for (String accNum : accountNums) {
                if (accNum.equals(accountNumber)) {
                    accountTransactions.add(transaction);
                    break;
                }
            }
        }
        return accountTransactions;
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }
}
