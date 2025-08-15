import java.util.Scanner;

public class ATM {
    private Scanner scanner = new Scanner(System.in);
    private User user;
    private TransactionHistory history;
    private BankOperations operations;

    public ATM(User user) {
        this.user = user;
        this.history = new TransactionHistory();
        this.operations = new BankOperations(user, history);
    }

    public void start() {
        while (true) {
            System.out.println("\nATM Menu:");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");

            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    history.printHistory();
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmt = scanner.nextDouble();
                    operations.withdraw(withdrawAmt);
                    break;
                case 3:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmt = scanner.nextDouble();
                    operations.deposit(depositAmt);
                    break;
                case 4:
                    System.out.print("Enter recipient user ID: ");
                    String receiverId = scanner.next();
                    User receiver = new User(receiverId, "0000", 0); // dummy receiver
                    System.out.print("Enter amount to transfer: ₹");
                    double transferAmt = scanner.nextDouble();
                    operations.transfer(receiver, transferAmt);
                    break;
                case 5:
                    System.out.println("Thank you for using the ATM.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}