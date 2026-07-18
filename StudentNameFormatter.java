import java.util.Scanner;

public class StudentNameFormatter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("First Name: ");
        String first = sc.nextLine().trim();

        System.out.print("Middle Name: ");
        String middle = sc.nextLine().trim();

        System.out.print("Last Name: ");
        String last = sc.nextLine().trim();

        first = first.substring(0,1).toUpperCase() + first.substring(1).toLowerCase();
        middle = middle.substring(0,1).toUpperCase() + middle.substring(1).toLowerCase();
        last = last.substring(0,1).toUpperCase() + last.substring(1).toLowerCase();

        System.out.println("\nFormatted Name: " + first + " " + middle + " " + last);
        System.out.println("Initial Format: " +
                first.charAt(0) + ". " +
                middle.charAt(0) + ". " +
                last);

        sc.close();
    }
}
