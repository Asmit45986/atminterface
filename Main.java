import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to ATM");
        System.out.print("Enter User ID: ");
        String userId = scanner.next();
        System.out.print("Enter PIN: ");
        String pin = scanner.next();

        if (userId.equals("user123") && pin.equals("1234")) {
            User user = new User(userId, pin, 1000.0); // initial balance
            ATM atm = new ATM(user);
            atm.start();
        } else {
            System.out.println("Invalid credentials.");
        }
    }
}