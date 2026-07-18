import java.util.Scanner;

public class UniversityParkingFeeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Vehicle Type (1=Bike, 2=Car): ");
        int type = sc.nextInt();

        System.out.print("Enter Parking Hours: ");
        int hours = sc.nextInt();

        double fee;

        if (type == 1) {
            fee = hours * 10;
            System.out.println("Vehicle: Bike");
        } else {
            fee = hours * 20;
            System.out.println("Vehicle: Car");
        }

        System.out.println("Parking Hours: " + hours);
        System.out.println("Parking Fee: Rs. " + fee);

        sc.close();
    }
}
