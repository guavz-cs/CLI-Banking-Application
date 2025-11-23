import java.math.BigDecimal;

public class Account {
    private String accountNumber;
    private String accountName;
    private String accountType;
    private BigDecimal balance;

    public Account(String accountNumber, String accountName, String accountType) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.accountType = accountType;
        this.balance = BigDecimal.ZERO;
    }

    public Account(String accountNumber, String accountName, String accountType, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.accountType = accountType;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public String getAccountType() {
        return accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount.compareTo(this.balance) > 0) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        this.balance = this.balance.subtract(amount);
    }

    @Override
    public String toString() {
        return "Account [Number=" + accountNumber +
                ", Name=" + accountName +
                ", Type=" + accountType +
                ", Balance=R" + balance + "]";
    }

    public String toCSV() {
        return accountNumber + "," + accountName + "," + accountType + "," + balance.toString();
    }
}