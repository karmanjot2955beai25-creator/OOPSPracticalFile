import java.util.Scanner;

public class DailyExpenseTracker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] expense = new double[7];

        double total = 0;

        System.out.println("Enter expenses for 7 days:");

        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + ": ");
            expense[i] = sc.nextDouble();
            total += expense[i];
        }

        System.out.print("Enter Daily Budget Limit: ");
        double budget = sc.nextDouble();

        int aboveBudget = 0;

        for (int i = 0; i < 7; i++) {
            if (expense[i] > budget)
                aboveBudget++;
        }

        double average = total / 7;

        System.out.println("\nEXPENSE REPORT");
        System.out.printf("Total Spending = Rs. %.2f\n", total);
        System.out.printf("Average Spending = Rs. %.2f\n", average);
        System.out.println("Days Above Budget = " + aboveBudget);

        sc.close();
    }
}
