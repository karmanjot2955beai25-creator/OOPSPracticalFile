import java.util.Scanner;

public class TaxAdjustedArray {

    static double[] addTax(double[] prices, double gst) {

        double[] newPrices = new double[prices.length];

        for (int i = 0; i < prices.length; i++) {
            newPrices[i] = prices[i] + (prices[i] * gst / 100);
        }

        return newPrices;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Items: ");
        int n = sc.nextInt();

        double[] prices = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Price " + (i + 1) + ": ");
            prices[i] = sc.nextDouble();
        }

        System.out.print("Enter GST Percentage: ");
        double gst = sc.nextDouble();

        double[] updated = addTax(prices, gst);

        System.out.println("\nORIGINAL PRICES");
        for (int i = 0; i < n; i++) {
            System.out.print(prices[i] + " ");
        }

        System.out.println("\nGST ADJUSTED PRICES");
        for (int i = 0; i < n; i++) {
            System.out.printf("%.2f ", updated[i]);
        }

        sc.close();
    }
}
