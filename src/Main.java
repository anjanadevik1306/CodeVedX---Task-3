import dao.BookDAO;
import java.util.List;
import java.util.Scanner;
import model.Book;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BookDAO bookDAO = new BookDAO();

        while (true) {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Available Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter author name: ");
                    String author = scanner.nextLine();

                    bookDAO.addBook(new Book(title, author));
                    break;


                case 2:
                    List<Book> books = bookDAO.getAvailableBooks();

                    if (books.isEmpty()) {
                        System.out.println("No available books.");
                    } else {
                        for (Book book : books) {
                            System.out.println(book);
                        }
                    }
                    break;


                case 3:
                    System.out.print("Enter book ID to issue: ");
                    int issueId = scanner.nextInt();

                    bookDAO.issueBook(issueId);
                    break;


                case 4:
                    System.out.print("Enter book ID to return: ");
                    int returnId = scanner.nextInt();

                    bookDAO.returnBook(returnId);
                    break;


                case 5:
                    System.out.println("Exiting application...");
                    scanner.close();
                    return;


                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}