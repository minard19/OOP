import java.util.Scanner;


public class ExpenseTrackerLastName {

    // Void method to display the program title
    public static void Title() {
        System.out.println("||====================================||");
        System.out.println("||------PERSONAL EXPENSE TRACKER------||");
        System.out.println("||====================================||");
    }

    // Non-void method to calculate total expenses
    public static double Total(double fd, double tr, double ot) {
        return fd + tr + ot;
    }

    // Non-void method to check budget status
    public static String BudgetStatus(double total, double budget) {
        if (total > budget) {
            return "You have exceeded your budget!";
        } else {
            return "Great job! You are within your budget.";
        }
    }

    // Non-void method to display total expense
    public static void Results(double total, String status, double remaining) {
        System.out.println("\n-------- Summary Report --------");
        System.out.printf("Total Expenses: %.2f\n", total);
        System.out.printf("Remaining Balance: %.2f\n", remaining);
        System.out.println("Status: " + status);
        System.out.println("-----------------------");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Display Program Title
        Title();

        // Accept User Input
        System.out.print("Enter monthly budget: ");
        double budget = input.nextDouble();

        System.out.print("Enter food expenses: ");
        double food = input.nextDouble();

        System.out.print("Enter transportation expenses: ");
        double transpo = input.nextDouble();

        System.out.print("Enter other expenses: ");
        double others = input.nextDouble();

        // Calculate Total
        double total = Total(food, transpo, others);

        // Check Budget Status
        String status = BudgetStatus(total, budget);

        // Compute Remaining Budget
        double remaining = budget - total;

        // Display Final Output
        Results(total, status, remaining);

        input.close();
    }

    
}