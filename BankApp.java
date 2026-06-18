import java.util.*;

class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account =
            new BankAccount(1001, "Rahul", 1234, 5000.0);

        System.out.println("Welcome to kodnest bank!");
        System.out.println("Enter Pin");

        int enteredPin = sc.nextInt();

        if (account.login(enteredPin)) {

            while (true) {

                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Display Account Details");
                System.out.println("5. Exit");
                System.out.println("Enter your choice");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        account.checkBalance();
                        break;

                    case 2:
                        System.out.println("Enter amount to deposit");
                        account.deposit(sc.nextDouble());
                        break;

                    case 3:
                        System.out.println("Enter amount to withdraw");
                        account.withdraw(sc.nextDouble());
                        break;

                    case 4:
                        account.displayAccountDetails();
                        break;

                    case 5:
                        System.out.println("Thank you for using our bank!");
                        return;

                    default:
                        System.out.println("Invalid choice");
                }
            }
        }
    }
}