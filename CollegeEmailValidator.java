import java.util.Scanner;

public class CollegeEmailValidator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        if (email.indexOf('@') > 0 &&
            email.indexOf('@') == email.lastIndexOf('@') &&
            email.endsWith("@chitkara.edu.in")) {

            System.out.println("Valid College Email");
        } else {
            System.out.println("Invalid College Email");
        }

        sc.close();
    }
}
