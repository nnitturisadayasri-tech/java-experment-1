
class Book {
    String title;
    String author;
    double price;

    // Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // Parameterized Constructor
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Overloaded Constructor
    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 200.0;
    }

    // Display Method
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

// Driver Class
public class LabProgram1 {
    public static void main(String[] args) {

        // Creating object using Default Constructor
        Book b1 = new Book();

        // Creating object using Parameterized Constructor
        Book b2 = new Book("Java Programming", "James", 500.0);

        // Creating object using Overloaded Constructor
        Book b3 = new Book("Python Basics", "John");

        System.out.println("Book 1: Default Constructor");
        b1.display();

        System.out.println("Book 2: Parameterized Constructor");
        b2.display();

        System.out.println("Book 3: Overloaded Constructor");
        b3.display();
    }
}
