import java.util.Scanner;

public class ElectricityConsumptionEstimator {

    static double calculateBill(int units) {
        return units * 6;
    }

    static double calculateBill(int units, double equipmentCharge) {
        return (units * 6) + equipmentCharge;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Room");
        System.out.println("2. Laboratory");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter Units: ");
        int units = sc.nextInt();

        if (choice == 1) {
            System.out.println("Electricity Bill = Rs. " + calculateBill(units));
        }

        else if (choice == 2) {
            System.out.print("Enter Equipment Charge: ");
            double charge = sc.nextDouble();

            System.out.println("Electricity Bill = Rs. " + calculateBill(units, charge));
        }

        else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}