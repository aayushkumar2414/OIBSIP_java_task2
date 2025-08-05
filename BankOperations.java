import java.util.Scanner;

public class BankOperations {
    private Scanner sc = new Scanner(System.in);
    private ATM atm;

    public void start() {
        System.out.println("Welcome to Java ATM!");
        System.out.print("Enter User ID: ");
        String id = sc.nextLine();
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (id.equals("user123") && pin.equals("1234")) {
            User user = new User(id, pin, 10000);
            atm = new ATM(user);
            showMenu();
        } else {
            System.out.println("Invalid credentials. Try again.");
        }
    }

    private void showMenu() {
        while (true) {
            System.out.println("\nATM Menu:");
            System.out.println("1. Transaction History");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    atm.showTransactionHistory();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ₹");
                    atm.deposit(sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter withdraw amount: ₹");
                    atm.withdraw(sc.nextDouble());
                    break;
                case 4:
                    sc.nextLine(); // Clear newline
                    System.out.print("Enter receiver ID: ");
                    String receiver = sc.nextLine();
                    System.out.print("Enter transfer amount: ₹");
                    atm.transfer(sc.nextDouble(), receiver);
                    break;
                case 5:
                    System.out.println("Current Balance: ₹" + atm.getBalance());
                    break;
                case 6:
                    System.out.println("Thank you for using the ATM.");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
