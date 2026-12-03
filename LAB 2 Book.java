class Book
{
    int bookID;
    String title, author;
    double price;

    static int count = 0;

    // Constructor
    Book(int id, String t, String a, double p)
    {
        bookID = id;
        title = t;
        author = a;
        price = p;
        count++;
    }

    // Display book details
    void display()
    {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    // Search by Book ID
    void search(int id)
    {
        if(bookID == id)
            System.out.println("Book Found: " + title);
        else
            System.out.println("Book Not Found");
    }

    // Search by Title (Method Overloading)
    void search(String t)
    {
        if(title.equalsIgnoreCase(t))
            System.out.println("Book Found: " + title);
        else
            System.out.println("Book Not Found");
    }

    // Compare two books and return costlier book
    Book costlier(Book b)
    {
        if(price > b.price)
            return this;
        else
            return b;
    }
}

public class Main
{
    public static void main(String args[])
    {
        Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 700);
        Book b3 = new Book(103, "C Programming", "Dennis", 400);

        System.out.println("Book Details:");

        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();

        // Search by Book ID
        System.out.println("\nSearch by ID:");
        b1.search(101);

        // Search by Title
        System.out.println("\nSearch by Title:");
        b2.search("Python");

        // Find costlier book
        System.out.println("\nCostlier Book:");
        Book expensive = b1.costlier(b2);
        expensive.display();

        // Display total number of books
        System.out.println("\nTotal Books Created: " + Book.count);
    }
}