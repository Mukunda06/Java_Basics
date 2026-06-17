import java.util.Scanner;
abstract class LibraryItem {
    String title;
    LibraryItem(String title) {
        this.title = title;
    }
    abstract void issue();
    abstract void returnItem();
}
class Book extends LibraryItem {
    Book(String title) {
        super(title);
    }
    void issue() {
        System.out.println("Book \"" + title + "\" has been issued.");
    }
    void returnItem() {
        System.out.println("Book \"" + title + "\" has been returned.");
    }
}
class Magazine extends LibraryItem {
    Magazine(String title) {
        super(title);
    }
    void issue() {
        System.out.println("Magazine \"" + title + "\" has been issued.");
    }
    void returnItem() {
        System.out.println("Magazine \"" + title + "\" has been returned.");
    }
}
public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book Title: ");
        String bookTitle = sc.nextLine();
        System.out.print("Enter Magazine Title: ");
        String magTitle = sc.nextLine();
        Book b = new Book(bookTitle);
        Magazine m = new Magazine(magTitle);
        b.issue();
        b.returnItem();
        m.issue();
        m.returnItem();
        sc.close();
    }
}


