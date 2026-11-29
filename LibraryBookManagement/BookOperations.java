import java.util.ArrayList;
import java.util.HashSet;

public class BookOperations {

    ArrayList<Book> books = new ArrayList<>();
    HashSet<String> authors = new HashSet<>();

    void addBook(Book b) {
        books.add(b);
        authors.add(b.author);
    }

    void displayBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    void displayAuthors() {
        System.out.println("Unique Authors:");

        for (String author : authors) {
            System.out.println(author);
        }
    }

    void searchBook(int id) {
        for (Book b : books) {
            if (b.bookId == id) {
                b.display();
                return;
            }
        }

        System.out.println("Book not found");
    }

    void displayByCategory(String category) {
        boolean found = false;

        for (Book b : books) {
            if (b.category.equalsIgnoreCase(category)) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found in this category");
        }
    }

    void updateCopies(int id, int copies) {
        for (Book b : books) {
            if (b.bookId == id) {
                b.availableCopies = copies;
                System.out.println("ArrayList updated successfully");
                return;
            }
        }
    }

    void deleteBook(int id) {
        for (Book b : books) {
            if (b.bookId == id) {
                books.remove(b);
                System.out.println("Book removed from ArrayList");
                return;
            }
        }

        System.out.println("Book not found");
    }

    void displaySize() {
        System.out.println("Total Books: " + books.size());
    }
}