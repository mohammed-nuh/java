package library.magazines;

import library.LibraryItem;

public class Magazine extends LibraryItem {
    private String issueNumber;

    public Magazine(String title, int yearPublished, String issueNumber) {
        super(title, yearPublished);
        this.issueNumber = issueNumber;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Issue Number = " + this.issueNumber);
    }
}
