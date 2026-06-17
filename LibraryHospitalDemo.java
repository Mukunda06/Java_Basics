class Library {
    static class Book {
        String title;
        String author;
        Book(String title, String author) {
            this.title = title;
            this.author = author;
        }
        void displayBook() {
            System.out.println("Book Title : " + title);
            System.out.println("Author     : " + author);
        }
    }
}
class Hospital {
    static class Doctor {
        String name;
        String specialization;
        Doctor(String name, String specialization) {
            this.name = name;
            this.specialization = specialization;
        }
        void displayDoctor() {
            System.out.println("Doctor Name    : " + name);
            System.out.println("Specialization : " + specialization);
        }
    }
}
public class LibraryHospitalDemo {
    public static void main(String[] args) {
        Library.Book b = new Library.Book("Java Programming", "James Gosling");
        Hospital.Doctor d = new Hospital.Doctor("Dr. Raj", "Cardiologist");
        System.out.println("Library Details");
        b.displayBook();
        System.out.println("\nHospital Details");
        d.displayDoctor();
    }
}

