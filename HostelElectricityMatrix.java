import java.util.Scanner;

public class HostelElectricityMatrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] units = new int[4][7];
        int hostelTotal = 0;

        System.out.println("Enter electricity units:");

        for (int i = 0; i < 4; i++) {

            int roomTotal = 0;

            System.out.println("Room " + (i + 1));

            for (int j = 0; j < 7; j++) {

                System.out.print("Day " + (j + 1) + ": ");
                units[i][j] = sc.nextInt();

                roomTotal += units[i][j];
            }

            hostelTotal += roomTotal;

            System.out.println("Weekly Units = " + roomTotal);
            System.out.println();
        }

        System.out.println("Total Hostel Consumption = " + hostelTotal);

        sc.close();
    }
}
