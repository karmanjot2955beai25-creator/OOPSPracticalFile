import java.util.Scanner;
public class ClassAttendanceAnalysis {

    static void readAttendance(double[] attendance, Scanner sc) {
        for (int i = 0; i < attendance.length; i++) {
            System.out.print("Enter attendance of Student " + (i + 1) + ": ");
            attendance[i] = sc.nextDouble();
        }
    }

    static double calculateAverage(double[] attendance) {
        double sum = 0;
        for (int i = 0; i < attendance.length; i++) {
            sum += attendance[i];
        }
        return sum / attendance.length;
    }

    static int countShortage(double[] attendance) {
        int count = 0;
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] < 75)
                count++;
        }
        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Students: ");
        int n = sc.nextInt();

        double[] attendance = new double[n];

        readAttendance(attendance, sc);

        System.out.println("\nCLASS ATTENDANCE");
        System.out.printf("Average Attendance = %.2f%%\n", calculateAverage(attendance));
        System.out.println("Students Below 75% = " + countShortage(attendance));

        sc.close();
    }
}
