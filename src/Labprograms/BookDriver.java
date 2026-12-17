package Labprograms;

class Book {
    //instance variable
    int bookId;
    String bookName;
    String author;
    double price;

    //1.Default constructor
    Book() {
        bookId = 101;
        bookName = "Unkown";
        author = "Unkown";
        price = 0.0;

    }

    // 2.parameterized constructor (4 parameters)
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    //3 overloadedconstructor
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned ";
        this.price = 0.0;

    }
    //4. overloaded constructor (3parameters)

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    // Display method
    void display(){
        System.out.println("Book ID : " + bookId);
        System.out.println("Book Name :" + bookName);
        System.out.println("Author :  "+ author);
        System.out.println("price : " + price);
        System.out.println("-------------------------");
    }

}
public class BookDriver {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book(102,"java programming","james",650.50);

        Book b3 = new Book(103,"python,prgramming");
        Book b4 = new Book(103,"effective java","joshu bloch");

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
