import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FileHandler {
    private static final String ACCOUNTS_FILE = "accounts.csv";
    private static final String TRANSACTIONS_FILE = "transactions.csv";

    public static void saveAccounts(HashMap<String, Account> accounts) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ACCOUNTS_FILE))) {
            for (Account account : accounts.values()) {
                writer.println(account.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    public static HashMap<String, Account> loadAccounts() {
        HashMap<String, Account> accounts = new HashMap<>();
        File file = new File(ACCOUNTS_FILE);

        if (!file.exists()) {
            return accounts;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ACCOUNTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String accountNumber = parts[0];
                    String accountName = parts[1];
                    String accountType = parts[2];
                    BigDecimal balance = new BigDecimal(parts[3]);

                    Account account = new Account(accountNumber, accountName, accountType, balance);
                    accounts.put(accountNumber, account);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }

        return accounts;
    }

    public static void saveTransactions(List<Transaction> transactions) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TRANSACTIONS_FILE))) {
            for (Transaction transaction : transactions) {
                writer.println(transaction.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error saving transactions: " + e.getMessage());
        }
    }

    public static List<Transaction> loadTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        File file = new File(TRANSACTIONS_FILE);

        if (!file.exists()) {
            return transactions;
        }

        int maxID = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(TRANSACTIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    int transactionID = Integer.parseInt(parts[0]);
                    String transactionType = parts[1];
                    BigDecimal amount = new BigDecimal(parts[2]);
                    String[] accountNumbers = parts[3].split(";");
                    BigDecimal resultingBalance = new BigDecimal(parts[4]);
                    LocalDateTime dateTime = LocalDateTime.parse(parts[5]);

                    Transaction transaction = new Transaction(transactionID, transactionType,
                            amount, accountNumbers, resultingBalance, dateTime);
                    transactions.add(transaction);

                    if (transactionID > maxID) {
                        maxID = transactionID;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading transactions: " + e.getMessage());
        }

        Transaction.setTransactionIDCounter(maxID);

        return transactions;
    }
}
