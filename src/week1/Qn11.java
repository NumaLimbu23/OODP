package week1;

public class Qn11 {
    public static void main(String[] args) {
        Book b1 = new Book("The Alchemist", "Paulo Coelho", 1988);
        Book b2 = new Book("Harry Potter", "J.K. Rowling", 1997);

        System.out.println(b1);
        System.out.println(b2);
    }
}

class Book {
    String title;
    String author;
    int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book: " + title + " by " + author + " (" + year + ")";
    }
}