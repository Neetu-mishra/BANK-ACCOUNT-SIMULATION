import java.text.SimpleDateFormat;
import java.util.Date;

public class Transaction {
    private final Date date;
    private final String type; // "Deposit", "Withdraw", "Initial"
    private final double amount;
    private final double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.date = new Date();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    @Override
    public String toString() {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return fmt.format(date) + " | " + type + " | Amount: " + amount + " | Balance: " + balanceAfter;
    }

    // Getters if needed
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public double getBalanceAfter() { return balanceAfter; }
    public Date getDate() { return date; }
}