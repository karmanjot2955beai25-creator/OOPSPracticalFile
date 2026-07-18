import java.util.Scanner;

public class MonthlySalesPerformance {

    static void readSales(double[] sales, Scanner sc) {
        for (int i = 0; i < sales.length; i++) {
            System.out.print("Month " + (i + 1) + ": ");
            sales[i] = sc.nextDouble();
        }
    }

    static double calculateTotal(double[] sales) {
        double total = 0;
        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }
        return total;
    }

    static double calculateAverage(double[] sales) {
        return calculateTotal(sales) / sales.length;
    }

    static int countTargetMonths(double[] sales, double target) {
        int count = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= target)
                count++;
        }
        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] sales = new double[12];

        System.out.println("Enter Sales of 12 Months:");
        readSales(sales, sc);

        System.out.print("Enter Target Sales: ");
        double target = sc.nextDouble();

        System.out.println("\nSALES REPORT");
        System.out.printf("Annual Sales = %.2f\n", calculateTotal(sales));
        System.out.printf("Average Sales = %.2f\n", calculateAverage(sales));
        System.out.println("Months Achieving Target = " + countTargetMonths(sales, target));

        sc.close();
    }
}
