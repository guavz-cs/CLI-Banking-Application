import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private static int transactionIDCounter = 0;
    private int transactionID;
    private String transactionType;
    private BigDecimal amount;
    private String[] accountNumbers;
    private BigDecimal resultingBalance;
    private LocalDateTime dateTime;

    public Transaction(String transactionType, BigDecimal amount, String[] accountNumbers, BigDecimal resultingBalance) {
        this.transactionID = ++transactionIDCounter;
        this.transactionType = transactionType;
        this.amount = amount;
        this.accountNumbers = accountNumbers;
        this.resultingBalance = resultingBalance;
        this.dateTime = LocalDateTime.now();
    }

    public Transaction(int transactionID, String transactionType, BigDecimal amount,
                       String[] accountNumbers, BigDecimal resultingBalance, LocalDateTime dateTime) {
        this.transactionID = transactionID;
        this.transactionType = transactionType;
        this.amount = amount;
        this.accountNumbers = accountNumbers;
        this.resultingBalance = resultingBalance;
        this.dateTime = dateTime;
    }

    public static void setTransactionIDCounter(int maxID) {
        transactionIDCounter = maxID;
    }

    public int getTransactionID() {
        return transactionID;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String[] getAccountNumbers() {
        return accountNumbers;
    }

    public BigDecimal getResultingBalance() {
        return resultingBalance;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "Transaction [ID=" + transactionID +
                ", Type=" + transactionType +
                ", Amount=R" + amount +
                ", Accounts=" + String.join(",", accountNumbers) +
                ", Balance=R" + resultingBalance +
                ", Date=" + dateTime.format(formatter) + "]";
    }

    public String toCSV() {
        return transactionID + "," + transactionType + "," + amount.toString() + "," +
                String.join(";", accountNumbers) + "," + resultingBalance.toString() + "," +
                dateTime.toString();
    }
}