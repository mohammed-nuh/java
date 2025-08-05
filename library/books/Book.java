package library.books;

import library.LibraryItem;

public class Book extends LibraryItem {
    private String author;

    public Book(String title, int yearPublished, String author) {
        super(title, yearPublished);
        this.author = author;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Author = " + this.author);
    }
}
