import java.util.ArrayList;
import java.util.List;

public class TransactionHistory {
    private List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(String type, double amount) {
        transactions.add(new Transaction(type, amount));
    }

    public void printHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transaction history.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        }
    }
}