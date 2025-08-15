public class BankOperations {
    private User user;
    private TransactionHistory history;

    public BankOperations(User user, TransactionHistory history) {
        this.user = user;
        this.history = history;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }
        user.setBalance(user.getBalance() + amount);
        history.addTransaction("Deposit", amount);
        System.out.println("₹" + amount + " deposited.");
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > user.getBalance()) {
            System.out.println("Invalid amount or insufficient balance.");
            return;
        }
        user.setBalance(user.getBalance() - amount);
        history.addTransaction("Withdraw", amount);
        System.out.println("₹" + amount + " withdrawn.");
    }

    public void transfer(User receiver, double amount) {
        if (amount <= 0 || amount > user.getBalance()) {
            System.out.println("Invalid amount or insufficient balance.");
            return;
        }
        user.setBalance(user.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);
        history.addTransaction("Transfer to " + receiver.getUserId(), amount);
        System.out.println("₹" + amount + " transferred to " + receiver.getUserId());
    }

    public void showBalance() {
        System.out.println("Current Balance: ₹" + user.getBalance());
    }
}