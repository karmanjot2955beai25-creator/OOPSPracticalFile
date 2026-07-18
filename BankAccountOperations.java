import java.util.Scanner;

class BankAccount {

    int accountNo;
    String holderName;
    double balance;

    void readData(Scanner sc) {
        System.out.print("Enter Account Number: ");
        accountNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Holder Name: ");
        holderName = sc.nextLine();

        System.out.print("Enter Balance: ");
        balance = sc.nextDouble();
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance)
            balance -= amount;
        else
            System.out.println("Insufficient Balance");
    }

    void display() {
        System.out.println("\nAccount Number: " + accountNo);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: Rs. " + balance);
    }
}

public class BankAccountOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount b = new BankAccount();

        b.readData(sc);

        System.out.print("Deposit Amount: ");
        b.deposit(sc.nextDouble());

        System.out.print("Withdraw Amount: ");
        b.withdraw(sc.nextDouble());

        b.display();

        sc.close();
    }
}