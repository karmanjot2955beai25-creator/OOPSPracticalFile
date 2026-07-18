import java.util.Scanner;

public class CampusAreaUtility {

    static double area(double side) {
        return side * side;
    }

    static double area(double length, double width) {
        return length * width;
    }

    static double area(int radius) {
        return 3.14 * radius * radius;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Square");
        System.out.println("2. Rectangle");
        System.out.println("3. Circle");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Enter Side: ");
            double side = sc.nextDouble();
            System.out.println("Area = " + area(side));
        }

        else if (choice == 2) {
            System.out.print("Enter Length: ");
            double length = sc.nextDouble();

            System.out.print("Enter Width: ");
            double width = sc.nextDouble();

            System.out.println("Area = " + area(length, width));
        }

        else if (choice == 3) {
            System.out.print("Enter Radius: ");
            int radius = sc.nextInt();

            System.out.println("Area = " + area(radius));
        }

        else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
