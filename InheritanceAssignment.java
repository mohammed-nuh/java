public class InheritanceAssignment {
    public static void main(String[] args) {
        Book book1 = new Book("Atomic Habits", 2015, "James Clear");
        Magazine magazine1 = new Magazine("ABCD", 2011, "Anonymous");

        System.out.println("-------------------------");
        book1.displayInfo();
        System.out.println("-------------------------");
        magazine1.displayInfo();
        System.out.println("-------------------------");
    }
}

class LibraryItem {
    private String title;
    private int yearPublished;

    LibraryItem(String t, int y) {
        this.title = t;
        this.yearPublished = y;
    }

    public void displayInfo() {
        System.out.println("Title: " + this.title);
        System.out.println("Year Published: " + this.yearPublished);
    }
}

class Book extends LibraryItem {
    private String author;

    Book(String t, int y, String a) {
        super(t, y);
        this.author = a;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Author: " + this.author);
    }
}

class Magazine extends LibraryItem {
    private String issueNumber;

    Magazine(String t, int y, String i) {
        super(t, y);
        this.issueNumber = i;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Issue Number: " + this.issueNumber);
    }
}
