class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    void display() {
        System.out.println("ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Price: Rs. " + price);
    }

    static void search(Book[] books, int id) {
        for (Book b : books) {
            if (b.bookId == id) {
                System.out.print("Found by ID -> ");
                b.display();
                return;
            }
        }
        System.out.println("Book with ID " + id + " not found.");
    }

    static void search(Book[] books, String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                System.out.print("Found by Title -> ");
                b.display();
                return;
            }
        }
        System.out.println("Book with Title '" + title + "' not found.");
    }

    Book getCostlierBook(Book other) {
        return (this.price > other.price) ? this : other;
    }
}

public class P02_BookManagement {
    public static void main(String[] args) {
        Book[] books = new Book[3];
        books[0] = new Book(101, "Java Complete Reference", "Herbert Schildt", 850.0);
        books[1] = new Book(102, "Effective Java", "Joshua Bloch", 950.0);
        books[2] = new Book(103, "Clean Code", "Robert Martin", 720.0);

        System.out.println("--- All Books ---");
        for (Book b : books) {
            b.display();
        }
        System.out.println("Total Books Created: " + Book.totalBooks);

        System.out.println("\n--- Search Operations ---");
        Book.search(books, 102);
        Book.search(books, "Clean Code");

        System.out.println("\n--- Costlier Book Comparison ---");
        Book costlier = books[0].getCostlierBook(books[1]);
        System.out.print("Costlier between Book 101 & 102 -> ");
        costlier.display();
    }
}
