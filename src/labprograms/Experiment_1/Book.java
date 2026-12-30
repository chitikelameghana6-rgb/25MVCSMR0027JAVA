package labprograms.Experiment_1;

class BookDetails {

    int bookId;
    String bookName;
    double price;

    // Default Constructor
    BookDetails() {
        bookId = 101;
        bookName = "Java Basics";
        price = 250.0;
    }

    // Parameterized Constructor
    BookDetails(int id, String name, double p) {
        bookId = id;
        bookName = name;
        price = p;
    }

    // Overloaded Constructor
    BookDetails(int id, String name) {
        bookId = id;
        bookName = name;
        price = 300.0;
    }

    // Overloaded Constructor
    BookDetails(String name) {
        bookId = 103;
        bookName = name;
        price = 200.0;
    }

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }
}

public class Book {

    public static void main(String[] args) {

        BookDetails b1 = new BookDetails();

        BookDetails b2 = new BookDetails(102, "Python", 450.0);

        BookDetails b3 = new BookDetails(103, "Java Programming");

        BookDetails b4 = new BookDetails("Data Structures");

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}