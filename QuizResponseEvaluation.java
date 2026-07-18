import java.util.Scanner;

public class QuizResponseEvaluation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char[] answerKey = new char[10];
        char[] response = new char[10];

        System.out.println("Enter Answer Key:");

        for (int i = 0; i < 10; i++) {
            answerKey[i] = sc.next().charAt(0);
        }

        System.out.println("Enter Student Responses:");

        for (int i = 0; i < 10; i++) {
            response[i] = sc.next().charAt(0);
        }

        int correct = 0;
        int incorrect = 0;
        int unattempted = 0;

        for (int i = 0; i < 10; i++) {

            if (response[i] == 'X' || response[i] == 'x')
                unattempted++;

            else if (response[i] == answerKey[i])
                correct++;

            else
                incorrect++;
        }

        System.out.println("\nQUIZ RESULT");
        System.out.println("Correct = " + correct);
        System.out.println("Incorrect = " + incorrect);
        System.out.println("Unattempted = " + unattempted);

        sc.close();
    }
}