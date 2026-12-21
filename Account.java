import java.util.ArrayList;

public class Account {
    private String accountNumber;
    private String holderName;
    private long balanceInPaise; // money in paise - float problem undadu
    private ArrayList<String> transactions;

    public Account(String accountNumber, String holderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.transactions = new ArrayList<>();
        if (initialBalance < 0) {
            System.out.println("Invalid initial balance!");
            this.balanceInPaise = 0;
        } else {
            this.balanceInPaise = Math.round(initialBalance * 100);
            transactions.add("Account opened with Rs." + initialBalance);
        }
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balanceInPaise / 100.0; }
    public ArrayList<String> getTransactions() { return transactions; }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid! Deposit amount must be > 0");
            return false;
        }
        balanceInPaise += Math.round(amount * 100);
        transactions.add("Deposited Rs." + amount + " | Balance: Rs." + getBalance());
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid! Withdraw amount must be > 0");
            return false;
        }
        long amtPaise = Math.round(amount * 100);
        if (amtPaise > balanceInPaise) {
            System.out.println("Insufficient balance!");
            return false;
        }
        balanceInPaise -= amtPaise;
        transactions.add("Withdrew Rs." + amount + " | Balance: Rs." + getBalance());
        return true;
    }

    public void showHistory() {
        System.out.println("\n--- Transaction History for " + accountNumber + " ---");
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}
