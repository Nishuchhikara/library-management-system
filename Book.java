// Book.java
// This class represents a single Book object.
// Har book ka apna ID, title, author, aur status (issued ya available) hoga.

public class Book {
    private int bookId;
    private String title;
    private String author;
    private boolean isIssued;
    private String issuedToMemberId; // jisko issue hua uska member ID

    // Constructor - jab bhi naya Book object banega, yeh chalega
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false; // naya book hamesha available hota hai
        this.issuedToMemberId = null;
    }

    // Getters - private data ko bahar se read karne ke liye
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public String getIssuedToMemberId() {
        return issuedToMemberId;
    }

    // Setters - status change karne ke liye (encapsulation ka example)
    public void issueTo(String memberId) {
        this.isIssued = true;
        this.issuedToMemberId = memberId;
    }

    public void returnBook() {
        this.isIssued = false;
        this.issuedToMemberId = null;
    }

    // toString() - jab print karenge Book object ko, yeh format use hoga
    @Override
    public String toString() {
        String status = isIssued ? "Issued (to Member ID: " + issuedToMemberId + ")" : "Available";
        return String.format("[ID: %d] \"%s\" by %s -- %s", bookId, title, author, status);
    }

    // File me save karne ke liye ek simple format (CSV jaisa)
    public String toFileString() {
        return bookId + "," + title + "," + author + "," + isIssued + "," + (issuedToMemberId == null ? "none" : issuedToMemberId);
    }

    // File se wapas Book object banane ke liye
    public static Book fromFileString(String line) {
        String[] parts = line.split(",", -1);
        Book book = new Book(Integer.parseInt(parts[0]), parts[1], parts[2]);
        boolean issued = Boolean.parseBoolean(parts[3]);
        if (issued) {
            book.issueTo(parts[4].equals("none") ? null : parts[4]);
        }
        return book;
    }
}
