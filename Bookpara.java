class Book {
    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

class Demo {
    void display(Book b) {
        System.out.println("Book Title: " + b.title);
        System.out.println("Author: " + b.author);
    }
}

public class Bookpara {
    public static void main(String[] args) {
        Book b1 = new Book("Java Programming", "James Gosling");

        Demo d = new Demo();
        d.display(b1);
    }
}
