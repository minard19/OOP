import java.util.Scanner;

public class BasicATMSystemLastName {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double bal = 5000.0;
        int choice;

        do {
            // Display the Menu
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");
            choice = input.nextInt();

            // Process selection using switch statement
            switch (choice) {
                case 1:
                    System.out.println("Current Balance: PHP " + bal);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = input.nextDouble();
                    if (deposit > 0) {
                        bal += deposit;
                        System.out.println("Successfully deposited PHP " + deposit);
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawal = input.nextDouble();

                    // Validation logic using if-else
                    if (withdrawal > 2000) {
                        System.out.println("Error: Maximum withdrawal per transaction is PHP 2,000.");
                    } else if (withdrawal > bal) {
                        System.out.println("Error: Insufficient funds.");
                    } else if (withdrawal <= 0) {
                        System.out.println("Error: Invalid amount.");
                    } else {
                        bal -= withdrawal;
                        System.out.println("Successfully withdrew PHP " + withdrawal);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4); 

        input.close();
    }
}