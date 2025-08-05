import library.books.Book;
import library.magazines.Magazine;;

public class LibraryApp {
    public static void main(String[] args) {
        Book book1 = new Book("Atomic Habits", 2015, "James Clear");
        Magazine mag1 = new Magazine("XYZ", 2009, "Anonymous");

        System.out.println("---------------------------");
        book1.displayInfo();
        System.out.println("---------------------------");
        mag1.displayInfo();
        System.out.println("---------------------------");
    }
}
