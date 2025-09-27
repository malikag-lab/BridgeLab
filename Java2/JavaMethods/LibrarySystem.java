abstract class LibraryItem {
    private int itemId;
    private String title;
    private String author;

    LibraryItem(int itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
    }

    int getItemId() {
        return itemId;
    }

    String getTitle() {
        return title;
    }

    String getAuthor() {
        return author;
    }

    public void getItemDetails() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    abstract int getLoanDuration();
}

interface Reservable {
    public void reserveItem(String borrowerName);
    public boolean checkAvailability();
}

class Book extends LibraryItem implements Reservable {
    private boolean isReserved = false;
    private String borrower;

    Book(int itemId, String title, String author) {
        super(itemId, title, author);
    }

    int getLoanDuration() {
        return 21; // 3 weeks
    }

    public void reserveItem(String borrowerName) {
        if (!isReserved) {
            isReserved = true;
            borrower = borrowerName;
            System.out.println("Book reserved by: " + borrowerName);
        } else {
            System.out.println("Book is already reserved.");
        }
    }

    public boolean checkAvailability() {
        return !isReserved;
    }
}

class Magazine extends LibraryItem implements Reservable {
    private boolean isReserved = false;
    private String borrower;

    Magazine(int itemId, String title, String author) {
        super(itemId, title, author);
    }

    int getLoanDuration() {
        return 7; // 1 week
    }

    public void reserveItem(String borrowerName) {
        if (!isReserved) {
            isReserved = true;
            borrower = borrowerName;
            System.out.println("Magazine reserved by: " + borrowerName);
        } else {
            System.out.println("Magazine is already reserved.");
        }
    }

    public boolean checkAvailability() {
        return !isReserved;
    }
}

class DVD extends LibraryItem implements Reservable {
    private boolean isReserved = false;
    private String borrower;

    DVD(int itemId, String title, String author) {
        super(itemId, title, author);
    }

    int getLoanDuration() {
        return 14; // 2 weeks
    }

    public void reserveItem(String borrowerName) {
        if (!isReserved) {
            isReserved = true;
            borrower = borrowerName;
            System.out.println("DVD reserved by: " + borrowerName);
        } else {
            System.out.println("DVD is already reserved.");
        }
    }

    public boolean checkAvailability() {
        return !isReserved;
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        LibraryItem item1 = new Book(1, "Java Programming", "James Gosling");
        item1.getItemDetails();
        System.out.println("Loan Duration: " + item1.getLoanDuration() + " days");
        ((Reservable)item1).reserveItem("Alice");
        System.out.println("Available: " + ((Reservable)item1).checkAvailability());
        System.out.println("---------------------------------");

        LibraryItem item2 = new Magazine(2, "Tech Monthly", "Editorial Team");
        item2.getItemDetails();
        System.out.println("Loan Duration: " + item2.getLoanDuration() + " days");
        ((Reservable)item2).reserveItem("Bob");
        System.out.println("Available: " + ((Reservable)item2).checkAvailability());
        System.out.println("---------------------------------");

        LibraryItem item3 = new DVD(3, "Inception", "Christopher Nolan");
        item3.getItemDetails();
        System.out.println("Loan Duration: " + item3.getLoanDuration() + " days");
        ((Reservable)item3).reserveItem("Charlie");
        System.out.println("Available: " + ((Reservable)item3).checkAvailability());
        System.out.println("---------------------------------");
    }
}
