public class Book {
    int bookId;
    String bookName;
    String author;
    String category;
    int availableCopies;

    Book(int id, String name, String author, String category, int copies) {
        this.bookId = id;
        this.bookName = name;
        this.author = author;
        this.category = category;
        this.availableCopies = copies;
    }

    void display() {
        System.out.println(bookId + " " + bookName + " " + author
                + " " + category + " " + availableCopies);
    }
}