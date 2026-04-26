import java.util.Scanner;

public class StudentGradeEvaluatorLagahit {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- Input Section ---
        System.out.print("Enter Student Name: ");
        String sname = input.nextLine();

        System.out.print("Enter Prelim Grade: ");
        double preg = input.nextDouble();
        System.out.print("Enter Midterm Grade: ");
        double midg = input.nextDouble();
        System.out.print("Enter Final Grade: ");
        double fing = input.nextDouble();

        // --- Process Section ---
        // Input validation: Grades must be between 0 and 100
        if (preg < 0 || preg > 100 || midg < 0 || midg > 100 || fing < 0 || fing > 100) {
            System.out.println("Invalid grade input");
        } else {
            // Call user-defined methods
            double average = computeAverage(preg, midg, fing);
            String remark = determineRemark(average);

            // --- Output Section ---
            System.out.println("\n--- Evaluation Result ---");
            System.out.println("Student Name: " + sname);
            System.out.println("Average Grade: " + average);
            System.out.println("Remark: " + remark);
        }

        input.close();
    }

    // User-defined Method 1: Compute the average
    public static double computeAverage(double prelim, double midterm, double finalExam) {
        return (prelim + midterm + finalExam) / 3;
    }

    // User-defined Method 2: Determine remark using if-else
    public static String determineRemark(double avg) {
        if (avg >= 90 && avg <= 100) {
            return "Excellent";
        } else if (avg >= 80) {
            return "Very Good";
        } else if (avg >= 75) {
            return "Good";
        } else {
            return "Failed";
        }
    }
}