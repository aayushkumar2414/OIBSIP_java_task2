import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ATMGUI extends JFrame {
    private double balance = 10000;
    private ArrayList<String> transactions = new ArrayList<>();

    private JTextArea displayArea;

    public ATMGUI() {
        setTitle("Java ATM Interface");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel heading = new JLabel("Welcome to Java ATM", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        add(heading, BorderLayout.NORTH);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 10, 10));

        JButton historyBtn = new JButton("Transaction History");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton depositBtn = new JButton("Deposit");
        JButton transferBtn = new JButton("Transfer");
        JButton quitBtn = new JButton("Quit");

        buttonPanel.add(historyBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(depositBtn);
        buttonPanel.add(transferBtn);
        buttonPanel.add(quitBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        historyBtn.addActionListener(e -> showTransactions());

        withdrawBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter amount to withdraw:");
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    transactions.add("Withdrawn: ₹" + amount);
                    showMessage("Withdrawn ₹" + amount + " successfully.");
                } else {
                    showMessage("Invalid or insufficient amount.");
                }
            } catch (Exception ex) {
                showMessage("Invalid input.");
            }
        });

        depositBtn.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter amount to deposit:");
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0) {
                    balance += amount;
                    transactions.add("Deposited: ₹" + amount);
                    showMessage("Deposited ₹" + amount + " successfully.");
                } else {
                    showMessage("Invalid amount.");
                }
            } catch (Exception ex) {
                showMessage("Invalid input.");
            }
        });

        transferBtn.addActionListener(e -> {
            String receiver = JOptionPane.showInputDialog(this, "Enter receiver ID:");
            String input = JOptionPane.showInputDialog(this, "Enter amount to transfer:");
            try {
                double amount = Double.parseDouble(input);
                if (amount > 0 && amount <= balance) {
                    balance -= amount;
                    transactions.add("Transferred ₹" + amount + " to " + receiver);
                    showMessage("Transferred ₹" + amount + " to " + receiver);
                } else {
                    showMessage("Invalid or insufficient amount.");
                }
            } catch (Exception ex) {
                showMessage("Invalid input.");
            }
        });

        quitBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Exit", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    private void showTransactions() {
        if (transactions.isEmpty()) {
            displayArea.setText("No transactions yet.");
        } else {
            StringBuilder sb = new StringBuilder("Transaction History:\n");
            for (String t : transactions) {
                sb.append(t).append("\n");
            }
            sb.append("Current Balance: ₹").append(balance);
            displayArea.setText(sb.toString());
        }
    }

    private void showMessage(String message) {
        displayArea.setText(message + "\nCurrent Balance: ₹" + balance);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ATMGUI().setVisible(true);
        });
    }
}
