import java.util.Scanner;

public class ATMSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double balance = 1000;

        while (true) {

            System.out.println("\n--- ATM System ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Choose an option: ");
            int choice = input.nextInt();

            if (choice == 1) {
                System.out.println("Current Balance: " + balance);

            } else if (choice == 2) {

                System.out.print("Enter deposit amount: ");
                double deposit = input.nextDouble();

                balance += deposit;

                System.out.println("Deposit successful.");

            } else if (choice == 3) {

                System.out.print("Enter withdrawal amount: ");
                double withdraw = input.nextDouble();

                if (withdraw > balance) {
                    System.out.println("Insufficient balance.");
                } else {
                    balance -= withdraw;
                    System.out.println("Withdrawal successful.");
                }

            } else if (choice == 4) {

                System.out.println("Exiting ATM...");
                break;

            } else {

                System.out.println("Invalid option.");
            }
        }

        input.close();
    }
}
