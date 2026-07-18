import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    double marks;
    double attendance;

    void readData(Scanner sc) {
        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Marks: ");
        marks = sc.nextDouble();

        System.out.print("Enter Attendance (%): ");
        attendance = sc.nextDouble();
    }

    void displayProfile() {
        System.out.println("\nStudent Details");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Attendance: " + attendance + "%");

        if (marks >= 40)
            System.out.println("Result: PASS");
        else
            System.out.println("Result: FAIL");
    }
}

public class StudentAcademicProfile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        s.readData(sc);
        s.displayProfile();

        sc.close();
    }
}
