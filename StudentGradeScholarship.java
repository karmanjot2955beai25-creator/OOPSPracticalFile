import java.util.Scanner;

public class StudentGradeScholarship {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Percentage: ");
        double percentage = sc.nextDouble();

        char grade;

        if (percentage >= 90)
            grade = 'A';
        else if (percentage >= 75)
            grade = 'B';
        else if (percentage >= 60)
            grade = 'C';
        else if (percentage >= 40)
            grade = 'D';
        else
            grade = 'F';

        System.out.println("Grade: " + grade);

        if (percentage >= 85)
            System.out.println("Scholarship: Eligible");
        else
            System.out.println("Scholarship: Not Eligible");

        sc.close();
    }
}