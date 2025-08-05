import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListAssignment {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> Books = new ArrayList<>();

        System.out.print("Enter no of books you want to enter: ");
        int BooksLength = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < BooksLength; i++) {
            System.out.print("Enter book: ");
            String book = scanner.nextLine();
            Books.add(book);
        }

        System.out.println("\nBooks in the Library: ");
        for (int i = 0; i < BooksLength; i++) {
            System.out.println(i + 1 + ". " + Books.get(i));
        }

        System.out.print("\nEnter a book title to search: ");
        String BookToSearch = scanner.nextLine();
        if (Books.contains(BookToSearch)) {
            System.out.println("The book " + BookToSearch + " exists in the library.");
        } else {
            System.out.println("The book " + BookToSearch + " doesnot exist in the library.");
        }

        System.out.print("\nEnter a book title to remove: ");
        String BookToRemove = scanner.nextLine();
        Books.remove(BookToRemove);
        BooksLength -= 1;
        System.out.println("The book " + BookToRemove + " has been removed.");

        System.out.println("\nUpdated List of Books: ");
        for (int i = 0; i < BooksLength; i++) {
            System.out.println(i + 1 + ". " + Books.get(i));
        }

        scanner.close();
    }
}
