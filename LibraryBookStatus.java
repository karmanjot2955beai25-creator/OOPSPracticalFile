import java.util.Scanner;

class Book {

    String bookId;
    String title;
    String author;
    boolean issued = false;

    void readData(Scanner sc) {

        System.out.print("Enter Book ID: ");
        bookId = sc.nextLine();

        System.out.print("Enter Title: ");
        title = sc.nextLine();

        System.out.print("Enter Author: ");
        author = sc.nextLine();
    }

    void issueBook() {

        if (!issued) {
            issued = true;
            System.out.println("Book Issued Successfully");
        } else {
            System.out.println("Book Already Issued");
        }
    }

    void returnBook() {

        if (issued) {
            issued = false;
            System.out.println("Book Returned Successfully");
        } else {
            System.out.println("Book Already Available");
        }
    }

    void display() {

        System.out.println("\nBook ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);

        if (issued)
            System.out.println("Status: Issued");
        else
            System.out.println("Status: Available");
    }
}

public class LibraryBookStatus {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book b = new Book();

        b.readData(sc);

        b.issueBook();
        b.display();

        b.returnBook();
        b.display();

        sc.close();
    }
}
