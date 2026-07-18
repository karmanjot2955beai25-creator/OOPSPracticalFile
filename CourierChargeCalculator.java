import java.util.Scanner;

public class CourierChargeCalculator {

    static double calculateCharge(double weight) {
        return weight * 50;
    }

    static double calculateCharge(double weight, double distance) {
        return (weight * 50) + (distance * 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Local Delivery");
        System.out.println("2. Outstation Delivery");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        if (choice == 1) {
            System.out.println("Courier Charge = Rs. " + calculateCharge(weight));
        } else {
            System.out.print("Enter Distance (km): ");
            double distance = sc.nextDouble();
            System.out.println("Courier Charge = Rs. " + calculateCharge(weight, distance));
        }

        sc.close();
    }
}