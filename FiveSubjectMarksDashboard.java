import java.util.Scanner;

public class FiveSubjectMarksDashboard {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        int total = 0;
        int pass = 0;
        int fail = 0;

        System.out.println("Enter marks of 5 subjects:");

        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();

            total += marks[i];

            if (marks[i] >= 40)
                pass++;
            else
                fail++;
        }

        double average = total / 5.0;

        System.out.println("\nMARKS DASHBOARD");
        System.out.println("Total = " + total);
        System.out.printf("Average = %.2f\n", average);
        System.out.println("Passed Subjects = " + pass);
        System.out.println("Failed Subjects = " + fail);

        sc.close();
    }
}
