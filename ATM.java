import java.util.ArrayList;

public class ATM {
    private User user;
    private ArrayList<Transaction> transactionHistory;

    public ATM(User user) {
        this.user = user;
        this.transactionHistory = new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount > 0) {
            user.setBalance(user.getBalance() + amount);
            transactionHistory.add(new Transaction("Deposited", amount));
            System.out.println("Deposited ₹" + amount + " successfully.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && user.getBalance() >= amount) {
            user.setBalance(user.getBalance() - amount);
            transactionHistory.add(new Transaction("Withdrawn", amount));
            System.out.println("Withdrawn ₹" + amount + " successfully.");
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    public void transfer(double amount, String receiverId) {
        if (amount > 0 && user.getBalance() >= amount) {
            user.setBalance(user.getBalance() - amount);
            transactionHistory.add(new Transaction("Transferred to " + receiverId, amount));
            System.out.println("Transferred ₹" + amount + " to " + receiverId);
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    public void showTransactionHistory() {
        System.out.println("\n--- Transaction History ---");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : transactionHistory) {
                System.out.println(t.getDetails());
            }
        }
    }

    public double getBalance() {
        return user.getBalance();
    }
}
