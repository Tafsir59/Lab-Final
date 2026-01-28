class Book {
    private int bookId;
    private String title;
    private double price;

    public Book(int bookId, String title, double price) {
        this.bookId = bookId;
        this.title = title;
        this.price = price;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public void display() {
        System.out.println("ID: " + bookId + " | Title: " + title + " | Price: " + price);
    }
}

public class BookStore {
    public static void main(String[] args) {
        Book[] books = {
            new Book(101, "Java Programming", 450.0),
            new Book(102, "Data Structures", 650.0),
            new Book(103, "Algorithms", 800.0),
            new Book(104, "Web Development", 520.0),
            new Book(105, "Database Systems", 390.0)
        };

        System.out.println("Books with price greater than 500:");

        for (Book b : books) {
            if (b.getPrice() > 500) {
                b.display();
            }
        }

        double total = 0;
        for (Book b : books) {
            total += b.getPrice();
        }

        double average = total / books.length;
        System.out.println("\nAverage price of all books: " + average);
    }
}
