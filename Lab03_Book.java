// Lab 3: class Book - constructor, display, overloaded search(), costlier book,
// static member to count the total number of books created.
class Book {
    private int bookId;
    private String title;
    private String author;
    private double price;

    private static int totalBooks = 0;   // shared by all Book objects

    // Constructor initialises the details
    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++;
    }

    public void display() {
        System.out.printf("ID: %-4d Title: %-34s Author: %-18s Price: Rs. %.2f%n",
                bookId, title, author, price);
    }

    // Overloaded search(): by Book ID
    public boolean search(int id) {
        return this.bookId == id;
    }

    // Overloaded search(): by Title (case-insensitive)
    public boolean search(String t) {
        return this.title.equalsIgnoreCase(t);
    }

    // Accepts another Book object and returns the costlier one
    public Book costlier(Book other) {
        return (this.price >= other.price) ? this : other;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}

public class Lab03_Book {
    public static void main(String[] args) {
        Book[] books = {
            new Book(101, "Java: The Complete Reference", "Herbert Schildt", 899.00),
            new Book(102, "Introduction to Java Programming", "Y. Daniel Liang", 750.50),
            new Book(103, "Programming with Java", "E. Balagurusamy", 520.00),
            new Book(104, "Programming in Java 5.0", "Cohoon & Davidson", 610.75)
        };

        System.out.println("===== All Books =====");
        for (Book b : books) b.display();

        System.out.println("\nTotal books created: " + Book.getTotalBooks());

        // search(int)
        int searchId = 103;
        System.out.println("\n--- Search by Book ID (" + searchId + ") ---");
        boolean found = false;
        for (Book b : books) {
            if (b.search(searchId)) { b.display(); found = true; }
        }
        if (!found) System.out.println("Book not found.");

        // search(String)
        String searchTitle = "java: the complete reference";
        System.out.println("\n--- Search by Title (\"" + searchTitle + "\") ---");
        found = false;
        for (Book b : books) {
            if (b.search(searchTitle)) { b.display(); found = true; }
        }
        if (!found) System.out.println("Book not found.");

        // search for something that does not exist
        System.out.println("\n--- Search by Book ID (999) ---");
        found = false;
        for (Book b : books) {
            if (b.search(999)) { b.display(); found = true; }
        }
        if (!found) System.out.println("Book not found.");

        // costlier()
        System.out.println("\n--- Costlier of Book 102 and Book 103 ---");
        books[1].costlier(books[2]).display();

        System.out.println("\n--- Costlier of Book 101 and Book 104 ---");
        books[0].costlier(books[3]).display();
    }
}
