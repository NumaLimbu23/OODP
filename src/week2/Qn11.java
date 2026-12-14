package week2;

public class Qn11 {

    interface Readable {
        void read();
    }

    interface Writable {
        void write();
    }

    static class Book implements Readable, Writable {
        public void read() {
            System.out.println("Reading the book.");
        }

        public void write() {
            System.out.println("Writing notes in the book.");
        }
    }

    public static void main(String[] args) {
        Book myBook = new Book();
        myBook.read();
        myBook.write();
    }
}