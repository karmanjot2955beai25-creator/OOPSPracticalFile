import java.util.Scanner;

public class InternalAssessmentSummary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] marks = new int[5][3];

        System.out.println("Enter marks of 5 students (3 assessments each):");

        for (int i = 0; i < 5; i++) {
            System.out.println("Student " + (i + 1));

            for (int j = 0; j < 3; j++) {
                System.out.print("Assessment " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nRESULT");

        for (int i = 0; i < 5; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            double average = total / 3.0;

            System.out.println("Student " + (i + 1) +
                    " Total = " + total +
                    " Average = " + average);
        }

        sc.close();
    }
}
