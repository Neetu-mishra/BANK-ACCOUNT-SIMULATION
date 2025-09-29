import java.util.Scanner;

public class BankAccountSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number: ");
        String accNum = sc.nextLine().trim();
        System.out.print("Enter initial balance: ");
        double initBal = readDouble(sc);

        Account account = new Account(accNum, initBal);
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt(sc);
            switch (choice) {
                case 1:
                    System.out.print("Deposit amount: ");
                    account.deposit(readDouble(sc));
                    break;
                case 2:
                    System.out.print("Withdraw amount: ");
                    account.withdraw(readDouble(sc));
                    break;
                case 3:
                    System.out.printf("Current Balance: %.2f%n", account.getBalance());
                    break;
                case 4:
                    account.printHistory();
                    break;
                case 5:
                    System.out.println("Exiting. Thank you!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    private static void showMenu() {
        System.out.println("\n--- Bank Menu ---");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Show Balance");
        System.out.println("4. Show Transaction History");
        System.out.println("5. Exit");
        System.out.print("Choose (1-5): ");
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a number: ");
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine(); // consume newline
        return val;
    }

    private static double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a valid amount: ");
            sc.next();
        }
        double val = sc.nextDouble();
        sc.nextLine(); // consume newline
        return val;
    }
}