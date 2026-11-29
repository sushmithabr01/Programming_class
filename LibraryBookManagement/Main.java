import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookOperations op = new BookOperations();
        BookDAO dao = new BookDAO();

        dao.retrieveBooks(op);

        while (true) {

            System.out.println("\n===== LIBRARY BOOK MANAGEMENT =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Display Unique Authors");
            System.out.println("3. Search Book");
            System.out.println("4. Display Books By Category");
            System.out.println("5. Update Available Copies");
            System.out.println("6. Delete Book");
            System.out.println("7. Add New Book");
            System.out.println("8. Display Total Books");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    op.displayBooks();
                    break;

                case 2:
                    op.displayAuthors();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    op.searchBook(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Category: ");
                    op.displayByCategory(sc.next());
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    boolean exists = false;

                    for (Book b : op.books) {
                        if (b.bookId == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists && dao.updateCopies(id, copies)) {
                        op.updateCopies(id, copies);
                        System.out.println("Copies updated successfully");
                    } else {
                        System.out.println("Book not found or database update failed");
                    }
                    break;

                case 6:
                    System.out.print("Enter Book ID: ");
                    int deleteId = sc.nextInt();

                    boolean found = false;

                    for (Book b : op.books) {
                        if (b.bookId == deleteId) {
                            found = true;
                            break;
                        }
                    }

                    if (found && dao.deleteBook(deleteId)) {
                        op.deleteBook(deleteId);
                        System.out.println("Book deleted successfully");
                    } else {
                        System.out.println("Book not found or database deletion failed");
                    }
                    break;

                case 7:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();

                    System.out.print("Enter Book Name: ");
                    String name = sc.next();

                    System.out.print("Enter Author: ");
                    String author = sc.next();

                    System.out.print("Enter Category: ");
                    String category = sc.next();

                    System.out.print("Enter Available Copies: ");
                    int available = sc.nextInt();

                    Book book = new Book(bookId, name, author, category, available);

                    if (dao.insertBook(book)) {
                        op.addBook(book);
                        System.out.println("Book added successfully");
                    }
                    break;

                case 8:
                    op.displaySize();
                    break;

                case 9:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}